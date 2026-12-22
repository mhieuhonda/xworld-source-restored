package net.zetetic.database.sqlcipher;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Printer;
import com.tapjoy.TJAdUnitConstants;
import he.f;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import net.zetetic.database.sqlcipher.SQLiteDebug;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteConnectionPool implements Closeable {
    public static final int CONNECTION_FLAG_INTERACTIVE = 4;
    public static final int CONNECTION_FLAG_PRIMARY_CONNECTION_AFFINITY = 2;
    public static final int CONNECTION_FLAG_READ_ONLY = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SQLiteDatabaseConfiguration f33832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConnectionWaiter f33836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConnectionWaiter f33837i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SQLiteConnection f33839k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CloseGuard f33829a = CloseGuard.get();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33830b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f33831c = new AtomicBoolean();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f33838j = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WeakHashMap f33840l = new WeakHashMap();

    public enum AcquiredConnectionStatus {
        NORMAL,
        RECONFIGURE,
        DISCARD
    }

    public static final class ConnectionWaiter {
        public SQLiteConnection mAssignedConnection;
        public int mConnectionFlags;
        public RuntimeException mException;
        public ConnectionWaiter mNext;
        public int mNonce;
        public int mPriority;
        public String mSql;
        public long mStartTime;
        public Thread mThread;
        public boolean mWantPrimaryConnection;

        public ConnectionWaiter() {
        }
    }

    public SQLiteConnectionPool(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.f33832d = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        v();
    }

    public static int k(int i10) {
        return (i10 & 4) != 0 ? 1 : 0;
    }

    public static SQLiteConnectionPool open(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        SQLiteConnectionPool sQLiteConnectionPool = new SQLiteConnectionPool(sQLiteDatabaseConfiguration);
        sQLiteConnectionPool.q();
        return sQLiteConnectionPool;
    }

    public final void A() {
        SQLiteConnection sQLiteConnectionY;
        ConnectionWaiter connectionWaiter = this.f33837i;
        ConnectionWaiter connectionWaiter2 = null;
        boolean z10 = false;
        boolean z11 = false;
        while (connectionWaiter != null) {
            boolean z12 = true;
            if (this.f33834f) {
                try {
                    if (connectionWaiter.mWantPrimaryConnection || z10) {
                        sQLiteConnectionY = null;
                    } else {
                        sQLiteConnectionY = x(connectionWaiter.mSql, connectionWaiter.mConnectionFlags);
                        if (sQLiteConnectionY == null) {
                            z10 = true;
                        }
                    }
                    if (sQLiteConnectionY == null && !z11 && (sQLiteConnectionY = y(connectionWaiter.mConnectionFlags)) == null) {
                        z11 = true;
                    }
                    if (sQLiteConnectionY != null) {
                        connectionWaiter.mAssignedConnection = sQLiteConnectionY;
                    } else if (z10 && z11) {
                        return;
                    } else {
                        z12 = false;
                    }
                } catch (RuntimeException e10) {
                    connectionWaiter.mException = e10;
                }
            }
            ConnectionWaiter connectionWaiter3 = connectionWaiter.mNext;
            if (z12) {
                if (connectionWaiter2 != null) {
                    connectionWaiter2.mNext = connectionWaiter3;
                } else {
                    this.f33837i = connectionWaiter3;
                }
                connectionWaiter.mNext = null;
                LockSupport.unpark(connectionWaiter.mThread);
            } else {
                connectionWaiter2 = connectionWaiter;
            }
            connectionWaiter = connectionWaiter3;
        }
    }

    public SQLiteConnection acquireConnection(String str, int i10, CancellationSignal cancellationSignal) {
        return z(str, i10, cancellationSignal);
    }

    public final void c(ConnectionWaiter connectionWaiter) {
        if (connectionWaiter.mAssignedConnection == null && connectionWaiter.mException == null) {
            ConnectionWaiter connectionWaiter2 = null;
            for (ConnectionWaiter connectionWaiter3 = this.f33837i; connectionWaiter3 != connectionWaiter; connectionWaiter3 = connectionWaiter3.mNext) {
                connectionWaiter2 = connectionWaiter3;
            }
            if (connectionWaiter2 != null) {
                connectionWaiter2.mNext = connectionWaiter.mNext;
            } else {
                this.f33837i = connectionWaiter.mNext;
            }
            connectionWaiter.mException = new OperationCanceledException();
            LockSupport.unpark(connectionWaiter.mThread);
            A();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        i(false);
    }

    public void collectDbStats(ArrayList<SQLiteDebug.DbStats> arrayList) {
        synchronized (this.f33830b) {
            try {
                SQLiteConnection sQLiteConnection = this.f33839k;
                if (sQLiteConnection != null) {
                    sQLiteConnection.k(arrayList);
                }
                Iterator it = this.f33838j.iterator();
                while (it.hasNext()) {
                    ((SQLiteConnection) it.next()).k(arrayList);
                }
                Iterator it2 = this.f33840l.keySet().iterator();
                while (it2.hasNext()) {
                    ((SQLiteConnection) it2.next()).l(arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        e();
        SQLiteConnection sQLiteConnection = this.f33839k;
        if (sQLiteConnection != null) {
            f(sQLiteConnection);
            this.f33839k = null;
        }
    }

    public void dump(Printer printer, boolean z10) {
        synchronized (this.f33830b) {
            try {
                printer.println("Connection pool for " + this.f33832d.path + ":");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("  Open: ");
                sb2.append(this.f33834f);
                printer.println(sb2.toString());
                printer.println("  Max connections: " + this.f33833e);
                printer.println("  Available primary connection:");
                SQLiteConnection sQLiteConnection = this.f33839k;
                if (sQLiteConnection != null) {
                    sQLiteConnection.dump(printer, z10);
                } else {
                    printer.println("<none>");
                }
                printer.println("  Available non-primary connections:");
                int i10 = 0;
                if (this.f33838j.isEmpty()) {
                    printer.println("<none>");
                } else {
                    int size = this.f33838j.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ((SQLiteConnection) this.f33838j.get(i11)).dump(printer, z10);
                    }
                }
                printer.println("  Acquired connections:");
                if (this.f33840l.isEmpty()) {
                    printer.println("<none>");
                } else {
                    for (Map.Entry entry : this.f33840l.entrySet()) {
                        ((SQLiteConnection) entry.getKey()).p(printer, z10);
                        printer.println("  Status: " + entry.getValue());
                    }
                }
                printer.println("  Connection waiters:");
                if (this.f33837i != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ConnectionWaiter connectionWaiter = this.f33837i;
                    while (connectionWaiter != null) {
                        printer.println(i10 + ": waited for " + ((jUptimeMillis - connectionWaiter.mStartTime) * 0.001f) + " ms - thread=" + connectionWaiter.mThread + ", priority=" + connectionWaiter.mPriority + ", sql='" + connectionWaiter.mSql + "'");
                        connectionWaiter = connectionWaiter.mNext;
                        i10++;
                    }
                } else {
                    printer.println("<none>");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        int size = this.f33838j.size();
        for (int i10 = 0; i10 < size; i10++) {
            f((SQLiteConnection) this.f33838j.get(i10));
        }
        this.f33838j.clear();
    }

    public void enableLocalizedCollators() {
        SQLiteConnection sQLiteConnection;
        synchronized (this.f33830b) {
            try {
                if (!this.f33840l.isEmpty() || (sQLiteConnection = this.f33839k) == null) {
                    throw new IllegalStateException("Cannot enable localized collators while database is in use");
                }
                sQLiteConnection.enableLocalizedCollators();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(SQLiteConnection sQLiteConnection) {
        try {
            sQLiteConnection.j();
        } catch (RuntimeException e10) {
            Log.e("SQLiteConnectionPool", "Failed to close connection, its fate is now in the hands of the merciful GC: " + sQLiteConnection, e10);
        }
    }

    public void finalize() throws Throwable {
        try {
            i(true);
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        int size = this.f33838j.size();
        while (true) {
            int i10 = size - 1;
            if (size <= this.f33833e - 1) {
                return;
            }
            f((SQLiteConnection) this.f33838j.remove(i10));
            size = i10;
        }
    }

    public final void h() {
        n(AcquiredConnectionStatus.DISCARD);
    }

    public final void i(boolean z10) {
        CloseGuard closeGuard = this.f33829a;
        if (closeGuard != null) {
            if (z10) {
                closeGuard.warnIfOpen();
            }
            this.f33829a.close();
        }
        if (z10) {
            return;
        }
        synchronized (this.f33830b) {
            try {
                w();
                this.f33834f = false;
                d();
                int size = this.f33840l.size();
                if (size != 0) {
                    Log.i("SQLiteConnectionPool", "The connection pool for " + this.f33832d.label + " has been closed but there are still " + size + " connections in use.  They will be closed as they are released back to the pool.");
                }
                A();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void j(SQLiteConnection sQLiteConnection, int i10) {
        try {
            sQLiteConnection.F((i10 & 1) != 0);
            this.f33840l.put(sQLiteConnection, AcquiredConnectionStatus.NORMAL);
        } catch (RuntimeException e10) {
            Log.e("SQLiteConnectionPool", "Failed to prepare acquired connection for session, closing it: " + sQLiteConnection + ", connectionFlags=" + i10);
            f(sQLiteConnection);
            throw e10;
        }
    }

    public final boolean l(boolean z10, int i10) {
        ConnectionWaiter connectionWaiter = this.f33837i;
        if (connectionWaiter == null) {
            return false;
        }
        int iK = k(i10);
        while (iK <= connectionWaiter.mPriority) {
            if (z10 || !connectionWaiter.mWantPrimaryConnection) {
                return true;
            }
            connectionWaiter = connectionWaiter.mNext;
            if (connectionWaiter == null) {
                return false;
            }
        }
        return false;
    }

    public final void m(long j10, int i10) {
        int i11;
        Thread threadCurrentThread = Thread.currentThread();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("The connection pool for database '");
        sb2.append(this.f33832d.label);
        sb2.append("' has been unable to grant a connection to thread ");
        sb2.append(threadCurrentThread.getId());
        sb2.append(" (");
        sb2.append(threadCurrentThread.getName());
        sb2.append(") ");
        sb2.append("with flags 0x");
        sb2.append(Integer.toHexString(i10));
        sb2.append(" for ");
        sb2.append(j10 * 0.001f);
        sb2.append(" seconds.\n");
        ArrayList<String> arrayList = new ArrayList();
        int i12 = 0;
        if (this.f33840l.isEmpty()) {
            i11 = 0;
        } else {
            Iterator it = this.f33840l.keySet().iterator();
            i11 = 0;
            while (it.hasNext()) {
                String strM = ((SQLiteConnection) it.next()).m();
                if (strM != null) {
                    arrayList.add(strM);
                    i12++;
                } else {
                    i11++;
                }
            }
        }
        int size = this.f33838j.size();
        if (this.f33839k != null) {
            size++;
        }
        sb2.append("Connections: ");
        sb2.append(i12);
        sb2.append(" active, ");
        sb2.append(i11);
        sb2.append(" idle, ");
        sb2.append(size);
        sb2.append(" available.\n");
        if (!arrayList.isEmpty()) {
            sb2.append("\nRequests in progress:\n");
            for (String str : arrayList) {
                sb2.append("  ");
                sb2.append(str);
                sb2.append(f.LINE_SEPARATOR_UNIX);
            }
        }
        Log.w("SQLiteConnectionPool", sb2.toString());
    }

    public final void n(AcquiredConnectionStatus acquiredConnectionStatus) {
        if (this.f33840l.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f33840l.size());
        for (Map.Entry entry : this.f33840l.entrySet()) {
            AcquiredConnectionStatus acquiredConnectionStatus2 = (AcquiredConnectionStatus) entry.getValue();
            if (acquiredConnectionStatus != acquiredConnectionStatus2 && acquiredConnectionStatus2 != AcquiredConnectionStatus.DISCARD) {
                arrayList.add((SQLiteConnection) entry.getKey());
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f33840l.put((SQLiteConnection) arrayList.get(i10), acquiredConnectionStatus);
        }
    }

    public final ConnectionWaiter o(Thread thread, long j10, int i10, boolean z10, String str, int i11) {
        ConnectionWaiter connectionWaiter = this.f33836h;
        if (connectionWaiter != null) {
            this.f33836h = connectionWaiter.mNext;
            connectionWaiter.mNext = null;
        } else {
            connectionWaiter = new ConnectionWaiter();
        }
        connectionWaiter.mThread = thread;
        connectionWaiter.mStartTime = j10;
        connectionWaiter.mPriority = i10;
        connectionWaiter.mWantPrimaryConnection = z10;
        connectionWaiter.mSql = str;
        connectionWaiter.mConnectionFlags = i11;
        return connectionWaiter;
    }

    public void p() {
        Log.w("SQLiteConnectionPool", "A SQLiteConnection object for database '" + this.f33832d.label + "' was leaked!  Please fix your application to end transactions in progress properly and to close the database when it is no longer needed.");
        this.f33831c.set(true);
    }

    public final void q() {
        this.f33839k = r(this.f33832d, true);
        this.f33834f = true;
        this.f33829a.open(TJAdUnitConstants.String.CLOSE);
    }

    public final SQLiteConnection r(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, boolean z10) {
        int i10 = this.f33835g;
        this.f33835g = i10 + 1;
        return SQLiteConnection.v(this, sQLiteDatabaseConfiguration, i10, z10);
    }

    public void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        synchronized (this.f33830b) {
            try {
                w();
                boolean z10 = ((sQLiteDatabaseConfiguration.openFlags ^ this.f33832d.openFlags) & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0;
                if (z10) {
                    if (!this.f33840l.isEmpty()) {
                        throw new IllegalStateException("Write Ahead Logging (WAL) mode cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                    }
                    e();
                }
                if (sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled != this.f33832d.foreignKeyConstraintsEnabled && !this.f33840l.isEmpty()) {
                    throw new IllegalStateException("Foreign Key Constraints cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                }
                if (!Arrays.equals(sQLiteDatabaseConfiguration.password, this.f33832d.password)) {
                    this.f33839k.i(sQLiteDatabaseConfiguration.password);
                    this.f33832d.updateParametersFrom(sQLiteDatabaseConfiguration);
                    e();
                    s();
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.f33832d;
                if (sQLiteDatabaseConfiguration2.openFlags != sQLiteDatabaseConfiguration.openFlags) {
                    if (z10) {
                        d();
                    }
                    SQLiteConnection sQLiteConnectionR = r(sQLiteDatabaseConfiguration, true);
                    d();
                    h();
                    this.f33839k = sQLiteConnectionR;
                    this.f33832d.updateParametersFrom(sQLiteDatabaseConfiguration);
                    v();
                } else {
                    sQLiteDatabaseConfiguration2.updateParametersFrom(sQLiteDatabaseConfiguration);
                    v();
                    g();
                    s();
                }
                A();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void releaseConnection(SQLiteConnection sQLiteConnection) {
        synchronized (this.f33830b) {
            try {
                AcquiredConnectionStatus acquiredConnectionStatus = (AcquiredConnectionStatus) this.f33840l.remove(sQLiteConnection);
                if (acquiredConnectionStatus == null) {
                    throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
                }
                if (!this.f33834f) {
                    f(sQLiteConnection);
                } else if (sQLiteConnection.isPrimaryConnection()) {
                    if (t(sQLiteConnection, acquiredConnectionStatus)) {
                        this.f33839k = sQLiteConnection;
                    }
                    A();
                } else if (this.f33838j.size() >= this.f33833e - 1) {
                    f(sQLiteConnection);
                } else {
                    if (t(sQLiteConnection, acquiredConnectionStatus)) {
                        this.f33838j.add(sQLiteConnection);
                    }
                    A();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s() {
        SQLiteConnection sQLiteConnection = this.f33839k;
        if (sQLiteConnection != null) {
            try {
                sQLiteConnection.x(this.f33832d);
            } catch (RuntimeException e10) {
                Log.e("SQLiteConnectionPool", "Failed to reconfigure available primary connection, closing it: " + this.f33839k, e10);
                f(this.f33839k);
                this.f33839k = null;
            }
        }
        int size = this.f33838j.size();
        int i10 = 0;
        while (i10 < size) {
            SQLiteConnection sQLiteConnection2 = (SQLiteConnection) this.f33838j.get(i10);
            try {
                sQLiteConnection2.x(this.f33832d);
            } catch (RuntimeException e11) {
                Log.e("SQLiteConnectionPool", "Failed to reconfigure available non-primary connection, closing it: " + sQLiteConnection2, e11);
                f(sQLiteConnection2);
                this.f33838j.remove(i10);
                size += -1;
                i10--;
            }
            i10++;
        }
        n(AcquiredConnectionStatus.RECONFIGURE);
    }

    public boolean shouldYieldConnection(SQLiteConnection sQLiteConnection, int i10) {
        synchronized (this.f33830b) {
            try {
                if (!this.f33840l.containsKey(sQLiteConnection)) {
                    throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
                }
                if (!this.f33834f) {
                    return false;
                }
                return l(sQLiteConnection.isPrimaryConnection(), i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean t(SQLiteConnection sQLiteConnection, AcquiredConnectionStatus acquiredConnectionStatus) {
        if (acquiredConnectionStatus == AcquiredConnectionStatus.RECONFIGURE) {
            try {
                sQLiteConnection.x(this.f33832d);
            } catch (RuntimeException e10) {
                Log.e("SQLiteConnectionPool", "Failed to reconfigure released connection, closing it: " + sQLiteConnection, e10);
                acquiredConnectionStatus = AcquiredConnectionStatus.DISCARD;
            }
        }
        if (acquiredConnectionStatus != AcquiredConnectionStatus.DISCARD) {
            return true;
        }
        f(sQLiteConnection);
        return false;
    }

    public String toString() {
        return "SQLiteConnectionPool: " + this.f33832d.path;
    }

    public final void u(ConnectionWaiter connectionWaiter) {
        connectionWaiter.mNext = this.f33836h;
        connectionWaiter.mThread = null;
        connectionWaiter.mSql = null;
        connectionWaiter.mAssignedConnection = null;
        connectionWaiter.mException = null;
        connectionWaiter.mNonce++;
        this.f33836h = connectionWaiter;
    }

    public final void v() {
        if ((this.f33832d.openFlags & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0) {
            this.f33833e = SQLiteGlobal.getWALConnectionPoolSize();
        } else {
            this.f33833e = 1;
        }
    }

    public final void w() {
        if (!this.f33834f) {
            throw new IllegalStateException("Cannot perform this operation because the connection pool has been closed.");
        }
    }

    public final SQLiteConnection x(String str, int i10) {
        int size = this.f33838j.size();
        if (size > 1 && str != null) {
            for (int i11 = 0; i11 < size; i11++) {
                SQLiteConnection sQLiteConnection = (SQLiteConnection) this.f33838j.get(i11);
                if (sQLiteConnection.t(str)) {
                    this.f33838j.remove(i11);
                    j(sQLiteConnection, i10);
                    return sQLiteConnection;
                }
            }
        }
        if (size > 0) {
            SQLiteConnection sQLiteConnection2 = (SQLiteConnection) this.f33838j.remove(size - 1);
            j(sQLiteConnection2, i10);
            return sQLiteConnection2;
        }
        int size2 = this.f33840l.size();
        if (this.f33839k != null) {
            size2++;
        }
        if (size2 >= this.f33833e) {
            return null;
        }
        SQLiteConnection sQLiteConnectionR = r(this.f33832d, false);
        j(sQLiteConnectionR, i10);
        return sQLiteConnectionR;
    }

    public final SQLiteConnection y(int i10) {
        SQLiteConnection sQLiteConnection = this.f33839k;
        if (sQLiteConnection != null) {
            this.f33839k = null;
            j(sQLiteConnection, i10);
            return sQLiteConnection;
        }
        Iterator it = this.f33840l.keySet().iterator();
        while (it.hasNext()) {
            if (((SQLiteConnection) it.next()).isPrimaryConnection()) {
                return null;
            }
        }
        SQLiteConnection sQLiteConnectionR = r(this.f33832d, true);
        j(sQLiteConnectionR, i10);
        return sQLiteConnectionR;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final net.zetetic.database.sqlcipher.SQLiteConnection z(java.lang.String r18, int r19, android.os.CancellationSignal r20) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: net.zetetic.database.sqlcipher.SQLiteConnectionPool.z(java.lang.String, int, android.os.CancellationSignal):net.zetetic.database.sqlcipher.SQLiteConnection");
    }
}
