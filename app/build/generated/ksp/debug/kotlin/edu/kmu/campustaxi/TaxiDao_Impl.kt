package edu.kmu.campustaxi

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TaxiDao_Impl(
  __db: RoomDatabase,
) : TaxiDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfHistoryRow: EntityInsertAdapter<HistoryRow>

  private val __insertAdapterOfPending: EntityInsertAdapter<Pending>
  init {
    this.__db = __db
    this.__insertAdapterOfHistoryRow = object : EntityInsertAdapter<HistoryRow>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `HistoryRow` (`owner`,`id`,`requestJson`,`tripJson`,`paid`,`savedAt`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: HistoryRow) {
        statement.bindText(1, entity.owner)
        statement.bindText(2, entity.id)
        statement.bindText(3, entity.requestJson)
        statement.bindText(4, entity.tripJson)
        val _tmp: Int = if (entity.paid) 1 else 0
        statement.bindLong(5, _tmp.toLong())
        statement.bindLong(6, entity.savedAt)
      }
    }
    this.__insertAdapterOfPending = object : EntityInsertAdapter<Pending>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `Pending` (`owner`,`id`,`requestJson`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Pending) {
        statement.bindText(1, entity.owner)
        statement.bindText(2, entity.id)
        statement.bindText(3, entity.requestJson)
      }
    }
  }

  public override suspend fun save(row: HistoryRow): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfHistoryRow.insert(_connection, row)
  }

  public override suspend fun savePending(p: Pending): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPending.insert(_connection, p)
  }

  public override fun history(uid: String): Flow<List<HistoryRow>> {
    val _sql: String = "SELECT * FROM HistoryRow WHERE owner=? ORDER BY savedAt DESC"
    return createFlow(__db, false, arrayOf("HistoryRow")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, uid)
        val _columnIndexOfOwner: Int = getColumnIndexOrThrow(_stmt, "owner")
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfRequestJson: Int = getColumnIndexOrThrow(_stmt, "requestJson")
        val _columnIndexOfTripJson: Int = getColumnIndexOrThrow(_stmt, "tripJson")
        val _columnIndexOfPaid: Int = getColumnIndexOrThrow(_stmt, "paid")
        val _columnIndexOfSavedAt: Int = getColumnIndexOrThrow(_stmt, "savedAt")
        val _result: MutableList<HistoryRow> = mutableListOf()
        while (_stmt.step()) {
          val _item: HistoryRow
          val _tmpOwner: String
          _tmpOwner = _stmt.getText(_columnIndexOfOwner)
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpRequestJson: String
          _tmpRequestJson = _stmt.getText(_columnIndexOfRequestJson)
          val _tmpTripJson: String
          _tmpTripJson = _stmt.getText(_columnIndexOfTripJson)
          val _tmpPaid: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPaid).toInt()
          _tmpPaid = _tmp != 0
          val _tmpSavedAt: Long
          _tmpSavedAt = _stmt.getLong(_columnIndexOfSavedAt)
          _item = HistoryRow(_tmpOwner,_tmpId,_tmpRequestJson,_tmpTripJson,_tmpPaid,_tmpSavedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun find(uid: String, id: String): HistoryRow? {
    val _sql: String = "SELECT * FROM HistoryRow WHERE owner=? AND id=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, uid)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfOwner: Int = getColumnIndexOrThrow(_stmt, "owner")
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfRequestJson: Int = getColumnIndexOrThrow(_stmt, "requestJson")
        val _columnIndexOfTripJson: Int = getColumnIndexOrThrow(_stmt, "tripJson")
        val _columnIndexOfPaid: Int = getColumnIndexOrThrow(_stmt, "paid")
        val _columnIndexOfSavedAt: Int = getColumnIndexOrThrow(_stmt, "savedAt")
        val _result: HistoryRow?
        if (_stmt.step()) {
          val _tmpOwner: String
          _tmpOwner = _stmt.getText(_columnIndexOfOwner)
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpRequestJson: String
          _tmpRequestJson = _stmt.getText(_columnIndexOfRequestJson)
          val _tmpTripJson: String
          _tmpTripJson = _stmt.getText(_columnIndexOfTripJson)
          val _tmpPaid: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPaid).toInt()
          _tmpPaid = _tmp != 0
          val _tmpSavedAt: Long
          _tmpSavedAt = _stmt.getLong(_columnIndexOfSavedAt)
          _result = HistoryRow(_tmpOwner,_tmpId,_tmpRequestJson,_tmpTripJson,_tmpPaid,_tmpSavedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pending(uid: String): Pending? {
    val _sql: String = "SELECT * FROM Pending WHERE owner=?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, uid)
        val _columnIndexOfOwner: Int = getColumnIndexOrThrow(_stmt, "owner")
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfRequestJson: Int = getColumnIndexOrThrow(_stmt, "requestJson")
        val _result: Pending?
        if (_stmt.step()) {
          val _tmpOwner: String
          _tmpOwner = _stmt.getText(_columnIndexOfOwner)
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpRequestJson: String
          _tmpRequestJson = _stmt.getText(_columnIndexOfRequestJson)
          _result = Pending(_tmpOwner,_tmpId,_tmpRequestJson)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun pay(uid: String, id: String) {
    val _sql: String = "UPDATE HistoryRow SET paid=1 WHERE owner=? AND id=?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, uid)
        _argIndex = 2
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearPending(uid: String) {
    val _sql: String = "DELETE FROM Pending WHERE owner=?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, uid)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
