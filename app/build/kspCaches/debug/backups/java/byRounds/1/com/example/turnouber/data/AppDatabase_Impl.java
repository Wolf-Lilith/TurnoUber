package com.example.turnouber.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UberTurnoDao _uberTurnoDao;

  private volatile GastoManutencaoDao _gastoManutencaoDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `uber_turnos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `identificadorTurno` TEXT NOT NULL, `faturamentoBruto` REAL NOT NULL, `gastoCombustivel` REAL NOT NULL, `porcentagemManutencao` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `gastos_manutencao` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `descricao` TEXT NOT NULL, `valor` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd7fcfd17f9f78e18ebfa62ff095fb7de')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `uber_turnos`");
        db.execSQL("DROP TABLE IF EXISTS `gastos_manutencao`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUberTurnos = new HashMap<String, TableInfo.Column>(6);
        _columnsUberTurnos.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUberTurnos.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUberTurnos.put("identificadorTurno", new TableInfo.Column("identificadorTurno", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUberTurnos.put("faturamentoBruto", new TableInfo.Column("faturamentoBruto", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUberTurnos.put("gastoCombustivel", new TableInfo.Column("gastoCombustivel", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUberTurnos.put("porcentagemManutencao", new TableInfo.Column("porcentagemManutencao", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUberTurnos = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUberTurnos = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUberTurnos = new TableInfo("uber_turnos", _columnsUberTurnos, _foreignKeysUberTurnos, _indicesUberTurnos);
        final TableInfo _existingUberTurnos = TableInfo.read(db, "uber_turnos");
        if (!_infoUberTurnos.equals(_existingUberTurnos)) {
          return new RoomOpenHelper.ValidationResult(false, "uber_turnos(com.example.turnouber.data.UberTurno).\n"
                  + " Expected:\n" + _infoUberTurnos + "\n"
                  + " Found:\n" + _existingUberTurnos);
        }
        final HashMap<String, TableInfo.Column> _columnsGastosManutencao = new HashMap<String, TableInfo.Column>(4);
        _columnsGastosManutencao.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGastosManutencao.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGastosManutencao.put("descricao", new TableInfo.Column("descricao", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGastosManutencao.put("valor", new TableInfo.Column("valor", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysGastosManutencao = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesGastosManutencao = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoGastosManutencao = new TableInfo("gastos_manutencao", _columnsGastosManutencao, _foreignKeysGastosManutencao, _indicesGastosManutencao);
        final TableInfo _existingGastosManutencao = TableInfo.read(db, "gastos_manutencao");
        if (!_infoGastosManutencao.equals(_existingGastosManutencao)) {
          return new RoomOpenHelper.ValidationResult(false, "gastos_manutencao(com.example.turnouber.data.GastoManutencao).\n"
                  + " Expected:\n" + _infoGastosManutencao + "\n"
                  + " Found:\n" + _existingGastosManutencao);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "d7fcfd17f9f78e18ebfa62ff095fb7de", "4e925ab216b54d97717c6a5076aa25ee");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "uber_turnos","gastos_manutencao");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `uber_turnos`");
      _db.execSQL("DELETE FROM `gastos_manutencao`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UberTurnoDao.class, UberTurnoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(GastoManutencaoDao.class, GastoManutencaoDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UberTurnoDao uberTurnoDao() {
    if (_uberTurnoDao != null) {
      return _uberTurnoDao;
    } else {
      synchronized(this) {
        if(_uberTurnoDao == null) {
          _uberTurnoDao = new UberTurnoDao_Impl(this);
        }
        return _uberTurnoDao;
      }
    }
  }

  @Override
  public GastoManutencaoDao gastoManutencaoDao() {
    if (_gastoManutencaoDao != null) {
      return _gastoManutencaoDao;
    } else {
      synchronized(this) {
        if(_gastoManutencaoDao == null) {
          _gastoManutencaoDao = new GastoManutencaoDao_Impl(this);
        }
        return _gastoManutencaoDao;
      }
    }
  }
}
