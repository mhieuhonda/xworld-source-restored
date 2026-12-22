package androidx.datastore.preferences.protobuf;

import com.appsflyer.AppsFlyerProperties;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f13368a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f13369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f13370c;

    static {
        Class clsE = e("java.io.FileOutputStream");
        f13369b = clsE;
        f13370c = b(clsE);
    }

    public static byte[] a() {
        SoftReference softReference = (SoftReference) f13368a.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    public static long b(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (r1.J()) {
                return r1.M(cls.getDeclaredField(AppsFlyerProperties.CHANNEL));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static byte[] c(int i10) {
        int iMax = Math.max(i10, 1024);
        byte[] bArrA = a();
        if (bArrA != null && !d(iMax, bArrA.length)) {
            return bArrA;
        }
        byte[] bArr = new byte[iMax];
        if (iMax <= 16384) {
            f(bArr);
        }
        return bArr;
    }

    public static boolean d(int i10, int i11) {
        return i11 < i10 && ((float) i11) < ((float) i10) * 0.5f;
    }

    public static Class e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void f(byte[] bArr) {
        f13368a.set(new SoftReference(bArr));
    }

    public static void g(ByteBuffer byteBuffer, OutputStream outputStream) {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!h(byteBuffer, outputStream)) {
                byte[] bArrC = c(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrC.length);
                    byteBuffer.get(bArrC, 0, iMin);
                    outputStream.write(bArrC, 0, iMin);
                }
            }
            e0.d(byteBuffer, iPosition);
        } catch (Throwable th2) {
            e0.d(byteBuffer, iPosition);
            throw th2;
        }
    }

    public static boolean h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j10 = f13370c;
        if (j10 < 0 || !f13369b.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) r1.H(outputStream, j10);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}
