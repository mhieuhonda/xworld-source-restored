package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.os.CancellationSignal;
import f6.g;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SQLiteProgram extends SQLiteClosable implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f33889h = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteDatabase f33890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f33893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object[] f33895g;

    public SQLiteProgram(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        this.f33890b = sQLiteDatabase;
        String strTrim = str.trim();
        this.f33891c = strTrim;
        int sqlStatementType = DatabaseUtils.getSqlStatementType(strTrim);
        if (sqlStatementType == 4 || sqlStatementType == 5 || sqlStatementType == 6) {
            this.f33892d = false;
            this.f33893e = f33889h;
            this.f33894f = 0;
        } else {
            boolean z10 = sqlStatementType == 1;
            SQLiteStatementInfo sQLiteStatementInfo = new SQLiteStatementInfo();
            sQLiteDatabase.n().prepare(strTrim, sQLiteDatabase.m(z10), cancellationSignal, sQLiteStatementInfo);
            this.f33892d = sQLiteStatementInfo.readOnly;
            this.f33893e = sQLiteStatementInfo.columnNames;
            this.f33894f = sQLiteStatementInfo.numParameters;
        }
        if (objArr != null && objArr.length > this.f33894f) {
            throw new IllegalArgumentException("Too many bind arguments.  " + objArr.length + " arguments were provided but the statement needs " + this.f33894f + " arguments.");
        }
        int i10 = this.f33894f;
        if (i10 == 0) {
            this.f33895g = null;
            return;
        }
        Object[] objArr2 = new Object[i10];
        this.f33895g = objArr2;
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
    }

    public final void a(int i10, Object obj) {
        if (i10 >= 1 && i10 <= this.f33894f) {
            this.f33895g[i10 - 1] = obj;
            return;
        }
        throw new IllegalArgumentException("Cannot bind argument at index " + i10 + " because the index is out of range.  The statement has " + this.f33894f + " parameters.");
    }

    public void bindAllArgs(Object... objArr) {
        if (objArr != null) {
            for (int length = objArr.length; length != 0; length--) {
                a(length, objArr[length - 1]);
            }
        }
    }

    public void bindAllArgsAsStrings(String[] strArr) {
        if (strArr != null) {
            for (int length = strArr.length; length != 0; length--) {
                bindString(length, strArr[length - 1]);
            }
        }
    }

    @Override // f6.g
    public void bindBlob(int i10, byte[] bArr) {
        if (bArr != null) {
            a(i10, bArr);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i10 + " is null");
    }

    @Override // f6.g
    public void bindDouble(int i10, double d10) {
        a(i10, Double.valueOf(d10));
    }

    @Override // f6.g
    public void bindLong(int i10, long j10) {
        a(i10, Long.valueOf(j10));
    }

    @Override // f6.g
    public void bindNull(int i10) {
        a(i10, null);
    }

    @Override // f6.g
    public void bindString(int i10, String str) {
        if (str != null) {
            a(i10, str);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i10 + " is null");
    }

    @Override // f6.g
    public void clearBindings() {
        Object[] objArr = this.f33895g;
        if (objArr != null) {
            Arrays.fill(objArr, (Object) null);
        }
    }

    public final Object[] d() {
        return this.f33895g;
    }

    public final SQLiteDatabase e() {
        return this.f33890b;
    }

    public String f() {
        return this.f33891c;
    }

    public final String[] getColumnNames() {
        return this.f33893e;
    }

    public final int getConnectionFlags() {
        return this.f33890b.m(this.f33892d);
    }

    public final SQLiteSession getSession() {
        return this.f33890b.n();
    }

    @Deprecated
    public final int getUniqueId() {
        return -1;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    public void onAllReferencesReleased() {
        clearBindings();
    }

    public final void onCorruption() {
        this.f33890b.onCorruption();
    }
}
