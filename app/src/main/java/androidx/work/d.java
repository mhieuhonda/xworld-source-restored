package androidx.work;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.NonNull;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @SuppressLint({"MinMaxConstant"})
    public static final int MAX_DATA_BYTES = 10240;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f15784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15783b = j.tagWithPrefix("Data");
    public static final d EMPTY = new a().build();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map f15785a = new HashMap();

        @NonNull
        public d build() throws Throwable {
            d dVar = new d((Map<String, ?>) this.f15785a);
            d.toByteArrayInternal(dVar);
            return dVar;
        }

        @NonNull
        public a put(@NonNull String str, Object obj) {
            if (obj == null) {
                this.f15785a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f15785a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f15785a.put(str, d.convertPrimitiveBooleanArray((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f15785a.put(str, d.convertPrimitiveByteArray((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f15785a.put(str, d.convertPrimitiveIntArray((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f15785a.put(str, d.convertPrimitiveLongArray((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f15785a.put(str, d.convertPrimitiveFloatArray((float[]) obj));
                return this;
            }
            if (cls != double[].class) {
                throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
            }
            this.f15785a.put(str, d.convertPrimitiveDoubleArray((double[]) obj));
            return this;
        }

        @NonNull
        public a putAll(@NonNull d dVar) {
            putAll(dVar.f15784a);
            return this;
        }

        @NonNull
        public a putBoolean(@NonNull String str, boolean z10) {
            this.f15785a.put(str, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        public a putBooleanArray(@NonNull String str, @NonNull boolean[] zArr) {
            this.f15785a.put(str, d.convertPrimitiveBooleanArray(zArr));
            return this;
        }

        @NonNull
        public a putByte(@NonNull String str, byte b10) {
            this.f15785a.put(str, Byte.valueOf(b10));
            return this;
        }

        @NonNull
        public a putByteArray(@NonNull String str, @NonNull byte[] bArr) {
            this.f15785a.put(str, d.convertPrimitiveByteArray(bArr));
            return this;
        }

        @NonNull
        public a putDouble(@NonNull String str, double d10) {
            this.f15785a.put(str, Double.valueOf(d10));
            return this;
        }

        @NonNull
        public a putDoubleArray(@NonNull String str, @NonNull double[] dArr) {
            this.f15785a.put(str, d.convertPrimitiveDoubleArray(dArr));
            return this;
        }

        @NonNull
        public a putFloat(@NonNull String str, float f10) {
            this.f15785a.put(str, Float.valueOf(f10));
            return this;
        }

        @NonNull
        public a putFloatArray(@NonNull String str, @NonNull float[] fArr) {
            this.f15785a.put(str, d.convertPrimitiveFloatArray(fArr));
            return this;
        }

        @NonNull
        public a putInt(@NonNull String str, int i10) {
            this.f15785a.put(str, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public a putIntArray(@NonNull String str, @NonNull int[] iArr) {
            this.f15785a.put(str, d.convertPrimitiveIntArray(iArr));
            return this;
        }

        @NonNull
        public a putLong(@NonNull String str, long j10) {
            this.f15785a.put(str, Long.valueOf(j10));
            return this;
        }

        @NonNull
        public a putLongArray(@NonNull String str, @NonNull long[] jArr) {
            this.f15785a.put(str, d.convertPrimitiveLongArray(jArr));
            return this;
        }

        @NonNull
        public a putString(@NonNull String str, String str2) {
            this.f15785a.put(str, str2);
            return this;
        }

        @NonNull
        public a putStringArray(@NonNull String str, @NonNull String[] strArr) {
            this.f15785a.put(str, strArr);
            return this;
        }

        @NonNull
        public a putAll(@NonNull Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    public d(@NonNull d dVar) {
        this.f15784a = new HashMap(dVar.f15784a);
    }

    @NonNull
    public static Boolean[] convertPrimitiveBooleanArray(@NonNull boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i10 = 0; i10 < zArr.length; i10++) {
            boolArr[i10] = Boolean.valueOf(zArr[i10]);
        }
        return boolArr;
    }

    @NonNull
    public static Byte[] convertPrimitiveByteArray(@NonNull byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = Byte.valueOf(bArr[i10]);
        }
        return bArr2;
    }

    @NonNull
    public static Double[] convertPrimitiveDoubleArray(@NonNull double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            dArr2[i10] = Double.valueOf(dArr[i10]);
        }
        return dArr2;
    }

    @NonNull
    public static Float[] convertPrimitiveFloatArray(@NonNull float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = Float.valueOf(fArr[i10]);
        }
        return fArr2;
    }

    @NonNull
    public static Integer[] convertPrimitiveIntArray(@NonNull int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            numArr[i10] = Integer.valueOf(iArr[i10]);
        }
        return numArr;
    }

    @NonNull
    public static Long[] convertPrimitiveLongArray(@NonNull long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i10 = 0; i10 < jArr.length; i10++) {
            lArr[i10] = Long.valueOf(jArr[i10]);
        }
        return lArr;
    }

    @NonNull
    public static boolean[] convertToPrimitiveArray(@NonNull Boolean[] boolArr) {
        boolean[] zArr = new boolean[boolArr.length];
        for (int i10 = 0; i10 < boolArr.length; i10++) {
            zArr[i10] = boolArr[i10].booleanValue();
        }
        return zArr;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:4|(7:58|5|61|6|(2:8|9)|52|16)|56|20|36|37) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        android.util.Log.e(androidx.work.d.f15783b, "Error in Data#fromByteArray: ", r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.work.d fromByteArray(@androidx.annotation.NonNull byte[] r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            int r1 = r7.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L80
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L46 java.lang.ClassNotFoundException -> L4a java.io.IOException -> L4f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L46 java.lang.ClassNotFoundException -> L4a java.io.IOException -> L4f
            int r7 = r3.readInt()     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
        L1b:
            if (r7 <= 0) goto L31
            java.lang.String r4 = r3.readUTF()     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
            java.lang.Object r5 = r3.readObject()     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
            int r7 = r7 + (-1)
            goto L1b
        L2b:
            r7 = move-exception
            goto L69
        L2d:
            r7 = move-exception
            goto L51
        L2f:
            r7 = move-exception
            goto L51
        L31:
            r3.close()     // Catch: java.io.IOException -> L35
            goto L3b
        L35:
            r7 = move-exception
            java.lang.String r3 = androidx.work.d.f15783b
            android.util.Log.e(r3, r0, r7)
        L3b:
            r2.close()     // Catch: java.io.IOException -> L3f
            goto L63
        L3f:
            r7 = move-exception
            java.lang.String r2 = androidx.work.d.f15783b
            android.util.Log.e(r2, r0, r7)
            goto L63
        L46:
            r1 = move-exception
            r3 = r7
            r7 = r1
            goto L69
        L4a:
            r3 = move-exception
        L4b:
            r6 = r3
            r3 = r7
            r7 = r6
            goto L51
        L4f:
            r3 = move-exception
            goto L4b
        L51:
            java.lang.String r4 = androidx.work.d.f15783b     // Catch: java.lang.Throwable -> L2b
            android.util.Log.e(r4, r0, r7)     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L3b
            r3.close()     // Catch: java.io.IOException -> L5c
            goto L3b
        L5c:
            r7 = move-exception
            java.lang.String r3 = androidx.work.d.f15783b
            android.util.Log.e(r3, r0, r7)
            goto L3b
        L63:
            androidx.work.d r7 = new androidx.work.d
            r7.<init>(r1)
            return r7
        L69:
            if (r3 == 0) goto L75
            r3.close()     // Catch: java.io.IOException -> L6f
            goto L75
        L6f:
            r1 = move-exception
            java.lang.String r3 = androidx.work.d.f15783b
            android.util.Log.e(r3, r0, r1)
        L75:
            r2.close()     // Catch: java.io.IOException -> L79
            goto L7f
        L79:
            r1 = move-exception
            java.lang.String r2 = androidx.work.d.f15783b
            android.util.Log.e(r2, r0, r1)
        L7f:
            throw r7
        L80:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.d.fromByteArray(byte[]):androidx.work.d");
    }

    @NonNull
    public static byte[] toByteArrayInternal(@NonNull d dVar) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e = e10;
        }
        try {
            objectOutputStream.writeInt(dVar.size());
            for (Map.Entry entry : dVar.f15784a.entrySet()) {
                objectOutputStream.writeUTF((String) entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException e11) {
                Log.e(f15783b, "Error in Data#toByteArray: ", e11);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e12) {
                Log.e(f15783b, "Error in Data#toByteArray: ", e12);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e13) {
            e = e13;
            objectOutputStream2 = objectOutputStream;
            Log.e(f15783b, "Error in Data#toByteArray: ", e);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e14) {
                    Log.e(f15783b, "Error in Data#toByteArray: ", e14);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e15) {
                Log.e(f15783b, "Error in Data#toByteArray: ", e15);
            }
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e16) {
                    Log.e(f15783b, "Error in Data#toByteArray: ", e16);
                }
            }
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (IOException e17) {
                Log.e(f15783b, "Error in Data#toByteArray: ", e17);
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Set<String> setKeySet = this.f15784a.keySet();
        if (!setKeySet.equals(dVar.f15784a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f15784a.get(str);
            Object obj3 = dVar.f15784a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    public boolean getBoolean(@NonNull String str, boolean z10) {
        Object obj = this.f15784a.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z10;
    }

    public boolean[] getBooleanArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof Boolean[]) {
            return convertToPrimitiveArray((Boolean[]) obj);
        }
        return null;
    }

    public byte getByte(@NonNull String str, byte b10) {
        Object obj = this.f15784a.get(str);
        return obj instanceof Byte ? ((Byte) obj).byteValue() : b10;
    }

    public byte[] getByteArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof Byte[]) {
            return convertToPrimitiveArray((Byte[]) obj);
        }
        return null;
    }

    public double getDouble(@NonNull String str, double d10) {
        Object obj = this.f15784a.get(str);
        return obj instanceof Double ? ((Double) obj).doubleValue() : d10;
    }

    public double[] getDoubleArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof Double[]) {
            return convertToPrimitiveArray((Double[]) obj);
        }
        return null;
    }

    public float getFloat(@NonNull String str, float f10) {
        Object obj = this.f15784a.get(str);
        return obj instanceof Float ? ((Float) obj).floatValue() : f10;
    }

    public float[] getFloatArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof Float[]) {
            return convertToPrimitiveArray((Float[]) obj);
        }
        return null;
    }

    public int getInt(@NonNull String str, int i10) {
        Object obj = this.f15784a.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i10;
    }

    public int[] getIntArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof Integer[]) {
            return convertToPrimitiveArray((Integer[]) obj);
        }
        return null;
    }

    @NonNull
    public Map<String, Object> getKeyValueMap() {
        return DesugarCollections.unmodifiableMap(this.f15784a);
    }

    public long getLong(@NonNull String str, long j10) {
        Object obj = this.f15784a.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j10;
    }

    public long[] getLongArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof Long[]) {
            return convertToPrimitiveArray((Long[]) obj);
        }
        return null;
    }

    public String getString(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public String[] getStringArray(@NonNull String str) {
        Object obj = this.f15784a.get(str);
        if (obj instanceof String[]) {
            return (String[]) obj;
        }
        return null;
    }

    public <T> boolean hasKeyWithValueOfType(@NonNull String str, @NonNull Class<T> cls) {
        Object obj = this.f15784a.get(str);
        return obj != null && cls.isAssignableFrom(obj.getClass());
    }

    public int hashCode() {
        return this.f15784a.hashCode() * 31;
    }

    public int size() {
        return this.f15784a.size();
    }

    @NonNull
    public byte[] toByteArray() {
        return toByteArrayInternal(this);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Data {");
        if (!this.f15784a.isEmpty()) {
            for (String str : this.f15784a.keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                Object obj = this.f15784a.get(str);
                if (obj instanceof Object[]) {
                    sb2.append(Arrays.toString((Object[]) obj));
                } else {
                    sb2.append(obj);
                }
                sb2.append(", ");
            }
        }
        sb2.append("}");
        return sb2.toString();
    }

    public d(@NonNull Map<String, ?> map) {
        this.f15784a = new HashMap(map);
    }

    @NonNull
    public static byte[] convertToPrimitiveArray(@NonNull Byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = bArr[i10].byteValue();
        }
        return bArr2;
    }

    @NonNull
    public static int[] convertToPrimitiveArray(@NonNull Integer[] numArr) {
        int[] iArr = new int[numArr.length];
        for (int i10 = 0; i10 < numArr.length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    @NonNull
    public static long[] convertToPrimitiveArray(@NonNull Long[] lArr) {
        long[] jArr = new long[lArr.length];
        for (int i10 = 0; i10 < lArr.length; i10++) {
            jArr[i10] = lArr[i10].longValue();
        }
        return jArr;
    }

    @NonNull
    public static float[] convertToPrimitiveArray(@NonNull Float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = fArr[i10].floatValue();
        }
        return fArr2;
    }

    @NonNull
    public static double[] convertToPrimitiveArray(@NonNull Double[] dArr) {
        double[] dArr2 = new double[dArr.length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            dArr2[i10] = dArr[i10].doubleValue();
        }
        return dArr2;
    }
}
