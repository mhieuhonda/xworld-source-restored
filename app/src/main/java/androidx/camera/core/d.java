package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.impl.h2;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.camera.core.impl.h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageReader f2497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2498b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2499c = true;

    public d(ImageReader imageReader) {
        this.f2497a = imageReader;
    }

    public static /* synthetic */ void a(final d dVar, Executor executor, final h2.a aVar, ImageReader imageReader) {
        synchronized (dVar.f2498b) {
            try {
                if (!dVar.f2499c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.b(this.f2480a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void b(d dVar, h2.a aVar) {
        dVar.getClass();
        aVar.onImageAvailable(dVar);
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireLatestImage() {
        Image imageAcquireLatestImage;
        synchronized (this.f2498b) {
            try {
                imageAcquireLatestImage = this.f2497a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!c(e10)) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new a(imageAcquireLatestImage);
        }
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireNextImage() {
        Image imageAcquireNextImage;
        synchronized (this.f2498b) {
            try {
                imageAcquireNextImage = this.f2497a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!c(e10)) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new a(imageAcquireNextImage);
        }
    }

    public final boolean c(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // androidx.camera.core.impl.h2
    public void clearOnImageAvailableListener() {
        synchronized (this.f2498b) {
            this.f2499c = true;
            this.f2497a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // androidx.camera.core.impl.h2
    public void close() {
        synchronized (this.f2498b) {
            this.f2497a.close();
        }
    }

    @Override // androidx.camera.core.impl.h2
    public int getHeight() {
        int height;
        synchronized (this.f2498b) {
            height = this.f2497a.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.h2
    public int getImageFormat() {
        int imageFormat;
        synchronized (this.f2498b) {
            imageFormat = this.f2497a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.h2
    public int getMaxImages() {
        int maxImages;
        synchronized (this.f2498b) {
            maxImages = this.f2497a.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.h2
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2498b) {
            surface = this.f2497a.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.h2
    public int getWidth() {
        int width;
        synchronized (this.f2498b) {
            width = this.f2497a.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.h2
    public void setOnImageAvailableListener(final h2.a aVar, final Executor executor) {
        synchronized (this.f2498b) {
            this.f2499c = false;
            this.f2497a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.a(this.f2477a, executor, aVar, imageReader);
                }
            }, androidx.camera.core.impl.utils.n.getInstance());
        }
    }
}
