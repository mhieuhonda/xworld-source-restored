package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0265b f18214a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f18215b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f18216c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f18217d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f18218e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f18219f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f18220g = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f18221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f18222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f18223c;

        public a(Class cls, int i10, Object obj) {
            this.f18221a = cls;
            this.f18222b = i10;
            this.f18223c = obj;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!com.fasterxml.jackson.databind.util.g.hasClass(obj, this.f18221a) || Array.getLength(obj) != this.f18222b) {
                return false;
            }
            for (int i10 = 0; i10 < this.f18222b; i10++) {
                Object obj2 = Array.get(this.f18223c, i10);
                Object obj3 = Array.get(obj, i10);
                if (obj2 != obj3 && obj2 != null && !obj2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.util.b$b, reason: collision with other inner class name */
    public static final class C0265b extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final boolean[] _constructArray(int i10) {
            return new boolean[i10];
        }
    }

    public static final class c extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final byte[] _constructArray(int i10) {
            return new byte[i10];
        }
    }

    public static final class d extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final double[] _constructArray(int i10) {
            return new double[i10];
        }
    }

    public static final class e extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final float[] _constructArray(int i10) {
            return new float[i10];
        }
    }

    public static final class f extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final int[] _constructArray(int i10) {
            return new int[i10];
        }
    }

    public static final class g extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final long[] _constructArray(int i10) {
            return new long[i10];
        }
    }

    public static final class h extends o {
        @Override // com.fasterxml.jackson.databind.util.o
        public final short[] _constructArray(int i10) {
            return new short[i10];
        }
    }

    public static <T> HashSet<T> arrayToSet(T[] tArr) {
        if (tArr == null) {
            return new HashSet<>();
        }
        HashSet<T> hashSet = new HashSet<>(tArr.length);
        for (T t10 : tArr) {
            hashSet.add(t10);
        }
        return hashSet;
    }

    public static Object getArrayComparator(Object obj) {
        return new a(obj.getClass(), Array.getLength(obj), obj);
    }

    public static <T> T[] insertInListNoDup(T[] tArr, T t10) {
        int length = tArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (tArr[i10] == t10) {
                if (i10 == 0) {
                    return tArr;
                }
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), length));
                System.arraycopy(tArr, 0, tArr2, 1, i10);
                tArr2[0] = t10;
                int i11 = i10 + 1;
                int i12 = length - i11;
                if (i12 > 0) {
                    System.arraycopy(tArr, i11, tArr2, i11, i12);
                }
                return tArr2;
            }
        }
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), length + 1));
        if (length > 0) {
            System.arraycopy(tArr, 0, tArr3, 1, length);
        }
        tArr3[0] = t10;
        return tArr3;
    }

    public C0265b getBooleanBuilder() {
        if (this.f18214a == null) {
            this.f18214a = new C0265b();
        }
        return this.f18214a;
    }

    public c getByteBuilder() {
        if (this.f18215b == null) {
            this.f18215b = new c();
        }
        return this.f18215b;
    }

    public d getDoubleBuilder() {
        if (this.f18220g == null) {
            this.f18220g = new d();
        }
        return this.f18220g;
    }

    public e getFloatBuilder() {
        if (this.f18219f == null) {
            this.f18219f = new e();
        }
        return this.f18219f;
    }

    public f getIntBuilder() {
        if (this.f18217d == null) {
            this.f18217d = new f();
        }
        return this.f18217d;
    }

    public g getLongBuilder() {
        if (this.f18218e == null) {
            this.f18218e = new g();
        }
        return this.f18218e;
    }

    public h getShortBuilder() {
        if (this.f18216c == null) {
            this.f18216c = new h();
        }
        return this.f18216c;
    }
}
