package edu.kmu.campustaxi

import edu.kmu.campustaxi.databinding.FragmentBookBinding
import edu.kmu.campustaxi.databinding.SheetRideBinding
import android.graphics.Color
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import org.maplibre.android.MapLibre
import org.maplibre.android.annotations.MarkerOptions
import org.maplibre.android.annotations.PolylineOptions
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.MapLibreMap

class BookFragment : Fragment() {
    private val model: BookingModel by activityViewModels()
    private var mapView: MapView? = null
    private var map: MapLibreMap? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, saved: Bundle?): View {
        val ctx = requireContext()
        MapLibre.getInstance(ctx)
        val b = FragmentBookBinding.inflate(inflater, container, false)
        val root = b.root

        mapView = b.mapView.also {
            it.onCreate(saved)
            it.getMapAsync { m ->
                map = m
                val style = """{"version":8,"sources":{"osm":{"type":"raster","tiles":["${MapConfig.TILE}"],"tileSize":256,"attribution":"© OpenStreetMap contributors"}},"layers":[{"id":"base","type":"raster","source":"osm"}]}"""
                m.setStyle(org.maplibre.android.maps.Style.Builder().fromJson(style)) {
                    m.cameraPosition = CameraPosition.Builder()
                        .target(LatLng(35.853, 128.479))
                        .zoom(14.5)
                        .build()
                    draw(model.state.value)
                }
            }
        }

        val draft = model.state.value.draft
        fun spinner(s: Spinner, selected: Int, change: (Int) -> Unit): Spinner {
            s.adapter = ArrayAdapter(
                ctx,
                android.R.layout.simple_spinner_dropdown_item,
                Catalog.places.map { it.label }
            )
            s.setSelection(selected)
            s.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                    change(pos)
                }
                override fun onNothingSelected(p: AdapterView<*>?) {}
            }
            return s
        }

        val pickup = spinner(b.pickup, draft.pickup) { pos ->
            if (pos != model.state.value.draft.pickup) {
                model.change(model.state.value.draft.copy(pickup = pos))
            }
        }
        val destination = spinner(b.destination, draft.destination) { pos ->
            if (pos != model.state.value.draft.destination) {
                model.change(model.state.value.draft.copy(destination = pos))
            }
        }

        val count = b.count
        val minus = b.minus
        minus.setOnClickListener {
            val d = model.state.value.draft
            model.change(d.copy(passengers = (d.passengers - 1).coerceAtLeast(1)))
        }
        val plus = b.plus
        plus.setOnClickListener {
            val d = model.state.value.draft
            model.change(d.copy(passengers = (d.passengers + 1).coerceAtMost(4)))
        }

        val ride = b.ride
        ride.setOnClickListener { chooseRide() }
        val preview = b.preview
        preview.setOnClickListener { model.preview() }

        val quoteLabel = b.quote
        val status = b.status
        status.setTextIsSelectable(true)
        val progress = b.progress
        val book = b.book
        book.setOnClickListener { model.book() }

        val cancel = b.cancel
        cancel.setOnClickListener {
            MaterialAlertDialogBuilder(ctx)
                .setTitle("Cancel this ride?")
                .setMessage("The dispatcher must accept your request. No real ride has been booked.")
                .setNegativeButton("Keep ride", null)
                .setPositiveButton("Request cancellation") { _, _ -> model.cancel() }
                .show()
        }

        val again = b.again
        again.setOnClickListener { model.newBooking() }

        render = { s ->
            count.text = "Passengers: ${s.draft.passengers} / 4"
            ride.text = "Ride: ${rides[s.draft.ride].label}"
            pickup.isEnabled = s.id == null && !s.busy
            destination.isEnabled = pickup.isEnabled
            listOf(minus, plus, ride, preview).forEach { it.isEnabled = pickup.isEnabled }
            progress.visibility = if (s.busy) View.VISIBLE else View.GONE

            quoteLabel.text = s.route?.let {
                "${it.source}\n${it.metres} metres ${it.seconds / 60} min\nEstimate: ${fare(rides[s.draft.ride].base, it.metres)} KRW"
            } ?: "No current quote"

            status.text = "${s.message}\nRequest ID: ${s.id ?: "not submitted"}\nLast received trip: ${s.trip?.status ?: "not received"}\nDriver: ${s.trip?.driver ?: "not assigned"}\nDispatcher note: ${s.trip?.note ?: ""}\nDispatch and payment are simulated."

            book.text = if (s.id == null) "Book ride" else "Retry / reconcile"
            book.isEnabled = !s.busy && (s.route != null || s.id != null) && s.trip?.status !in terminalStatuses

            cancel.visibility = if (s.id != null && canCancel(s.trip?.status ?: "SEARCHING")) View.VISIBLE else View.GONE
            cancel.isEnabled = !s.busy
            again.visibility = if (s.trip?.status in terminalStatuses) View.VISIBLE else View.GONE
            draw(s)
        }
        resizeStatus = { status.textSize = if (it) 22f else 16f }
        return root
    }

    private var render: ((BookingState) -> Unit)? = null
    private var resizeStatus: ((Boolean) -> Unit)? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { model.state.collect { render?.invoke(it) } }
                launch { model.largeText.collect { resizeStatus?.invoke(it) } }
            }
        }
    }

    private fun draw(s: BookingState) {
        val m = map ?: return
        if (m.style == null) return
        m.clear()
        for ((label, index) in listOf("Pickup" to s.draft.pickup, "Destination" to s.draft.destination)) {
            val p = Catalog.places[index]
            m.addMarker(MarkerOptions().position(LatLng(p.lat, p.lon)).title(label))
        }
        s.route?.let { route ->
            m.addPolyline(
                PolylineOptions()
                    .addAll(route.points.map { LatLng(it.lat, it.lon) })
                    .color(Color.rgb(0, 140, 149))
                    .width(5f)
            )
        }
    }

    private fun chooseRide() {
        val ctx = requireContext()
        val sheet = BottomSheetDialog(ctx)
        val b = SheetRideBinding.inflate(layoutInflater)
        var selected = model.state.value.draft.ride

        b.standard.text = "${rides[0].label} base ${rides[0].base} KRW"
        b.large.text = "${rides[1].label} base ${rides[1].base} KRW"
        b.rideGroup.check(if (selected == 0) R.id.standard else R.id.large)

        b.rideGroup.setOnCheckedChangeListener { _, id ->
            selected = if (id == R.id.standard) 0 else 1
        }
        b.confirmRide.setOnClickListener {
            model.change(model.state.value.draft.copy(ride = selected))
            sheet.dismiss()
        }
        b.keepRide.setOnClickListener { sheet.dismiss() }
        sheet.setContentView(b.root)
        sheet.show()
    }

    override fun onStart() { super.onStart(); mapView?.onStart() }
    override fun onResume() { super.onResume(); mapView?.onResume() }
    override fun onPause() { mapView?.onPause(); super.onPause() }
    override fun onStop() { mapView?.onStop(); super.onStop() }
    override fun onLowMemory() { super.onLowMemory(); mapView?.onLowMemory() }
    override fun onSaveInstanceState(out: Bundle) {
        super.onSaveInstanceState(out)
        mapView?.onSaveInstanceState(out)
    }
    override fun onDestroyView() {
        render = null
        resizeStatus = null
        map = null
        mapView?.onDestroy()
        mapView = null
        super.onDestroyView()
    }
}
