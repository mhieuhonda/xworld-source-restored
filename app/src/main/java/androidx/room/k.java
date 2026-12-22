package androidx.room;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class k implements f6.h, f6.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap f15051i = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f15052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f15053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f15054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f15055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f15056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f15057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15059h;

    public static class a implements f6.g {
        public a() {
        }

        @Override // f6.g
        public void bindBlob(int i10, byte[] bArr) {
            k.this.bindBlob(i10, bArr);
        }

        @Override // f6.g
        public void bindDouble(int i10, double d10) {
            k.this.bindDouble(i10, d10);
        }

        @Override // f6.g
        public void bindLong(int i10, long j10) {
            k.this.bindLong(i10, j10);
        }

        @Override // f6.g
        public void bindNull(int i10) {
            k.this.bindNull(i10);
        }

        @Override // f6.g
        public void bindString(int i10, String str) {
            k.this.bindString(i10, str);
        }

        @Override // f6.g
        public void clearBindings() {
            k.this.clearBindings();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public k(int i10) {
        this.f15058g = i10;
        int i11 = i10 + 1;
        this.f15057f = new int[i11];
        this.f15053b = new long[i11];
        this.f15054c = new double[i11];
        this.f15055d = new String[i11];
        this.f15056e = new byte[i11][];
    }

    public static k acquire(String str, int i10) {
        TreeMap treeMap = f15051i;
        synchronized (treeMap) {
            try {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    k kVar = new k(i10);
                    kVar.a(str, i10);
                    return kVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                k kVar2 = (k) entryCeilingEntry.getValue();
                kVar2.a(str, i10);
                return kVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static k copyFrom(f6.h hVar) {
        k kVarAcquire = acquire(hVar.getSql(), hVar.getArgCount());
        hVar.bindTo(kVarAcquire.new a());
        return kVarAcquire;
    }

    public static void d() {
        TreeMap treeMap = f15051i;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i10 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i10;
        }
    }

    public void a(String str, int i10) {
        this.f15052a = str;
        this.f15059h = i10;
    }

    @Override // f6.g
    public void bindBlob(int i10, byte[] bArr) {
        this.f15057f[i10] = 5;
        this.f15056e[i10] = bArr;
    }

    @Override // f6.g
    public void bindDouble(int i10, double d10) {
        this.f15057f[i10] = 3;
        this.f15054c[i10] = d10;
    }

    @Override // f6.g
    public void bindLong(int i10, long j10) {
        this.f15057f[i10] = 2;
        this.f15053b[i10] = j10;
    }

    @Override // f6.g
    public void bindNull(int i10) {
        this.f15057f[i10] = 1;
    }

    @Override // f6.g
    public void bindString(int i10, String str) {
        this.f15057f[i10] = 4;
        this.f15055d[i10] = str;
    }

    @Override // f6.h
    public void bindTo(f6.g gVar) {
        for (int i10 = 1; i10 <= this.f15059h; i10++) {
            int i11 = this.f15057f[i10];
            if (i11 == 1) {
                gVar.bindNull(i10);
            } else if (i11 == 2) {
                gVar.bindLong(i10, this.f15053b[i10]);
            } else if (i11 == 3) {
                gVar.bindDouble(i10, this.f15054c[i10]);
            } else if (i11 == 4) {
                gVar.bindString(i10, this.f15055d[i10]);
            } else if (i11 == 5) {
                gVar.bindBlob(i10, this.f15056e[i10]);
            }
        }
    }

    @Override // f6.g
    public void clearBindings() {
        Arrays.fill(this.f15057f, 1);
        Arrays.fill(this.f15055d, (Object) null);
        Arrays.fill(this.f15056e, (Object) null);
        this.f15052a = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void copyArgumentsFrom(k kVar) {
        int argCount = kVar.getArgCount() + 1;
        System.arraycopy(kVar.f15057f, 0, this.f15057f, 0, argCount);
        System.arraycopy(kVar.f15053b, 0, this.f15053b, 0, argCount);
        System.arraycopy(kVar.f15055d, 0, this.f15055d, 0, argCount);
        System.arraycopy(kVar.f15056e, 0, this.f15056e, 0, argCount);
        System.arraycopy(kVar.f15054c, 0, this.f15054c, 0, argCount);
    }

    @Override // f6.h
    public int getArgCount() {
        return this.f15059h;
    }

    @Override // f6.h
    public String getSql() {
        return this.f15052a;
    }

    public void release() {
        TreeMap treeMap = f15051i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f15058g), this);
            d();
        }
    }
}
