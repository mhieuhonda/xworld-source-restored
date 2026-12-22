package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.impl.h2;
import androidx.camera.core.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class h2 implements androidx.camera.core.impl.h2, u0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.camera.core.impl.r f2578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h2.a f2580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.camera.core.impl.h2 f2582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h2.a f2583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Executor f2584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LongSparseArray f2585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LongSparseArray f2586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f2588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f2589m;

    public class a extends androidx.camera.core.impl.r {
        public a() {
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureCompleted(int i10, androidx.camera.core.impl.u uVar) {
            super.onCaptureCompleted(i10, uVar);
            h2.this.i(uVar);
        }
    }

    public h2(int i10, int i11, int i12, int i13) {
        this(c(i10, i11, i12, i13));
    }

    public static /* synthetic */ void a(h2 h2Var, h2.a aVar) {
        h2Var.getClass();
        aVar.onImageAvailable(h2Var);
    }

    public static /* synthetic */ void b(h2 h2Var, androidx.camera.core.impl.h2 h2Var2) {
        synchronized (h2Var.f2577a) {
            h2Var.f2579c++;
        }
        h2Var.f(h2Var2);
    }

    public static androidx.camera.core.impl.h2 c(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireLatestImage() {
        synchronized (this.f2577a) {
            try {
                if (this.f2588l.isEmpty()) {
                    return null;
                }
                if (this.f2587k >= this.f2588l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f2588l.size() - 1; i10++) {
                    if (!this.f2589m.contains(this.f2588l.get(i10))) {
                        arrayList.add((z1) this.f2588l.get(i10));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((z1) it.next()).close();
                }
                int size = this.f2588l.size();
                List list = this.f2588l;
                this.f2587k = size;
                z1 z1Var = (z1) list.get(size - 1);
                this.f2589m.add(z1Var);
                return z1Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireNextImage() {
        synchronized (this.f2577a) {
            try {
                if (this.f2588l.isEmpty()) {
                    return null;
                }
                if (this.f2587k >= this.f2588l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List list = this.f2588l;
                int i10 = this.f2587k;
                this.f2587k = i10 + 1;
                z1 z1Var = (z1) list.get(i10);
                this.f2589m.add(z1Var);
                return z1Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.h2
    public void clearOnImageAvailableListener() {
        synchronized (this.f2577a) {
            this.f2582f.clearOnImageAvailableListener();
            this.f2583g = null;
            this.f2584h = null;
            this.f2579c = 0;
        }
    }

    @Override // androidx.camera.core.impl.h2
    public void close() {
        synchronized (this.f2577a) {
            try {
                if (this.f2581e) {
                    return;
                }
                Iterator it = new ArrayList(this.f2588l).iterator();
                while (it.hasNext()) {
                    ((z1) it.next()).close();
                }
                this.f2588l.clear();
                this.f2582f.close();
                this.f2581e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(z1 z1Var) {
        synchronized (this.f2577a) {
            try {
                int iIndexOf = this.f2588l.indexOf(z1Var);
                if (iIndexOf >= 0) {
                    this.f2588l.remove(iIndexOf);
                    int i10 = this.f2587k;
                    if (iIndexOf <= i10) {
                        this.f2587k = i10 - 1;
                    }
                }
                this.f2589m.remove(z1Var);
                if (this.f2579c > 0) {
                    f(this.f2582f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(z2 z2Var) {
        final h2.a aVar;
        Executor executor;
        synchronized (this.f2577a) {
            try {
                if (this.f2588l.size() < getMaxImages()) {
                    z2Var.addOnImageCloseListener(this);
                    this.f2588l.add(z2Var);
                    aVar = this.f2583g;
                    executor = this.f2584h;
                } else {
                    e2.d("TAG", "Maximum image number reached.");
                    z2Var.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.g2
                    @Override // java.lang.Runnable
                    public final void run() {
                        h2.a(this.f2560a, aVar);
                    }
                });
            } else {
                aVar.onImageAvailable(this);
            }
        }
    }

    public void f(androidx.camera.core.impl.h2 h2Var) {
        z1 z1VarAcquireNextImage;
        synchronized (this.f2577a) {
            try {
                if (this.f2581e) {
                    return;
                }
                int size = this.f2586j.size() + this.f2588l.size();
                if (size >= h2Var.getMaxImages()) {
                    e2.d("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        z1VarAcquireNextImage = h2Var.acquireNextImage();
                        if (z1VarAcquireNextImage != null) {
                            this.f2579c--;
                            size++;
                            this.f2586j.put(z1VarAcquireNextImage.getImageInfo().getTimestamp(), z1VarAcquireNextImage);
                            g();
                        }
                    } catch (IllegalStateException e10) {
                        e2.d("MetadataImageReader", "Failed to acquire next image.", e10);
                        z1VarAcquireNextImage = null;
                    }
                    if (z1VarAcquireNextImage == null || this.f2579c <= 0) {
                        break;
                    }
                } while (size < h2Var.getMaxImages());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        synchronized (this.f2577a) {
            try {
                for (int size = this.f2585i.size() - 1; size >= 0; size--) {
                    u1 u1Var = (u1) this.f2585i.valueAt(size);
                    long timestamp = u1Var.getTimestamp();
                    z1 z1Var = (z1) this.f2586j.get(timestamp);
                    if (z1Var != null) {
                        this.f2586j.remove(timestamp);
                        this.f2585i.removeAt(size);
                        e(new z2(z1Var, u1Var));
                    }
                }
                h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public androidx.camera.core.impl.r getCameraCaptureCallback() {
        return this.f2578b;
    }

    @Override // androidx.camera.core.impl.h2
    public int getHeight() {
        int height;
        synchronized (this.f2577a) {
            height = this.f2582f.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.h2
    public int getImageFormat() {
        int imageFormat;
        synchronized (this.f2577a) {
            imageFormat = this.f2582f.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.h2
    public int getMaxImages() {
        int maxImages;
        synchronized (this.f2577a) {
            maxImages = this.f2582f.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.h2
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2577a) {
            surface = this.f2582f.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.h2
    public int getWidth() {
        int width;
        synchronized (this.f2577a) {
            width = this.f2582f.getWidth();
        }
        return width;
    }

    public final void h() {
        synchronized (this.f2577a) {
            try {
                if (this.f2586j.size() != 0 && this.f2585i.size() != 0) {
                    long jKeyAt = this.f2586j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f2585i.keyAt(0);
                    androidx.core.util.i.checkArgument(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f2586j.size() - 1; size >= 0; size--) {
                            if (this.f2586j.keyAt(size) < jKeyAt2) {
                                ((z1) this.f2586j.valueAt(size)).close();
                                this.f2586j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f2585i.size() - 1; size2 >= 0; size2--) {
                            if (this.f2585i.keyAt(size2) < jKeyAt) {
                                this.f2585i.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void i(androidx.camera.core.impl.u uVar) {
        synchronized (this.f2577a) {
            try {
                if (this.f2581e) {
                    return;
                }
                this.f2585i.put(uVar.getTimestamp(), new o2.b(uVar));
                g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.u0.a
    public void onImageClose(z1 z1Var) {
        synchronized (this.f2577a) {
            d(z1Var);
        }
    }

    @Override // androidx.camera.core.impl.h2
    public void setOnImageAvailableListener(h2.a aVar, Executor executor) {
        synchronized (this.f2577a) {
            this.f2583g = (h2.a) androidx.core.util.i.checkNotNull(aVar);
            this.f2584h = (Executor) androidx.core.util.i.checkNotNull(executor);
            this.f2582f.setOnImageAvailableListener(this.f2580d, executor);
        }
    }

    public h2(androidx.camera.core.impl.h2 h2Var) {
        this.f2577a = new Object();
        this.f2578b = new a();
        this.f2579c = 0;
        this.f2580d = new h2.a() { // from class: androidx.camera.core.f2
            @Override // androidx.camera.core.impl.h2.a
            public final void onImageAvailable(androidx.camera.core.impl.h2 h2Var2) {
                h2.b(this.f2548a, h2Var2);
            }
        };
        this.f2581e = false;
        this.f2585i = new LongSparseArray();
        this.f2586j = new LongSparseArray();
        this.f2589m = new ArrayList();
        this.f2582f = h2Var;
        this.f2587k = 0;
        this.f2588l = new ArrayList(getMaxImages());
    }
}
