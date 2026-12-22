package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.view.Surface;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
final class GifInfoHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f37630a;

    static {
        h.b();
    }

    public GifInfoHandle() {
    }

    private static native void bindSurface(long j10, Surface surface, long[] jArr);

    public static native int createTempNativeFileDescriptor() throws GifIOException;

    public static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z10) throws GifIOException;

    private static native void free(long j10);

    private static native long getAllocationByteCount(long j10);

    private static native String getComment(long j10);

    private static native int getCurrentFrameIndex(long j10);

    private static native int getCurrentLoop(long j10);

    private static native int getCurrentPosition(long j10);

    private static native int getDuration(long j10);

    private static native int getFrameDuration(long j10, int i10);

    private static native int getHeight(long j10);

    private static native int getLoopCount(long j10);

    private static native long getMetadataByteCount(long j10);

    private static native int getNativeErrorCode(long j10);

    private static native int getNumberOfFrames(long j10);

    private static native long[] getSavedState(long j10);

    private static native long getSourceLength(long j10);

    private static native int getWidth(long j10);

    private static native boolean isAnimationCompleted(long j10);

    private static native boolean isOpaque(long j10);

    public static int m(FileDescriptor fileDescriptor, boolean z10) throws ErrnoException {
        try {
            int iCreateTempNativeFileDescriptor = createTempNativeFileDescriptor();
            Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
            return iCreateTempNativeFileDescriptor;
        } finally {
            if (z10) {
                Os.close(fileDescriptor);
            }
        }
    }

    public static native long openByteArray(byte[] bArr) throws GifIOException;

    public static native long openDirectByteBuffer(ByteBuffer byteBuffer) throws GifIOException;

    public static native long openFile(String str) throws GifIOException;

    public static native long openNativeFileDescriptor(int i10, long j10) throws GifIOException;

    public static native long openStream(InputStream inputStream) throws GifIOException;

    private static native void postUnbindSurface(long j10);

    private static native long renderFrame(long j10, Bitmap bitmap);

    private static native boolean reset(long j10);

    private static native long restoreRemainder(long j10);

    private static native int restoreSavedState(long j10, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j10);

    private static native void seekToFrame(long j10, int i10, Bitmap bitmap);

    private static native void seekToTime(long j10, int i10, Bitmap bitmap);

    private static native void setLoopCount(long j10, char c10);

    private static native void setOptions(long j10, char c10, boolean z10);

    private static native void setSpeedFactor(long j10, float f10);

    public static long u(FileDescriptor fileDescriptor, long j10, boolean z10) throws GifIOException {
        int iM;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                iM = m(fileDescriptor, z10);
            } catch (Exception e10) {
                throw new GifIOException(GifError.OPEN_FAILED.errorCode, e10.getMessage());
            }
        } else {
            iM = extractNativeFileDescriptor(fileDescriptor, z10);
        }
        return openNativeFileDescriptor(iM, j10);
    }

    public static GifInfoHandle v(ContentResolver contentResolver, Uri uri) throws IOException {
        if (ShareInternalUtility.STAGING_PARAM.equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return new GifInfoHandle(assetFileDescriptorOpenAssetFileDescriptor);
        }
        throw new IOException("Could not open AssetFileDescriptor for " + uri);
    }

    public synchronized long A() {
        return restoreRemainder(this.f37630a);
    }

    public synchronized int B(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.f37630a, jArr, bitmap);
    }

    public synchronized void C() {
        saveRemainder(this.f37630a);
    }

    public synchronized void D(int i10, Bitmap bitmap) {
        seekToFrame(this.f37630a, i10, bitmap);
    }

    public synchronized void E(int i10, Bitmap bitmap) {
        seekToTime(this.f37630a, i10, bitmap);
    }

    public void F(int i10) {
        if (i10 < 0 || i10 > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.f37630a, (char) i10);
        }
    }

    public void G(char c10, boolean z10) {
        setOptions(this.f37630a, c10, z10);
    }

    public void H(float f10) {
        if (f10 <= 0.0f || Float.isNaN(f10)) {
            throw new IllegalArgumentException("Speed factor is not positive");
        }
        if (f10 < 4.656613E-10f) {
            f10 = 4.656613E-10f;
        }
        synchronized (this) {
            setSpeedFactor(this.f37630a, f10);
        }
    }

    public final void I(int i10) {
        int numberOfFrames = getNumberOfFrames(this.f37630a);
        if (i10 < 0 || i10 >= numberOfFrames) {
            throw new IndexOutOfBoundsException("Frame index is not in range <0;" + numberOfFrames + '>');
        }
    }

    public void a(Surface surface, long[] jArr) {
        bindSurface(this.f37630a, surface, jArr);
    }

    public synchronized long b() {
        return getAllocationByteCount(this.f37630a);
    }

    public synchronized String c() {
        return getComment(this.f37630a);
    }

    public synchronized int d() {
        return getCurrentFrameIndex(this.f37630a);
    }

    public synchronized int e() {
        return getCurrentLoop(this.f37630a);
    }

    public synchronized int f() {
        return getCurrentPosition(this.f37630a);
    }

    public void finalize() throws Throwable {
        try {
            x();
        } finally {
            super.finalize();
        }
    }

    public synchronized int g() {
        return getDuration(this.f37630a);
    }

    public synchronized int h(int i10) {
        I(i10);
        return getFrameDuration(this.f37630a, i10);
    }

    public synchronized int i() {
        return getHeight(this.f37630a);
    }

    public synchronized int j() {
        return getLoopCount(this.f37630a);
    }

    public synchronized long k() {
        return getMetadataByteCount(this.f37630a);
    }

    public synchronized int l() {
        return getNativeErrorCode(this.f37630a);
    }

    public synchronized int n() {
        return getNumberOfFrames(this.f37630a);
    }

    public synchronized long[] o() {
        return getSavedState(this.f37630a);
    }

    public synchronized long p() {
        return getSourceLength(this.f37630a);
    }

    public synchronized int q() {
        return getWidth(this.f37630a);
    }

    public synchronized boolean r() {
        return isAnimationCompleted(this.f37630a);
    }

    public synchronized boolean s() {
        return isOpaque(this.f37630a);
    }

    public synchronized boolean t() {
        return this.f37630a == 0;
    }

    public synchronized void w() {
        postUnbindSurface(this.f37630a);
    }

    public synchronized void x() {
        free(this.f37630a);
        this.f37630a = 0L;
    }

    public synchronized long y(Bitmap bitmap) {
        return renderFrame(this.f37630a, bitmap);
    }

    public synchronized boolean z() {
        return reset(this.f37630a);
    }

    public GifInfoHandle(FileDescriptor fileDescriptor) {
        this.f37630a = u(fileDescriptor, 0L, true);
    }

    public GifInfoHandle(byte[] bArr) {
        this.f37630a = openByteArray(bArr);
    }

    public GifInfoHandle(ByteBuffer byteBuffer) {
        this.f37630a = openDirectByteBuffer(byteBuffer);
    }

    public GifInfoHandle(String str) {
        this.f37630a = openFile(str);
    }

    public GifInfoHandle(InputStream inputStream) {
        if (inputStream.markSupported()) {
            this.f37630a = openStream(inputStream);
            return;
        }
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    public GifInfoHandle(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.f37630a = u(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), false);
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }
}
