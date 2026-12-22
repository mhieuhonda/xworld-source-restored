package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import f6.f;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RoomDatabase {
    public static final int MAX_BIND_PARAMETER_CNT = 999;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Executor f14968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f14969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f6.f f14970c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14973f;

    @Deprecated
    protected List<b> mCallbacks;

    @Deprecated
    protected volatile f6.e mDatabase;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantReadWriteLock f14974g = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadLocal f14975h = new ThreadLocal();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f14976i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f14971d = createInvalidationTracker();

    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean isLowRamDevice(@NonNull ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        @SuppressLint({"NewApi"})
        public JournalMode resolve(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || isLowRamDevice(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class f14977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f14978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f14979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList f14980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Executor f14981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Executor f14982f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public f.c f14983g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f14984h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f14986j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f14988l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Set f14990n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Set f14991o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f14992p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public File f14993q;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public JournalMode f14985i = JournalMode.AUTOMATIC;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f14987k = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final c f14989m = new c();

        public a(Context context, Class cls, String str) {
            this.f14979c = context;
            this.f14977a = cls;
            this.f14978b = str;
        }

        @NonNull
        public a addCallback(@NonNull b bVar) {
            if (this.f14980d == null) {
                this.f14980d = new ArrayList();
            }
            this.f14980d.add(bVar);
            return this;
        }

        @NonNull
        public a addMigrations(@NonNull b6.a... aVarArr) {
            if (this.f14991o == null) {
                this.f14991o = new HashSet();
            }
            for (b6.a aVar : aVarArr) {
                this.f14991o.add(Integer.valueOf(aVar.startVersion));
                this.f14991o.add(Integer.valueOf(aVar.endVersion));
            }
            this.f14989m.addMigrations(aVarArr);
            return this;
        }

        @NonNull
        public a allowMainThreadQueries() {
            this.f14984h = true;
            return this;
        }

        @NonNull
        @SuppressLint({"RestrictedApi"})
        public RoomDatabase build() {
            Executor executor;
            if (this.f14979c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.f14977a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor2 = this.f14981e;
            if (executor2 == null && this.f14982f == null) {
                Executor iOThreadExecutor = t1.c.getIOThreadExecutor();
                this.f14982f = iOThreadExecutor;
                this.f14981e = iOThreadExecutor;
            } else if (executor2 != null && this.f14982f == null) {
                this.f14982f = executor2;
            } else if (executor2 == null && (executor = this.f14982f) != null) {
                this.f14981e = executor;
            }
            Set<Integer> set = this.f14991o;
            if (set != null && this.f14990n != null) {
                for (Integer num : set) {
                    if (this.f14990n.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            if (this.f14983g == null) {
                this.f14983g = new androidx.sqlite.db.framework.d();
            }
            String str = this.f14992p;
            if (str != null || this.f14993q != null) {
                if (this.f14978b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                if (str != null && this.f14993q != null) {
                    throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                }
                this.f14983g = new n(str, this.f14993q, this.f14983g);
            }
            Context context = this.f14979c;
            androidx.room.a aVar = new androidx.room.a(context, this.f14978b, this.f14983g, this.f14989m, this.f14980d, this.f14984h, this.f14985i.resolve(context), this.f14981e, this.f14982f, this.f14986j, this.f14987k, this.f14988l, this.f14990n, this.f14992p, this.f14993q);
            RoomDatabase roomDatabase = (RoomDatabase) h.a(this.f14977a, "_Impl");
            roomDatabase.init(aVar);
            return roomDatabase;
        }

        @NonNull
        public a createFromAsset(@NonNull String str) {
            this.f14992p = str;
            return this;
        }

        @NonNull
        public a createFromFile(@NonNull File file) {
            this.f14993q = file;
            return this;
        }

        @NonNull
        public a enableMultiInstanceInvalidation() {
            this.f14986j = this.f14978b != null;
            return this;
        }

        @NonNull
        public a fallbackToDestructiveMigration() {
            this.f14987k = false;
            this.f14988l = true;
            return this;
        }

        @NonNull
        public a fallbackToDestructiveMigrationFrom(int... iArr) {
            if (this.f14990n == null) {
                this.f14990n = new HashSet(iArr.length);
            }
            for (int i10 : iArr) {
                this.f14990n.add(Integer.valueOf(i10));
            }
            return this;
        }

        @NonNull
        public a fallbackToDestructiveMigrationOnDowngrade() {
            this.f14987k = true;
            this.f14988l = true;
            return this;
        }

        @NonNull
        public a openHelperFactory(f.c cVar) {
            this.f14983g = cVar;
            return this;
        }

        @NonNull
        public a setJournalMode(@NonNull JournalMode journalMode) {
            this.f14985i = journalMode;
            return this;
        }

        @NonNull
        public a setQueryExecutor(@NonNull Executor executor) {
            this.f14981e = executor;
            return this;
        }

        @NonNull
        public a setTransactionExecutor(@NonNull Executor executor) {
            this.f14982f = executor;
            return this;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap f14994a = new HashMap();

        public final void a(b6.a aVar) {
            int i10 = aVar.startVersion;
            int i11 = aVar.endVersion;
            TreeMap treeMap = (TreeMap) this.f14994a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.f14994a.put(Integer.valueOf(i10), treeMap);
            }
            b6.a aVar2 = (b6.a) treeMap.get(Integer.valueOf(i11));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i11), aVar);
        }

        public void addMigrations(@NonNull b6.a... aVarArr) {
            for (b6.a aVar : aVarArr) {
                a(aVar);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
        
            return r6;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List b(java.util.List r6, boolean r7, int r8, int r9) {
            /*
                r5 = this;
            L0:
                if (r7 == 0) goto L5
                if (r8 >= r9) goto L52
                goto L7
            L5:
                if (r8 <= r9) goto L52
            L7:
                java.util.HashMap r0 = r5.f14994a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                java.lang.Object r0 = r0.get(r1)
                java.util.TreeMap r0 = (java.util.TreeMap) r0
                r1 = 0
                if (r0 != 0) goto L17
                return r1
            L17:
                if (r7 == 0) goto L1e
                java.util.NavigableSet r2 = r0.descendingKeySet()
                goto L22
            L1e:
                java.util.Set r2 = r0.keySet()
            L22:
                java.util.Iterator r2 = r2.iterator()
            L26:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L4a
                java.lang.Object r3 = r2.next()
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r4 = r3.intValue()
                if (r7 == 0) goto L3d
                if (r4 > r9) goto L26
                if (r4 <= r8) goto L26
                goto L41
            L3d:
                if (r4 < r9) goto L26
                if (r4 >= r8) goto L26
            L41:
                java.lang.Object r8 = r0.get(r3)
                r6.add(r8)
                r8 = 1
                goto L4d
            L4a:
                r0 = 0
                r4 = r8
                r8 = r0
            L4d:
                if (r8 != 0) goto L50
                return r1
            L50:
                r8 = r4
                goto L0
            L52:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.c.b(java.util.List, boolean, int, int):java.util.List");
        }

        public List<b6.a> findMigrationPath(int i10, int i11) {
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            return b(new ArrayList(), i11 > i10, i10, i11);
        }
    }

    public static boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public Lock a() {
        return this.f14974g.readLock();
    }

    public void assertNotMainThread() {
        if (!this.f14972e && b()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.f14975h.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        f6.e writableDatabase = this.f14970c.getWritableDatabase();
        this.f14971d.j(writableDatabase);
        writableDatabase.beginTransaction();
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.f14974g.writeLock();
            try {
                writeLock.lock();
                this.f14971d.g();
                this.f14970c.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public f6.i compileStatement(@NonNull String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.f14970c.getWritableDatabase().compileStatement(str);
    }

    @NonNull
    public abstract f createInvalidationTracker();

    @NonNull
    public abstract f6.f createOpenHelper(androidx.room.a aVar);

    @Deprecated
    public void endTransaction() {
        this.f14970c.getWritableDatabase().endTransaction();
        if (inTransaction()) {
            return;
        }
        this.f14971d.refreshVersionsAsync();
    }

    @NonNull
    public f getInvalidationTracker() {
        return this.f14971d;
    }

    @NonNull
    public f6.f getOpenHelper() {
        return this.f14970c;
    }

    @NonNull
    public Executor getQueryExecutor() {
        return this.f14968a;
    }

    @NonNull
    public Executor getTransactionExecutor() {
        return this.f14969b;
    }

    public boolean inTransaction() {
        return this.f14970c.getWritableDatabase().inTransaction();
    }

    public void init(@NonNull androidx.room.a aVar) {
        f6.f fVarCreateOpenHelper = createOpenHelper(aVar);
        this.f14970c = fVarCreateOpenHelper;
        if (fVarCreateOpenHelper instanceof m) {
            ((m) fVarCreateOpenHelper).b(aVar);
        }
        boolean z10 = aVar.journalMode == JournalMode.WRITE_AHEAD_LOGGING;
        this.f14970c.setWriteAheadLoggingEnabled(z10);
        this.mCallbacks = aVar.callbacks;
        this.f14968a = aVar.queryExecutor;
        this.f14969b = new p(aVar.transactionExecutor);
        this.f14972e = aVar.allowMainThreadQueries;
        this.f14973f = z10;
        if (aVar.multiInstanceInvalidation) {
            this.f14971d.e(aVar.context, aVar.name);
        }
    }

    public void internalInitInvalidationTracker(@NonNull f6.e eVar) {
        this.f14971d.c(eVar);
    }

    public boolean isOpen() {
        f6.e eVar = this.mDatabase;
        return eVar != null && eVar.isOpen();
    }

    @NonNull
    public Cursor query(@NonNull String str, Object[] objArr) {
        return this.f14970c.getWritableDatabase().query(new f6.a(str, objArr));
    }

    public void runInTransaction(@NonNull Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.f14970c.getWritableDatabase().setTransactionSuccessful();
    }

    @NonNull
    public Cursor query(@NonNull f6.h hVar) {
        return query(hVar, (CancellationSignal) null);
    }

    @NonNull
    public Cursor query(@NonNull f6.h hVar, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return this.f14970c.getWritableDatabase().query(hVar, cancellationSignal);
        }
        return this.f14970c.getWritableDatabase().query(hVar);
    }

    public <V> V runInTransaction(@NonNull Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V vCall = callable.call();
                setTransactionSuccessful();
                return vCall;
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception e11) {
                c6.e.reThrow(e11);
                endTransaction();
                return null;
            }
        } finally {
            endTransaction();
        }
    }

    public static abstract class b {
        public void onCreate(@NonNull f6.e eVar) {
        }

        public void onDestructiveMigration(@NonNull f6.e eVar) {
        }

        public void onOpen(@NonNull f6.e eVar) {
        }
    }
}
