package androidx.camera.core;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.impl.s3;
import androidx.camera.core.z1;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f2470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0016a[] f2471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u1 f2472c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    public static final class C0016a implements z1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image.Plane f2473a;

        public C0016a(Image.Plane plane) {
            this.f2473a = plane;
        }

        @Override // androidx.camera.core.z1.a
        public ByteBuffer getBuffer() {
            return this.f2473a.getBuffer();
        }

        @Override // androidx.camera.core.z1.a
        public int getPixelStride() {
            return this.f2473a.getPixelStride();
        }

        @Override // androidx.camera.core.z1.a
        public int getRowStride() {
            return this.f2473a.getRowStride();
        }
    }

    public a(Image image) {
        this.f2470a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f2471b = new C0016a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f2471b[i10] = new C0016a(planes[i10]);
            }
        } else {
            this.f2471b = new C0016a[0];
        }
        this.f2472c = c2.create(s3.emptyBundle(), image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // androidx.camera.core.z1, java.lang.AutoCloseable
    public void close() {
        this.f2470a.close();
    }

    @Override // androidx.camera.core.z1
    public Rect getCropRect() {
        return this.f2470a.getCropRect();
    }

    @Override // androidx.camera.core.z1
    public int getFormat() {
        return this.f2470a.getFormat();
    }

    @Override // androidx.camera.core.z1
    public int getHeight() {
        return this.f2470a.getHeight();
    }

    @Override // androidx.camera.core.z1
    public Image getImage() {
        return this.f2470a;
    }

    @Override // androidx.camera.core.z1
    public u1 getImageInfo() {
        return this.f2472c;
    }

    @Override // androidx.camera.core.z1
    public z1.a[] getPlanes() {
        return this.f2471b;
    }

    @Override // androidx.camera.core.z1
    public int getWidth() {
        return this.f2470a.getWidth();
    }

    @Override // androidx.camera.core.z1
    public void setCropRect(Rect rect) {
        this.f2470a.setCropRect(rect);
    }

    @Override // androidx.camera.core.z1
    public /* bridge */ /* synthetic */ Bitmap toBitmap() {
        return y1.a(this);
    }
}
