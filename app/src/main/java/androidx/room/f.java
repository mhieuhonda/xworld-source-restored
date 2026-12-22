package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f15000m = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f15002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f15003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RoomDatabase f15004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicBoolean f15005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile f6.i f15007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f15008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.room.e f15009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u1.b f15010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f15011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f15012l;

    public class a implements Runnable {
        public a() {
        }

        public final Set a() {
            HashSet hashSet = new HashSet();
            Cursor cursorQuery = f.this.f15004d.query(new f6.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (cursorQuery.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorQuery.getInt(0)));
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            cursorQuery.close();
            if (!hashSet.isEmpty()) {
                f.this.f15007g.executeUpdateDelete();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock lockA = f.this.f15004d.a();
            Set setA = null;
            try {
                try {
                    lockA.lock();
                } finally {
                    lockA.unlock();
                }
            } catch (SQLiteException e10) {
                e = e10;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            } catch (IllegalStateException e11) {
                e = e11;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            }
            if (!f.this.b()) {
                lockA.unlock();
                return;
            }
            if (!f.this.f15005e.compareAndSet(true, false)) {
                lockA.unlock();
                return;
            }
            if (f.this.f15004d.inTransaction()) {
                lockA.unlock();
                return;
            }
            RoomDatabase roomDatabase = f.this.f15004d;
            if (roomDatabase.f14973f) {
                f6.e writableDatabase = roomDatabase.getOpenHelper().getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    setA = a();
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th2) {
                    writableDatabase.endTransaction();
                    throw th2;
                }
            } else {
                setA = a();
            }
            lockA.unlock();
            if (setA == null || setA.isEmpty()) {
                return;
            }
            synchronized (f.this.f15010j) {
                try {
                    Iterator<Map.Entry<Object, Object>> it = f.this.f15010j.iterator();
                    while (it.hasNext()) {
                        ((d) it.next().getValue()).a(setA);
                    }
                } finally {
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f15014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f15015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f15016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15018e;

        public b(int i10) {
            long[] jArr = new long[i10];
            this.f15014a = jArr;
            boolean[] zArr = new boolean[i10];
            this.f15015b = zArr;
            this.f15016c = new int[i10];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        public int[] a() {
            synchronized (this) {
                try {
                    if (this.f15017d && !this.f15018e) {
                        int length = this.f15014a.length;
                        int i10 = 0;
                        while (true) {
                            int i11 = 1;
                            if (i10 >= length) {
                                this.f15018e = true;
                                this.f15017d = false;
                                return this.f15016c;
                            }
                            boolean z10 = this.f15014a[i10] > 0;
                            boolean[] zArr = this.f15015b;
                            if (z10 != zArr[i10]) {
                                int[] iArr = this.f15016c;
                                if (!z10) {
                                    i11 = 2;
                                }
                                iArr[i10] = i11;
                            } else {
                                this.f15016c[i10] = 0;
                            }
                            zArr[i10] = z10;
                            i10++;
                        }
                    }
                    return null;
                } finally {
                }
            }
        }

        public boolean b(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f15014a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            z10 = true;
                            this.f15017d = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z10;
        }

        public boolean c(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f15014a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            z10 = true;
                            this.f15017d = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z10;
        }

        public void d() {
            synchronized (this) {
                this.f15018e = false;
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f15020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f15021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f15022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f15023d;

        public d(c cVar, int[] iArr, String[] strArr) {
            this.f15022c = cVar;
            this.f15020a = iArr;
            this.f15021b = strArr;
            if (iArr.length != 1) {
                this.f15023d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f15023d = DesugarCollections.unmodifiableSet(hashSet);
        }

        public void a(Set set) {
            int length = this.f15020a.length;
            Set<String> hashSet = null;
            for (int i10 = 0; i10 < length; i10++) {
                if (set.contains(Integer.valueOf(this.f15020a[i10]))) {
                    if (length == 1) {
                        hashSet = this.f15023d;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet<>(length);
                        }
                        hashSet.add(this.f15021b[i10]);
                    }
                }
            }
            if (hashSet != null) {
                this.f15022c.onInvalidated(hashSet);
            }
        }

        public void b(String[] strArr) {
            Set<String> set = null;
            if (this.f15021b.length == 1) {
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (strArr[i10].equalsIgnoreCase(this.f15021b[0])) {
                        set = this.f15023d;
                        break;
                    }
                    i10++;
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f15021b;
                    int length2 = strArr2.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length2) {
                            String str2 = strArr2[i11];
                            if (str2.equalsIgnoreCase(str)) {
                                hashSet.add(str2);
                                break;
                            }
                            i11++;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f15022c.onInvalidated(set);
            }
        }
    }

    public static class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f15024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference f15025c;

        public e(f fVar, c cVar) {
            super(cVar.f15019a);
            this.f15024b = fVar;
            this.f15025c = new WeakReference(cVar);
        }

        @Override // androidx.room.f.c
        public void onInvalidated(@NonNull Set<String> set) {
            c cVar = (c) this.f15025c.get();
            if (cVar == null) {
                this.f15024b.removeObserver(this);
            } else {
                cVar.onInvalidated(set);
            }
        }
    }

    public f(RoomDatabase roomDatabase, String... strArr) {
        this(roomDatabase, new HashMap(), Collections.EMPTY_MAP, strArr);
    }

    public static void a(StringBuilder sb2, String str, String str2) {
        sb2.append("`");
        sb2.append("room_table_modification_trigger_");
        sb2.append(str);
        sb2.append("_");
        sb2.append(str2);
        sb2.append("`");
    }

    @SuppressLint({"RestrictedApi"})
    public void addObserver(@NonNull c cVar) {
        d dVar;
        String[] strArrD = d(cVar.f15019a);
        int[] iArr = new int[strArrD.length];
        int length = strArrD.length;
        for (int i10 = 0; i10 < length; i10++) {
            Integer num = (Integer) this.f15001a.get(strArrD[i10].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + strArrD[i10]);
            }
            iArr[i10] = num.intValue();
        }
        d dVar2 = new d(cVar, iArr, strArrD);
        synchronized (this.f15010j) {
            dVar = (d) this.f15010j.putIfAbsent(cVar, dVar2);
        }
        if (dVar == null && this.f15008h.b(iArr)) {
            i();
        }
    }

    public void addWeakObserver(c cVar) {
        addObserver(new e(this, cVar));
    }

    public boolean b() {
        if (!this.f15004d.isOpen()) {
            return false;
        }
        if (!this.f15006f) {
            this.f15004d.getOpenHelper().getWritableDatabase();
        }
        if (this.f15006f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public void c(f6.e eVar) {
        synchronized (this) {
            try {
                if (this.f15006f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                eVar.execSQL("PRAGMA temp_store = MEMORY;");
                eVar.execSQL("PRAGMA recursive_triggers='ON';");
                eVar.execSQL("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                j(eVar);
                this.f15007g = eVar.compileStatement("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f15006f = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    public <T> g0 createLiveData(String[] strArr, Callable<T> callable) {
        return createLiveData(strArr, false, callable);
    }

    public final String[] d(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f15003c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.f15003c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public void e(Context context, String str) {
        this.f15011k = new g(context, str, this, this.f15004d.getQueryExecutor());
    }

    public final void f(f6.e eVar, int i10) {
        eVar.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f15002b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f15000m) {
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            a(sb2, str, str2);
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i10);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            eVar.execSQL(sb2.toString());
        }
    }

    public void g() {
        g gVar = this.f15011k;
        if (gVar != null) {
            gVar.a();
            this.f15011k = null;
        }
    }

    public final void h(f6.e eVar, int i10) {
        String str = this.f15002b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f15000m) {
            sb2.setLength(0);
            sb2.append("DROP TRIGGER IF EXISTS ");
            a(sb2, str, str2);
            eVar.execSQL(sb2.toString());
        }
    }

    public void i() {
        if (this.f15004d.isOpen()) {
            j(this.f15004d.getOpenHelper().getWritableDatabase());
        }
    }

    public void j(f6.e eVar) {
        if (eVar.inTransaction()) {
            return;
        }
        while (true) {
            try {
                Lock lockA = this.f15004d.a();
                lockA.lock();
                try {
                    int[] iArrA = this.f15008h.a();
                    if (iArrA == null) {
                        return;
                    }
                    int length = iArrA.length;
                    eVar.beginTransaction();
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            int i11 = iArrA[i10];
                            if (i11 == 1) {
                                f(eVar, i10);
                            } else if (i11 == 2) {
                                h(eVar, i10);
                            }
                        } finally {
                        }
                    }
                    eVar.setTransactionSuccessful();
                    eVar.endTransaction();
                    this.f15008h.d();
                } finally {
                    lockA.unlock();
                }
            } catch (SQLiteException | IllegalStateException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                return;
            }
        }
    }

    public final String[] k(String[] strArr) {
        String[] strArrD = d(strArr);
        for (String str : strArrD) {
            if (!this.f15001a.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        return strArrD;
    }

    public void notifyObserversByTableNames(String... strArr) {
        synchronized (this.f15010j) {
            try {
                for (Map.Entry<Object, Object> entry : this.f15010j) {
                    if (!((c) entry.getKey()).a()) {
                        ((d) entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void refreshVersionsAsync() {
        if (this.f15005e.compareAndSet(false, true)) {
            this.f15004d.getQueryExecutor().execute(this.f15012l);
        }
    }

    public void refreshVersionsSync() {
        i();
        this.f15012l.run();
    }

    @SuppressLint({"RestrictedApi"})
    public void removeObserver(@NonNull c cVar) {
        d dVar;
        synchronized (this.f15010j) {
            dVar = (d) this.f15010j.remove(cVar);
        }
        if (dVar == null || !this.f15008h.c(dVar.f15020a)) {
            return;
        }
        i();
    }

    public f(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f15005e = new AtomicBoolean(false);
        this.f15006f = false;
        this.f15010j = new u1.b();
        this.f15012l = new a();
        this.f15004d = roomDatabase;
        this.f15008h = new b(strArr.length);
        this.f15001a = new HashMap();
        this.f15003c = map2;
        this.f15009i = new androidx.room.e(roomDatabase);
        int length = strArr.length;
        this.f15002b = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f15001a.put(lowerCase, Integer.valueOf(i10));
            String str2 = map.get(strArr[i10]);
            if (str2 != null) {
                this.f15002b[i10] = str2.toLowerCase(locale);
            } else {
                this.f15002b[i10] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = value.toLowerCase(locale2);
            if (this.f15001a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(locale2);
                HashMap map3 = this.f15001a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    public <T> g0 createLiveData(String[] strArr, boolean z10, Callable<T> callable) {
        return this.f15009i.a(k(strArr), z10, callable);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f15019a;

        public c(@NonNull String str, String... strArr) {
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            this.f15019a = strArr2;
            strArr2[strArr.length] = str;
        }

        public boolean a() {
            return false;
        }

        public abstract void onInvalidated(@NonNull Set<String> set);

        public c(@NonNull String[] strArr) {
            this.f15019a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
    }
}
