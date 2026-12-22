package k2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.t1;
import androidx.camera.core.u1;
import androidx.camera.core.y1;
import androidx.camera.core.z1;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f29980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z1.a[] f29981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u1 f29982f;

    public class a implements z1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f29983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f29984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f29985c;

        public a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f29983a = i10;
            this.f29984b = i11;
            this.f29985c = byteBuffer;
        }

        @Override // androidx.camera.core.z1.a
        public ByteBuffer getBuffer() {
            return this.f29985c;
        }

        @Override // androidx.camera.core.z1.a
        public int getPixelStride() {
            return this.f29984b;
        }

        @Override // androidx.camera.core.z1.a
        public int getRowStride() {
            return this.f29983a;
        }
    }

    public class b implements u1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f29986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f29987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Matrix f29988c;

        public b(long j10, int i10, Matrix matrix) {
            this.f29986a = j10;
            this.f29987b = i10;
            this.f29988c = matrix;
        }

        @Override // androidx.camera.core.u1
        public /* bridge */ /* synthetic */ int getFlashState() {
            return t1.a(this);
        }

        @Override // androidx.camera.core.u1
        public int getRotationDegrees() {
            return this.f29987b;
        }

        @Override // androidx.camera.core.u1
        public Matrix getSensorToBufferTransformMatrix() {
            return new Matrix(this.f29988c);
        }

        @Override // androidx.camera.core.u1
        public s3 getTagBundle() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // androidx.camera.core.u1
        public long getTimestamp() {
            return this.f29986a;
        }

        @Override // androidx.camera.core.u1
        public void populateExifData(ExifData.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }
    }

    public y0(androidx.camera.core.processing.c0 c0Var) {
        this((Bitmap) c0Var.getData(), c0Var.getCropRect(), c0Var.getRotationDegrees(), c0Var.getSensorToBufferTransform(), c0Var.getCameraCaptureResult().getTimestamp());
    }

    public static u1 e(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    public static z1.a f(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.z1, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f29977a) {
            d();
            this.f29981e = null;
        }
    }

    public Bitmap createBitmap() {
        Bitmap bitmapCreateBitmapFromPlane;
        synchronized (this.f29977a) {
            d();
            bitmapCreateBitmapFromPlane = ImageUtil.createBitmapFromPlane(getPlanes(), getWidth(), getHeight());
        }
        return bitmapCreateBitmapFromPlane;
    }

    public final void d() {
        synchronized (this.f29977a) {
            androidx.core.util.i.checkState(this.f29981e != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.z1
    public Rect getCropRect() {
        Rect rect;
        synchronized (this.f29977a) {
            d();
            rect = this.f29980d;
        }
        return rect;
    }

    @Override // androidx.camera.core.z1
    public int getFormat() {
        synchronized (this.f29977a) {
            d();
        }
        return 1;
    }

    @Override // androidx.camera.core.z1
    public int getHeight() {
        int i10;
        synchronized (this.f29977a) {
            d();
            i10 = this.f29979c;
        }
        return i10;
    }

    @Override // androidx.camera.core.z1
    public Image getImage() {
        synchronized (this.f29977a) {
            d();
        }
        return null;
    }

    @Override // androidx.camera.core.z1
    public u1 getImageInfo() {
        u1 u1Var;
        synchronized (this.f29977a) {
            d();
            u1Var = this.f29982f;
        }
        return u1Var;
    }

    @Override // androidx.camera.core.z1
    public z1.a[] getPlanes() {
        z1.a[] aVarArr;
        synchronized (this.f29977a) {
            d();
            z1.a[] aVarArr2 = this.f29981e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.z1
    public int getWidth() {
        int i10;
        synchronized (this.f29977a) {
            d();
            i10 = this.f29978b;
        }
        return i10;
    }

    @Override // androidx.camera.core.z1
    public void setCropRect(Rect rect) {
        synchronized (this.f29977a) {
            try {
                d();
                if (rect != null) {
                    this.f29980d.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.z1
    public /* bridge */ /* synthetic */ Bitmap toBitmap() {
        return y1.a(this);
    }

    public y0(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(ImageUtil.createDirectByteBuffer(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public y0(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f29977a = new Object();
        this.f29978b = i11;
        this.f29979c = i12;
        this.f29980d = rect;
        this.f29982f = e(j10, i13, matrix);
        byteBuffer.rewind();
        this.f29981e = new z1.a[]{f(byteBuffer, i11 * i10, i10)};
    }
}
