package net.zetetic.database.sqlcipher;

import android.database.CursorWindow;
import android.database.DatabaseUtils;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteSession {
    public static final int TRANSACTION_MODE_DEFERRED = 0;
    public static final int TRANSACTION_MODE_EXCLUSIVE = 2;
    public static final int TRANSACTION_MODE_IMMEDIATE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteConnectionPool f33904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SQLiteConnection f33905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Transaction f33908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Transaction f33909f;

    public static final class Transaction {
        public boolean mChildFailed;
        public SQLiteTransactionListener mListener;
        public boolean mMarkedSuccessful;
        public int mMode;
        public Transaction mParent;

        public Transaction() {
        }
    }

    public SQLiteSession(SQLiteConnectionPool sQLiteConnectionPool) {
        if (sQLiteConnectionPool == null) {
            throw new IllegalArgumentException("connectionPool must not be null");
        }
        this.f33904a = sQLiteConnectionPool;
    }

    public final void a(String str, int i10, CancellationSignal cancellationSignal) {
        if (this.f33905b == null) {
            this.f33905b = this.f33904a.acquireConnection(str, i10, cancellationSignal);
            this.f33906c = i10;
        }
        this.f33907d++;
    }

    public final void b(int i10, SQLiteTransactionListener sQLiteTransactionListener, int i11, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        if (this.f33909f == null) {
            a(null, i11, cancellationSignal);
        }
        try {
            if (this.f33909f == null) {
                if (i10 == 1) {
                    this.f33905b.execute("BEGIN IMMEDIATE;", null, cancellationSignal);
                } else if (i10 != 2) {
                    this.f33905b.execute("BEGIN;", null, cancellationSignal);
                } else {
                    this.f33905b.execute("BEGIN EXCLUSIVE;", null, cancellationSignal);
                }
            }
            if (sQLiteTransactionListener != null) {
                try {
                    sQLiteTransactionListener.onBegin();
                } catch (RuntimeException e10) {
                    if (this.f33909f == null) {
                        this.f33905b.execute("ROLLBACK;", null, cancellationSignal);
                    }
                    throw e10;
                }
            }
            Transaction transactionE = e(i10, sQLiteTransactionListener);
            transactionE.mParent = this.f33909f;
            this.f33909f = transactionE;
        } catch (Throwable th2) {
            if (this.f33909f == null) {
                g();
            }
            throw th2;
        }
    }

    public void beginTransaction(int i10, SQLiteTransactionListener sQLiteTransactionListener, int i11, CancellationSignal cancellationSignal) {
        j();
        b(i10, sQLiteTransactionListener, i11, cancellationSignal);
    }

    public final void c(CancellationSignal cancellationSignal, boolean z10) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        Transaction transaction = this.f33909f;
        boolean z11 = false;
        boolean z12 = (transaction.mMarkedSuccessful || z10) && !transaction.mChildFailed;
        SQLiteTransactionListener sQLiteTransactionListener = transaction.mListener;
        if (sQLiteTransactionListener != null) {
            try {
                if (z12) {
                    sQLiteTransactionListener.onCommit();
                } else {
                    sQLiteTransactionListener.onRollback();
                }
                z11 = z12;
                e = null;
            } catch (RuntimeException e10) {
                e = e10;
            }
        } else {
            z11 = z12;
            e = null;
        }
        this.f33909f = transaction.mParent;
        f(transaction);
        Transaction transaction2 = this.f33909f;
        if (transaction2 == null) {
            try {
                if (z11) {
                    this.f33905b.execute("COMMIT;", null, cancellationSignal);
                } else {
                    this.f33905b.execute("ROLLBACK;", null, cancellationSignal);
                }
                g();
            } catch (Throwable th2) {
                g();
                throw th2;
            }
        } else if (!z11) {
            transaction2.mChildFailed = true;
        }
        if (e != null) {
            throw e;
        }
    }

    public final boolean d(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
        if (sqlStatementType == 4) {
            beginTransaction(2, null, i10, cancellationSignal);
            return true;
        }
        if (sqlStatementType == 5) {
            setTransactionSuccessful();
            endTransaction(cancellationSignal);
            return true;
        }
        if (sqlStatementType != 6) {
            return false;
        }
        endTransaction(cancellationSignal);
        return true;
    }

    public final Transaction e(int i10, SQLiteTransactionListener sQLiteTransactionListener) {
        Transaction transaction = this.f33908e;
        if (transaction != null) {
            this.f33908e = transaction.mParent;
            transaction.mParent = null;
            transaction.mMarkedSuccessful = false;
            transaction.mChildFailed = false;
        } else {
            transaction = new Transaction();
        }
        transaction.mMode = i10;
        transaction.mListener = sQLiteTransactionListener;
        return transaction;
    }

    public void endTransaction(CancellationSignal cancellationSignal) {
        i();
        c(cancellationSignal, false);
    }

    public void execute(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (d(str, objArr, i10, cancellationSignal)) {
            return;
        }
        a(str, i10, cancellationSignal);
        try {
            this.f33905b.execute(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public ParcelFileDescriptor executeForBlobFileDescriptor(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (d(str, objArr, i10, cancellationSignal)) {
            return null;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f33905b.executeForBlobFileDescriptor(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public int executeForChangedRowCount(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (d(str, objArr, i10, cancellationSignal)) {
            return 0;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f33905b.executeForChangedRowCount(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public int executeForCursorWindow(String str, Object[] objArr, CursorWindow cursorWindow, int i10, int i11, boolean z10, int i12, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        if (d(str, objArr, i12, cancellationSignal)) {
            cursorWindow.clear();
            return 0;
        }
        a(str, i12, cancellationSignal);
        try {
            return this.f33905b.executeForCursorWindow(str, objArr, cursorWindow, i10, i11, z10, cancellationSignal);
        } finally {
            g();
        }
    }

    public long executeForLastInsertedRowId(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (d(str, objArr, i10, cancellationSignal)) {
            return 0L;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f33905b.executeForLastInsertedRowId(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public long executeForLong(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (d(str, objArr, i10, cancellationSignal)) {
            return 0L;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f33905b.executeForLong(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public String executeForString(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (d(str, objArr, i10, cancellationSignal)) {
            return null;
        }
        a(str, i10, cancellationSignal);
        try {
            return this.f33905b.executeForString(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public void executeRaw(String str, Object[] objArr, int i10, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        a(str, i10, cancellationSignal);
        try {
            this.f33905b.executeRaw(str, objArr, cancellationSignal);
        } finally {
            g();
        }
    }

    public final void f(Transaction transaction) {
        transaction.mParent = this.f33908e;
        transaction.mListener = null;
        this.f33908e = transaction;
    }

    public final void g() {
        int i10 = this.f33907d - 1;
        this.f33907d = i10;
        if (i10 == 0) {
            try {
                this.f33904a.releaseConnection(this.f33905b);
            } finally {
                this.f33905b = null;
            }
        }
    }

    public final void h() {
        if (hasNestedTransaction()) {
            throw new IllegalStateException("Cannot perform this operation because a nested transaction is in progress.");
        }
    }

    public boolean hasConnection() {
        return this.f33905b != null;
    }

    public boolean hasNestedTransaction() {
        Transaction transaction = this.f33909f;
        return (transaction == null || transaction.mParent == null) ? false : true;
    }

    public boolean hasTransaction() {
        return this.f33909f != null;
    }

    public final void i() {
        if (this.f33909f == null) {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
    }

    public final void j() {
        Transaction transaction = this.f33909f;
        if (transaction != null && transaction.mMarkedSuccessful) {
            throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.  The only thing you can do now is call endTransaction().");
        }
    }

    public final boolean k(long j10, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        if (!this.f33904a.shouldYieldConnection(this.f33905b, this.f33906c)) {
            return false;
        }
        Transaction transaction = this.f33909f;
        int i10 = transaction.mMode;
        SQLiteTransactionListener sQLiteTransactionListener = transaction.mListener;
        int i11 = this.f33906c;
        c(cancellationSignal, true);
        if (j10 > 0) {
            try {
                Thread.sleep(j10);
            } catch (InterruptedException unused) {
            }
        }
        b(i10, sQLiteTransactionListener, i11, cancellationSignal);
        return true;
    }

    public void prepare(String str, int i10, CancellationSignal cancellationSignal, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        a(str, i10, cancellationSignal);
        try {
            this.f33905b.prepare(str, sQLiteStatementInfo);
        } finally {
            g();
        }
    }

    public void setTransactionSuccessful() {
        i();
        j();
        this.f33909f.mMarkedSuccessful = true;
    }

    public boolean yieldTransaction(long j10, boolean z10, CancellationSignal cancellationSignal) {
        if (z10) {
            i();
            j();
            h();
        } else {
            Transaction transaction = this.f33909f;
            if (transaction == null || transaction.mMarkedSuccessful || transaction.mParent != null) {
                return false;
            }
        }
        if (this.f33909f.mChildFailed) {
            return false;
        }
        return k(j10, cancellationSignal);
    }
}
