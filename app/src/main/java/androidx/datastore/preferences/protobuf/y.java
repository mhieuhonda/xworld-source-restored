package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final androidx.datastore.preferences.protobuf.i EMPTY_CODED_INPUT_STREAM;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f13594a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f13595b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f13596c = Charset.forName("ISO-8859-1");

    public interface a extends i {
        void addBoolean(boolean z10);

        boolean getBoolean(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ boolean isModifiable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ void makeImmutable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        a mutableCopyWithCapacity(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* bridge */ /* synthetic */ i mutableCopyWithCapacity(int i10);

        boolean setBoolean(int i10, boolean z10);
    }

    public interface b extends i {
        void addDouble(double d10);

        double getDouble(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ boolean isModifiable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ void makeImmutable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        b mutableCopyWithCapacity(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* bridge */ /* synthetic */ i mutableCopyWithCapacity(int i10);

        double setDouble(int i10, double d10);
    }

    public interface c {
        int getNumber();
    }

    public interface d {
        c findValueByNumber(int i10);
    }

    public interface e {
        boolean isInRange(int i10);
    }

    public interface f extends i {
        void addFloat(float f10);

        float getFloat(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ boolean isModifiable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ void makeImmutable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        f mutableCopyWithCapacity(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* bridge */ /* synthetic */ i mutableCopyWithCapacity(int i10);

        float setFloat(int i10, float f10);
    }

    public interface g extends i {
        void addInt(int i10);

        int getInt(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ boolean isModifiable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ void makeImmutable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        g mutableCopyWithCapacity(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* bridge */ /* synthetic */ i mutableCopyWithCapacity(int i10);

        int setInt(int i10, int i11);
    }

    public interface h extends i {
        void addLong(long j10);

        long getLong(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ boolean isModifiable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* synthetic */ void makeImmutable();

        @Override // androidx.datastore.preferences.protobuf.y.i
        h mutableCopyWithCapacity(int i10);

        @Override // androidx.datastore.preferences.protobuf.y.i
        /* bridge */ /* synthetic */ i mutableCopyWithCapacity(int i10);

        long setLong(int i10, long j10);
    }

    public interface i extends List, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        i mutableCopyWithCapacity(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(bArr);
        EMPTY_CODED_INPUT_STREAM = androidx.datastore.preferences.protobuf.i.newInstance(bArr);
    }

    public static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static byte[] byteArrayDefaultValue(String str) {
        return str.getBytes(f13596c);
    }

    public static ByteBuffer byteBufferDefaultValue(String str) {
        return ByteBuffer.wrap(byteArrayDefaultValue(str));
    }

    public static ByteString bytesDefaultValue(String str) {
        return ByteString.copyFrom(str.getBytes(f13596c));
    }

    public static int c(byte[] bArr, int i10, int i11) {
        int iE = e(i11, bArr, i10, i11);
        if (iE == 0) {
            return 1;
        }
        return iE;
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static Object d(Object obj, Object obj2) {
        return ((t0) obj).toBuilder().mergeFrom((t0) obj2).buildPartial();
    }

    public static int e(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static boolean equals(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        e0.a(byteBufferDuplicate);
        ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
        e0.a(byteBufferDuplicate2);
        return byteBufferDuplicate.equals(byteBufferDuplicate2);
    }

    public static <T extends t0> T getDefaultInstance(Class<T> cls) {
        try {
            Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to get default instance for " + cls, e10);
        }
    }

    public static int hashBoolean(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int hashCode(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + hashCode(it.next());
        }
        return iHashCode;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        int iHashCodeByteBuffer = 1;
        while (it.hasNext()) {
            iHashCodeByteBuffer = (iHashCodeByteBuffer * 31) + hashCodeByteBuffer(it.next());
        }
        return iHashCodeByteBuffer;
    }

    public static int hashEnum(c cVar) {
        return cVar.getNumber();
    }

    public static int hashEnumList(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashLong(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean isValidUtf8(ByteString byteString) {
        return byteString.isValidUtf8();
    }

    public static String stringDefaultValue(String str) {
        return new String(str.getBytes(f13596c), f13595b);
    }

    public static byte[] toByteArray(String str) {
        return str.getBytes(f13595b);
    }

    public static String toStringUtf8(byte[] bArr) {
        return new String(bArr, f13595b);
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return Utf8.t(bArr);
    }

    public static int hashCode(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int iE = e(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (iE == 0) {
                return 1;
            }
            return iE;
        }
        int iCapacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        e0.a(byteBufferDuplicate);
        int iCapacity2 = byteBuffer.capacity();
        while (byteBufferDuplicate.remaining() > 0) {
            int iRemaining = byteBufferDuplicate.remaining() <= iCapacity ? byteBufferDuplicate.remaining() : iCapacity;
            byteBufferDuplicate.get(bArr, 0, iRemaining);
            iCapacity2 = e(iCapacity2, bArr, 0, iRemaining);
        }
        if (iCapacity2 == 0) {
            return 1;
        }
        return iCapacity2;
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!equalsByteBuffer(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }
}
