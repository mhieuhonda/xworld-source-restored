package pd;

import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import yd.f;

/* JADX INFO: loaded from: classes7.dex */
public class e implements pd.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f37513d = {Bitmap.Config.ARGB_8888, null};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f37514e = {Bitmap.Config.RGB_565};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f37515f = {Bitmap.Config.ARGB_4444};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f37516g = {Bitmap.Config.ALPHA_8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f37517a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pd.b f37518b = new pd.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f37519c = new HashMap();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37520a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f37520a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37520a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37520a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37520a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f37521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bitmap.Config f37523c;

        public b(c cVar) {
            this.f37521a = cVar;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f37522b == bVar.f37522b) {
                    Bitmap.Config config = this.f37523c;
                    Bitmap.Config config2 = bVar.f37523c;
                    if (config == null) {
                        if (config2 == null) {
                            return true;
                        }
                    } else if (config.equals(config2)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f37522b * 31;
            Bitmap.Config config = this.f37523c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public void init(int i10, Bitmap.Config config) {
            this.f37522b = i10;
            this.f37523c = config;
        }

        @Override // pd.d
        public void offer() {
            this.f37521a.offer(this);
        }

        public String toString() {
            return e.d(this.f37522b, this.f37523c);
        }
    }

    public static class c extends pd.a {
        public b get(int i10, Bitmap.Config config) {
            b bVar = (b) get();
            bVar.init(i10, config);
            return bVar;
        }

        @Override // pd.a
        public b create() {
            return new b(this);
        }
    }

    public static String d(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public static Bitmap.Config[] e(Bitmap.Config config) {
        int i10 = a.f37520a[config.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? new Bitmap.Config[]{config} : f37516g : f37515f : f37514e : f37513d;
    }

    public final void b(Integer num, Bitmap.Config config) {
        NavigableMap navigableMapF = f(config);
        Integer num2 = (Integer) navigableMapF.get(num);
        if (num2.intValue() == 1) {
            navigableMapF.remove(num);
        } else {
            navigableMapF.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final pd.e.b c(pd.e.b r8, int r9, android.graphics.Bitmap.Config r10) {
        /*
            r7 = this;
            android.graphics.Bitmap$Config[] r0 = e(r10)
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L46
            r3 = r0[r2]
            java.util.NavigableMap r4 = r7.f(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            java.lang.Object r4 = r4.ceilingKey(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L43
            int r5 = r4.intValue()
            int r6 = r9 * 8
            if (r5 > r6) goto L43
            int r0 = r4.intValue()
            if (r0 != r9) goto L33
            if (r3 != 0) goto L2d
            if (r10 == 0) goto L46
            goto L33
        L2d:
            boolean r9 = r3.equals(r10)
            if (r9 != 0) goto L46
        L33:
            pd.e$c r9 = r7.f37517a
            r9.offer(r8)
            pd.e$c r8 = r7.f37517a
            int r9 = r4.intValue()
            pd.e$b r8 = r8.get(r9, r3)
            return r8
        L43:
            int r2 = r2 + 1
            goto L6
        L46:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: pd.e.c(pd.e$b, int, android.graphics.Bitmap$Config):pd.e$b");
    }

    public final NavigableMap f(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f37519c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f37519c.put(config, treeMap);
        return treeMap;
    }

    @Override // pd.c
    public Bitmap get(int i10, int i11, Bitmap.Config config) {
        int iComputeByteCount = f.computeByteCount(i10, i11, config);
        Bitmap bitmap = (Bitmap) this.f37518b.get(c(this.f37517a.get(iComputeByteCount, config), iComputeByteCount, config));
        if (bitmap != null) {
            b(Integer.valueOf(f.getByteCount(bitmap)), bitmap.getConfig());
            try {
                bitmap.reconfigure(i10, i11, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
                return bitmap;
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
                put(bitmap);
            }
        }
        return bitmap;
    }

    @Override // pd.c, nd.d
    public String getKey() {
        return "SizeConfigStrategy";
    }

    @Override // pd.c
    public int getSize(Bitmap bitmap) {
        return f.getByteCount(bitmap);
    }

    @Override // pd.c
    public String logBitmap(Bitmap bitmap) {
        return d(f.getByteCount(bitmap), bitmap.getConfig());
    }

    @Override // pd.c
    public void put(Bitmap bitmap) {
        b bVar = this.f37517a.get(f.getByteCount(bitmap), bitmap.getConfig());
        this.f37518b.put(bVar, bitmap);
        NavigableMap navigableMapF = f(bitmap.getConfig());
        Integer num = (Integer) navigableMapF.get(Integer.valueOf(bVar.f37522b));
        navigableMapF.put(Integer.valueOf(bVar.f37522b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // pd.c
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f37518b.removeLast();
        if (bitmap != null) {
            b(Integer.valueOf(f.getByteCount(bitmap)), bitmap.getConfig());
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f37518b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry entry : this.f37519c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f37519c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }

    @Override // pd.c
    public String logBitmap(int i10, int i11, Bitmap.Config config) {
        return d(f.computeByteCount(i10, i11, config), config);
    }
}
