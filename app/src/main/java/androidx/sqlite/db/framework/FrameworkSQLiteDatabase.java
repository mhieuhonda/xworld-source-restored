package androidx.sqlite.db.framework;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import f6.h;
import f6.i;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ub.o;

/* JADX INFO: loaded from: classes3.dex */
public final class FrameworkSQLiteDatabase implements f6.e {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f15154b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f15155c = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f15156a;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        public final void execPerConnectionSQL(@NotNull SQLiteDatabase sQLiteDatabase, @NotNull String sql, Object[] objArr) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
            Intrinsics.checkNotNullParameter(sql, "sql");
            sQLiteDatabase.execPerConnectionSQL(sql, objArr);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public FrameworkSQLiteDatabase(@NotNull SQLiteDatabase delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f15156a = delegate;
    }

    public static final Cursor c(o tmp0, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Cursor) tmp0.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    public static final Cursor d(h query, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(query, "$query");
        Intrinsics.checkNotNull(sQLiteQuery);
        query.bindTo(new e(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // f6.e
    public void beginTransaction() {
        this.f15156a.beginTransaction();
    }

    @Override // f6.e
    public void beginTransactionNonExclusive() {
        this.f15156a.beginTransactionNonExclusive();
    }

    @Override // f6.e
    public void beginTransactionWithListener(@NotNull SQLiteTransactionListener transactionListener) {
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        this.f15156a.beginTransactionWithListener(transactionListener);
    }

    @Override // f6.e
    public void beginTransactionWithListenerNonExclusive(@NotNull SQLiteTransactionListener transactionListener) {
        Intrinsics.checkNotNullParameter(transactionListener, "transactionListener");
        this.f15156a.beginTransactionWithListenerNonExclusive(transactionListener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f15156a.close();
    }

    @Override // f6.e
    @NotNull
    public i compileStatement(@NotNull String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f15156a.compileStatement(sql);
        Intrinsics.checkNotNullExpressionValue(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new f(sQLiteStatementCompileStatement);
    }

    @Override // f6.e
    public int delete(@NotNull String table, String str, Object[] objArr) {
        Intrinsics.checkNotNullParameter(table, "table");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM ");
        sb2.append(table);
        if (str != null && str.length() != 0) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        i iVarCompileStatement = compileStatement(string);
        f6.a.Companion.bind(iVarCompileStatement, objArr);
        return iVarCompileStatement.executeUpdateDelete();
    }

    @Override // f6.e
    public void disableWriteAheadLogging() {
        f6.b.disableWriteAheadLogging(this.f15156a);
    }

    @Override // f6.e
    public boolean enableWriteAheadLogging() {
        return this.f15156a.enableWriteAheadLogging();
    }

    @Override // f6.e
    public void endTransaction() {
        this.f15156a.endTransaction();
    }

    @Override // f6.e
    public void execPerConnectionSQL(@NotNull String sql, Object[] objArr) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            a.INSTANCE.execPerConnectionSQL(this.f15156a, sql, objArr);
            return;
        }
        throw new UnsupportedOperationException("execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: " + i10);
    }

    @Override // f6.e
    public void execSQL(@NotNull String sql) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        this.f15156a.execSQL(sql);
    }

    @Override // f6.e
    public List<Pair<String, String>> getAttachedDbs() {
        return this.f15156a.getAttachedDbs();
    }

    @Override // f6.e
    public long getMaximumSize() {
        return this.f15156a.getMaximumSize();
    }

    @Override // f6.e
    public long getPageSize() {
        return this.f15156a.getPageSize();
    }

    @Override // f6.e
    public String getPath() {
        return this.f15156a.getPath();
    }

    @Override // f6.e
    public int getVersion() {
        return this.f15156a.getVersion();
    }

    @Override // f6.e
    public boolean inTransaction() {
        return this.f15156a.inTransaction();
    }

    @Override // f6.e
    public long insert(@NotNull String table, int i10, @NotNull ContentValues values) throws SQLException {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        return this.f15156a.insertWithOnConflict(table, null, values, i10);
    }

    @Override // f6.e
    public boolean isDatabaseIntegrityOk() {
        return this.f15156a.isDatabaseIntegrityOk();
    }

    @Override // f6.e
    public boolean isDbLockedByCurrentThread() {
        return this.f15156a.isDbLockedByCurrentThread();
    }

    public final boolean isDelegate(@NotNull SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        return Intrinsics.areEqual(this.f15156a, sqLiteDatabase);
    }

    @Override // f6.e
    public boolean isExecPerConnectionSQLSupported() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @Override // f6.e
    public boolean isOpen() {
        return this.f15156a.isOpen();
    }

    @Override // f6.e
    public boolean isReadOnly() {
        return this.f15156a.isReadOnly();
    }

    @Override // f6.e
    public boolean isWriteAheadLoggingEnabled() {
        return f6.b.isWriteAheadLoggingEnabled(this.f15156a);
    }

    @Override // f6.e
    public boolean needUpgrade(int i10) {
        return this.f15156a.needUpgrade(i10);
    }

    @Override // f6.e
    @NotNull
    public Cursor query(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return query(new f6.a(query));
    }

    @Override // f6.e
    public void setForeignKeyConstraintsEnabled(boolean z10) {
        f6.b.setForeignKeyConstraintsEnabled(this.f15156a, z10);
    }

    @Override // f6.e
    public void setLocale(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.f15156a.setLocale(locale);
    }

    @Override // f6.e
    public void setMaxSqlCacheSize(int i10) {
        this.f15156a.setMaxSqlCacheSize(i10);
    }

    /* JADX INFO: renamed from: setMaximumSize, reason: collision with other method in class */
    public void m3810setMaximumSize(long j10) {
        this.f15156a.setMaximumSize(j10);
    }

    @Override // f6.e
    public void setPageSize(long j10) {
        this.f15156a.setPageSize(j10);
    }

    @Override // f6.e
    public void setTransactionSuccessful() {
        this.f15156a.setTransactionSuccessful();
    }

    @Override // f6.e
    public void setVersion(int i10) {
        this.f15156a.setVersion(i10);
    }

    @Override // f6.e
    public int update(@NotNull String table, int i10, @NotNull ContentValues values, String str, Object[] objArr) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE ");
        sb2.append(f15154b[i10]);
        sb2.append(table);
        sb2.append(" SET ");
        int i11 = 0;
        for (String str2 : values.keySet()) {
            sb2.append(i11 > 0 ? "," : "");
            sb2.append(str2);
            objArr2[i11] = values.get(str2);
            sb2.append("=?");
            i11++;
        }
        if (objArr != null) {
            for (int i12 = size; i12 < length; i12++) {
                objArr2[i12] = objArr[i12 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        i iVarCompileStatement = compileStatement(string);
        f6.a.Companion.bind(iVarCompileStatement, objArr2);
        return iVarCompileStatement.executeUpdateDelete();
    }

    @Override // f6.e
    public boolean yieldIfContendedSafely() {
        return this.f15156a.yieldIfContendedSafely();
    }

    @Override // f6.e
    public void execSQL(@NotNull String sql, @NotNull Object[] bindArgs) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        this.f15156a.execSQL(sql, bindArgs);
    }

    @Override // f6.e
    @NotNull
    public Cursor query(@NotNull String query, @NotNull Object[] bindArgs) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        return query(new f6.a(query, bindArgs));
    }

    @Override // f6.e
    public long setMaximumSize(long j10) {
        this.f15156a.setMaximumSize(j10);
        return this.f15156a.getMaximumSize();
    }

    @Override // f6.e
    public boolean yieldIfContendedSafely(long j10) {
        return this.f15156a.yieldIfContendedSafely(j10);
    }

    @Override // f6.e
    @NotNull
    public Cursor query(@NotNull final h query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final o oVar = new o() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1
            {
                super(4);
            }

            @Override // ub.o
            @NotNull
            public final SQLiteCursor invoke(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                h hVar = query;
                Intrinsics.checkNotNull(sQLiteQuery);
                hVar.bindTo(new e(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        Cursor cursorRawQueryWithFactory = this.f15156a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return FrameworkSQLiteDatabase.c(oVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.getSql(), f15155c, null);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // f6.e
    @NotNull
    public Cursor query(@NotNull final h query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        SQLiteDatabase sQLiteDatabase = this.f15156a;
        String sql = query.getSql();
        String[] strArr = f15155c;
        Intrinsics.checkNotNull(cancellationSignal);
        return f6.b.rawQueryWithFactory(sQLiteDatabase, sql, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return FrameworkSQLiteDatabase.d(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }
}
