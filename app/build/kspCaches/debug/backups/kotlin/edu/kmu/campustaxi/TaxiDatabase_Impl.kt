package edu.kmu.campustaxi

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TaxiDatabase_Impl : TaxiDatabase() {
  private val _taxiDao: Lazy<TaxiDao> = lazy {
    TaxiDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "f91ada5df2780ab0e8315c7557aca642", "323df5a84e15272577ed8a488b2b6f6f") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `HistoryRow` (`owner` TEXT NOT NULL, `id` TEXT NOT NULL, `requestJson` TEXT NOT NULL, `tripJson` TEXT NOT NULL, `paid` INTEGER NOT NULL, `savedAt` INTEGER NOT NULL, PRIMARY KEY(`owner`, `id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `Pending` (`owner` TEXT NOT NULL, `id` TEXT NOT NULL, `requestJson` TEXT NOT NULL, PRIMARY KEY(`owner`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f91ada5df2780ab0e8315c7557aca642')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `HistoryRow`")
        connection.execSQL("DROP TABLE IF EXISTS `Pending`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsHistoryRow: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsHistoryRow.put("owner", TableInfo.Column("owner", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryRow.put("id", TableInfo.Column("id", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryRow.put("requestJson", TableInfo.Column("requestJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryRow.put("tripJson", TableInfo.Column("tripJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryRow.put("paid", TableInfo.Column("paid", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsHistoryRow.put("savedAt", TableInfo.Column("savedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysHistoryRow: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesHistoryRow: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoHistoryRow: TableInfo = TableInfo("HistoryRow", _columnsHistoryRow, _foreignKeysHistoryRow, _indicesHistoryRow)
        val _existingHistoryRow: TableInfo = read(connection, "HistoryRow")
        if (!_infoHistoryRow.equals(_existingHistoryRow)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |HistoryRow(edu.kmu.campustaxi.HistoryRow).
              | Expected:
              |""".trimMargin() + _infoHistoryRow + """
              |
              | Found:
              |""".trimMargin() + _existingHistoryRow)
        }
        val _columnsPending: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPending.put("owner", TableInfo.Column("owner", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPending.put("id", TableInfo.Column("id", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPending.put("requestJson", TableInfo.Column("requestJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPending: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPending: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPending: TableInfo = TableInfo("Pending", _columnsPending, _foreignKeysPending, _indicesPending)
        val _existingPending: TableInfo = read(connection, "Pending")
        if (!_infoPending.equals(_existingPending)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |Pending(edu.kmu.campustaxi.Pending).
              | Expected:
              |""".trimMargin() + _infoPending + """
              |
              | Found:
              |""".trimMargin() + _existingPending)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "HistoryRow", "Pending")
  }

  public override fun clearAllTables() {
    super.performClear(false, "HistoryRow", "Pending")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(TaxiDao::class, TaxiDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun dao(): TaxiDao = _taxiDao.value
}
