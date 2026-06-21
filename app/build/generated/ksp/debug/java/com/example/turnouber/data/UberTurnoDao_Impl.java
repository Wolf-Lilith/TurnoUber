package com.example.turnouber.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UberTurnoDao_Impl implements UberTurnoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UberTurno> __insertionAdapterOfUberTurno;

  private final EntityDeletionOrUpdateAdapter<UberTurno> __deletionAdapterOfUberTurno;

  private final EntityDeletionOrUpdateAdapter<UberTurno> __updateAdapterOfUberTurno;

  public UberTurnoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUberTurno = new EntityInsertionAdapter<UberTurno>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `uber_turnos` (`id`,`timestamp`,`identificadorTurno`,`faturamentoBruto`,`gastoCombustivel`,`porcentagemManutencao`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UberTurno entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindString(3, entity.getIdentificadorTurno());
        statement.bindDouble(4, entity.getFaturamentoBruto());
        statement.bindDouble(5, entity.getGastoCombustivel());
        statement.bindDouble(6, entity.getPorcentagemManutencao());
      }
    };
    this.__deletionAdapterOfUberTurno = new EntityDeletionOrUpdateAdapter<UberTurno>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `uber_turnos` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UberTurno entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfUberTurno = new EntityDeletionOrUpdateAdapter<UberTurno>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `uber_turnos` SET `id` = ?,`timestamp` = ?,`identificadorTurno` = ?,`faturamentoBruto` = ?,`gastoCombustivel` = ?,`porcentagemManutencao` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UberTurno entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindString(3, entity.getIdentificadorTurno());
        statement.bindDouble(4, entity.getFaturamentoBruto());
        statement.bindDouble(5, entity.getGastoCombustivel());
        statement.bindDouble(6, entity.getPorcentagemManutencao());
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final UberTurno turno, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUberTurno.insert(turno);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final UberTurno turno, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfUberTurno.handle(turno);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final UberTurno turno, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUberTurno.handle(turno);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<UberTurno>> getAllTurnos() {
    final String _sql = "SELECT * FROM uber_turnos ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"uber_turnos"}, new Callable<List<UberTurno>>() {
      @Override
      @NonNull
      public List<UberTurno> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfIdentificadorTurno = CursorUtil.getColumnIndexOrThrow(_cursor, "identificadorTurno");
          final int _cursorIndexOfFaturamentoBruto = CursorUtil.getColumnIndexOrThrow(_cursor, "faturamentoBruto");
          final int _cursorIndexOfGastoCombustivel = CursorUtil.getColumnIndexOrThrow(_cursor, "gastoCombustivel");
          final int _cursorIndexOfPorcentagemManutencao = CursorUtil.getColumnIndexOrThrow(_cursor, "porcentagemManutencao");
          final List<UberTurno> _result = new ArrayList<UberTurno>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UberTurno _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpIdentificadorTurno;
            _tmpIdentificadorTurno = _cursor.getString(_cursorIndexOfIdentificadorTurno);
            final double _tmpFaturamentoBruto;
            _tmpFaturamentoBruto = _cursor.getDouble(_cursorIndexOfFaturamentoBruto);
            final double _tmpGastoCombustivel;
            _tmpGastoCombustivel = _cursor.getDouble(_cursorIndexOfGastoCombustivel);
            final double _tmpPorcentagemManutencao;
            _tmpPorcentagemManutencao = _cursor.getDouble(_cursorIndexOfPorcentagemManutencao);
            _item = new UberTurno(_tmpId,_tmpTimestamp,_tmpIdentificadorTurno,_tmpFaturamentoBruto,_tmpGastoCombustivel,_tmpPorcentagemManutencao);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Double> getTotalManutencao() {
    final String _sql = "SELECT TOTAL(faturamentoBruto * (porcentagemManutencao / 100)) FROM uber_turnos";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"uber_turnos"}, new Callable<Double>() {
      @Override
      @NonNull
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final double _tmp;
            _tmp = _cursor.getDouble(0);
            _result = _tmp;
          } else {
            _result = 0.0;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Double> getTotalLucroLiquido() {
    final String _sql = "SELECT TOTAL(faturamentoBruto - (gastoCombustivel + (faturamentoBruto * (porcentagemManutencao / 100)))) FROM uber_turnos";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"uber_turnos"}, new Callable<Double>() {
      @Override
      @NonNull
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final double _tmp;
            _tmp = _cursor.getDouble(0);
            _result = _tmp;
          } else {
            _result = 0.0;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
