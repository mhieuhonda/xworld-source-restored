package k2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.q1;
import androidx.camera.core.z1;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k1 f29937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f29938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f29941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z0 f29942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f29943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f29944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ListenableFuture f29945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29946k = -1;

    public u0(androidx.camera.core.impl.f1 f1Var, k1 k1Var, z0 z0Var, ListenableFuture listenableFuture, int i10) {
        this.f29936a = i10;
        this.f29937b = k1Var;
        k1Var.getOutputFileOptions();
        k1Var.getSecondaryOutputFileOptions();
        this.f29940e = k1Var.getJpegQuality();
        this.f29939d = k1Var.getRotationDegrees();
        this.f29938c = k1Var.getCropRect();
        this.f29941f = k1Var.i();
        this.f29942g = z0Var;
        this.f29943h = String.valueOf(f1Var.hashCode());
        this.f29944i = new ArrayList();
        List<androidx.camera.core.impl.h1> captureStages = f1Var.getCaptureStages();
        Objects.requireNonNull(captureStages);
        Iterator<androidx.camera.core.impl.h1> it = captureStages.iterator();
        while (it.hasNext()) {
            this.f29944i.add(Integer.valueOf(it.next().getId()));
        }
        this.f29945j = listenableFuture;
    }

    public ListenableFuture a() {
        return this.f29945j;
    }

    public Rect b() {
        return this.f29938c;
    }

    public int c() {
        return this.f29940e;
    }

    public q1.g d() {
        return null;
    }

    public int e() {
        return this.f29939d;
    }

    public q1.g f() {
        return null;
    }

    public Matrix g() {
        return this.f29941f;
    }

    public int getRequestId() {
        return this.f29936a;
    }

    public List h() {
        return this.f29944i;
    }

    public String i() {
        return this.f29943h;
    }

    public k1 j() {
        return this.f29937b;
    }

    public boolean k() {
        return this.f29942g.isAborted();
    }

    public boolean l() {
        d();
        f();
        return true;
    }

    public void m(ImageCaptureException imageCaptureException) {
        this.f29942g.onCaptureFailure(imageCaptureException);
    }

    public void n(int i10) {
        if (this.f29946k != i10) {
            this.f29946k = i10;
            this.f29942g.onCaptureProcessProgressed(i10);
        }
    }

    public void o() {
        this.f29942g.onCaptureStarted();
    }

    public void p(q1.h hVar) {
        this.f29942g.onFinalResult(hVar);
    }

    public void q(z1 z1Var) {
        this.f29942g.onFinalResult(z1Var);
    }

    public void r() {
        if (this.f29946k != -1) {
            n(100);
        }
        this.f29942g.onImageCaptured();
    }

    public void s(Bitmap bitmap) {
        this.f29942g.onPostviewBitmapAvailable(bitmap);
    }

    public void t(ImageCaptureException imageCaptureException) {
        this.f29942g.onProcessFailure(imageCaptureException);
    }
}
