package yd;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f47914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47921h;

    public c(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f47916c = i10;
        this.f47914a = new LinkedHashMap(0, 0.75f, true);
    }

    public final int a(Object obj, Object obj2) {
        int iSizeOf = sizeOf(obj, obj2);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    public Object create(Object obj) {
        return null;
    }

    public final synchronized int createCount() {
        return this.f47918e;
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final synchronized int evictionCount() {
        return this.f47919f;
    }

    public final Object get(Object obj) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f47914a.get(obj);
                if (obj2 != null) {
                    this.f47920g++;
                    return obj2;
                }
                this.f47921h++;
                Object objCreate = create(obj);
                if (objCreate == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f47918e++;
                        objPut = this.f47914a.put(obj, objCreate);
                        if (objPut != null) {
                            this.f47914a.put(obj, objPut);
                        } else {
                            this.f47915b += a(obj, objCreate);
                        }
                    } finally {
                    }
                }
                if (objPut != null) {
                    entryRemoved(false, obj, objCreate, objPut);
                    return objPut;
                }
                trimToSize(this.f47916c);
                return objCreate;
            } finally {
            }
        }
    }

    public final synchronized int hitCount() {
        return this.f47920g;
    }

    public final synchronized int maxSize() {
        return this.f47916c;
    }

    public final synchronized int missCount() {
        return this.f47921h;
    }

    public Object put(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f47917d++;
                this.f47915b += a(obj, obj2);
                objPut = this.f47914a.put(obj, obj2);
                if (objPut != null) {
                    this.f47915b -= a(obj, objPut);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objPut != null) {
            entryRemoved(false, obj, objPut, obj2);
        }
        trimToSize(this.f47916c);
        return objPut;
    }

    public final synchronized int putCount() {
        return this.f47917d;
    }

    public final Object remove(Object obj) {
        Object objRemove;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                objRemove = this.f47914a.remove(obj);
                if (objRemove != null) {
                    this.f47915b -= a(obj, objRemove);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objRemove != null) {
            entryRemoved(false, obj, objRemove, null);
        }
        return objRemove;
    }

    public final synchronized int size() {
        return this.f47915b;
    }

    public int sizeOf(Object obj, Object obj2) {
        return 1;
    }

    public final synchronized Map<Object, Object> snapshot() {
        return new LinkedHashMap(this.f47914a);
    }

    public final synchronized String toString() {
        int i10;
        int i11;
        try {
            i10 = this.f47920g;
            i11 = this.f47921h + i10;
        } catch (Throwable th2) {
            throw th2;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f47916c), Integer.valueOf(this.f47920g), Integer.valueOf(this.f47921h), Integer.valueOf(i11 != 0 ? (i10 * 100) / i11 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void trimToSize(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f47915b     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L55
            java.util.LinkedHashMap r0 = r4.f47914a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r4.f47915b     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L55
            goto L14
        L12:
            r5 = move-exception
            goto L74
        L14:
            int r0 = r4.f47915b     // Catch: java.lang.Throwable -> L12
            if (r0 <= r5) goto L53
            java.util.LinkedHashMap r0 = r4.f47914a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L53
        L21:
            java.util.LinkedHashMap r0 = r4.f47914a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap r2 = r4.f47914a     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f47915b     // Catch: java.lang.Throwable -> L12
            int r3 = r4.a(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r3
            r4.f47915b = r2     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f47919f     // Catch: java.lang.Throwable -> L12
            r3 = 1
            int r2 = r2 + r3
            r4.f47919f = r2     // Catch: java.lang.Throwable -> L12
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r4.entryRemoved(r3, r1, r0, r2)
            goto L0
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            return
        L55:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r5     // Catch: java.lang.Throwable -> L12
        L74:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yd.c.trimToSize(int):void");
    }

    public void entryRemoved(boolean z10, Object obj, Object obj2, Object obj3) {
    }
}
