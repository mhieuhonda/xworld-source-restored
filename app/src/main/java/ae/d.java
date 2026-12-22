package ae;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.d0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public static final String NAME = "ImageZoomer";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView.ScaleType f270b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f273e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f275g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f281m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f282n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ae.b f283o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f271c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f272d = new ae.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f274f = 200;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Interpolator f276h = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f277i = true;

    public interface a {
    }

    public interface b {
    }

    public interface c {
    }

    /* JADX INFO: renamed from: ae.d$d, reason: collision with other inner class name */
    public interface InterfaceC0006d {
    }

    public interface e {
        void onViewLongPress(@NonNull View view, float f10, float f11);
    }

    public interface f {
        void onViewTap(@NonNull View view, float f10, float f11);
    }

    public d(@NonNull ImageView imageView) {
        Context applicationContext = imageView.getContext().getApplicationContext();
        this.f269a = imageView;
        this.f281m = new j(applicationContext, this);
        this.f282n = new g(applicationContext, this);
        this.f283o = new ae.b(applicationContext, this);
    }

    public a a() {
        return null;
    }

    public void addOnMatrixChangeListener(@NonNull b bVar) {
        if (bVar != null) {
            if (this.f280l == null) {
                this.f280l = new ArrayList(1);
            }
            this.f280l.add(bVar);
        }
    }

    public InterfaceC0006d b() {
        return null;
    }

    public e c() {
        return this.f279k;
    }

    public boolean canScrollHorizontally() {
        return this.f282n.a();
    }

    public boolean canScrollVertically() {
        return this.f282n.b();
    }

    public f d() {
        return this.f278j;
    }

    public void e() {
        this.f283o.onMatrixChanged();
        this.f269a.setImageMatrix(this.f282n.g());
        ArrayList arrayList = this.f280l;
        if (arrayList == null || arrayList.isEmpty() || this.f280l.size() <= 0) {
            return;
        }
        d0.a(this.f280l.get(0));
        throw null;
    }

    public float getBaseZoomScale() {
        return this.f282n.f();
    }

    public be.a getBlockByDrawablePoint(int i10, int i11) {
        return this.f283o.getBlockByDrawablePoint(i10, i11);
    }

    public be.a getBlockByImagePoint(int i10, int i11) {
        return this.f283o.getBlockByImagePoint(i10, i11);
    }

    @NonNull
    public ae.b getBlockDisplayer() {
        return this.f283o;
    }

    @NonNull
    public float[] getDoubleClickZoomScales() {
        return this.f272d.getZoomScales();
    }

    public void getDrawMatrix(@NonNull Matrix matrix) {
        matrix.set(this.f282n.g());
    }

    public void getDrawRect(@NonNull RectF rectF) {
        this.f282n.h(rectF);
    }

    @NonNull
    public h getDrawableSize() {
        return this.f271c.drawableSize;
    }

    public float getFillZoomScale() {
        return this.f272d.getFillZoomScale();
    }

    public float getFullZoomScale() {
        return this.f272d.getFullZoomScale();
    }

    public int getHorScrollEdge() {
        return this.f282n.getHorScrollEdge();
    }

    @NonNull
    public h getImageSize() {
        return this.f271c.imageSize;
    }

    @NonNull
    public ImageView getImageView() {
        return this.f269a;
    }

    public float getMaxZoomScale() {
        return this.f272d.getMaxZoomScale();
    }

    public float getMinZoomScale() {
        return this.f272d.getMinZoomScale();
    }

    public float getOriginZoomScale() {
        return this.f272d.getOriginZoomScale();
    }

    public int getRotateDegrees() {
        return this.f273e;
    }

    public ImageView.ScaleType getScaleType() {
        return this.f270b;
    }

    public float getSupportZoomScale() {
        return this.f282n.j();
    }

    public int getVerScrollEdge() {
        return this.f282n.getVerScrollEdge();
    }

    @NonNull
    public h getViewSize() {
        return this.f271c.viewSize;
    }

    public void getVisibleRect(@NonNull Rect rect) {
        this.f282n.k(rect);
    }

    public int getZoomDuration() {
        return this.f274f;
    }

    @NonNull
    public Interpolator getZoomInterpolator() {
        return this.f276h;
    }

    public float getZoomScale() {
        return this.f282n.l();
    }

    @NonNull
    public l getZoomScales() {
        return this.f272d;
    }

    public boolean isAllowParentInterceptOnEdge() {
        return this.f277i;
    }

    public boolean isReadMode() {
        return this.f275g;
    }

    public boolean isWorking() {
        return !this.f271c.b();
    }

    public boolean isZooming() {
        return this.f282n.m();
    }

    public boolean location(float f10, float f11, boolean z10) {
        if (isWorking()) {
            this.f282n.n(f10, f11, z10);
            return true;
        }
        nd.e.w(NAME, "not working. location");
        return false;
    }

    public void onDraw(@NonNull Canvas canvas) {
        if (isWorking()) {
            this.f283o.onDraw(canvas);
        }
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (isWorking()) {
            return this.f282n.o(motionEvent) || this.f281m.a(motionEvent);
        }
        return false;
    }

    public void recycle(@NonNull String str) {
        if (isWorking()) {
            this.f271c.a();
            this.f272d.clean();
            this.f282n.p();
            this.f283o.recycle(str);
            this.f269a.setImageMatrix(null);
            this.f269a.setScaleType(this.f270b);
            this.f270b = null;
        }
    }

    public boolean removeOnMatrixChangeListener(@NonNull b bVar) {
        ArrayList arrayList;
        return bVar != null && (arrayList = this.f280l) != null && arrayList.size() > 0 && this.f280l.remove(bVar);
    }

    public boolean reset(@NonNull String str) {
        recycle(str);
        this.f271c.c(this.f269a);
        if (!isWorking()) {
            return false;
        }
        this.f270b = this.f269a.getScaleType();
        this.f269a.setScaleType(ImageView.ScaleType.MATRIX);
        this.f272d.reset(this.f269a.getContext(), this.f271c, this.f270b, this.f273e, this.f275g);
        this.f282n.r();
        this.f283o.reset();
        return true;
    }

    public boolean rotateBy(int i10) {
        return rotateTo(i10 + getRotateDegrees());
    }

    public boolean rotateTo(int i10) {
        if (!isWorking()) {
            nd.e.w(NAME, "not working. rotateTo");
            return false;
        }
        if (this.f273e == i10) {
            return false;
        }
        if (i10 % 90 != 0) {
            nd.e.w(NAME, "rotate degrees must be in multiples of 90");
            return false;
        }
        int i11 = i10 % 360;
        if (i11 <= 0) {
            i11 = 360 - i11;
        }
        this.f273e = i11;
        reset("rotateTo");
        return true;
    }

    public void setAllowParentInterceptOnEdge(boolean z10) {
        this.f277i = z10;
    }

    public void setOnViewLongPressListener(e eVar) {
        this.f279k = eVar;
    }

    public void setOnViewTapListener(f fVar) {
        this.f278j = fVar;
    }

    public void setReadMode(boolean z10) {
        if (this.f275g == z10) {
            return;
        }
        this.f275g = z10;
        reset("setReadMode");
    }

    public void setScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (scaleType == null || this.f270b == scaleType) {
            return;
        }
        this.f270b = scaleType;
        reset("setScaleType");
    }

    public void setZoomDuration(int i10) {
        if (i10 > 0) {
            this.f274f = i10;
        }
    }

    public void setZoomInterpolator(@NonNull Interpolator interpolator) {
        this.f276h = interpolator;
    }

    public void setZoomScales(l lVar) {
        if (lVar != null) {
            this.f272d = lVar;
        } else {
            this.f272d = new ae.a();
        }
        reset("setZoomScales");
    }

    public Point touchPointToDrawablePoint(int i10, int i11) {
        RectF rectF = new RectF();
        getDrawRect(rectF);
        float f10 = i10;
        float f11 = i11;
        if (!rectF.contains(f10, f11)) {
            return null;
        }
        float zoomScale = getZoomScale();
        return new Point((int) ((Math.abs(rectF.left) + f10) / zoomScale), (int) ((Math.abs(rectF.top) + f11) / zoomScale));
    }

    public boolean zoom(float f10, float f11, float f12, boolean z10) {
        if (!isWorking()) {
            nd.e.w(NAME, "not working. zoom(float, float, float, boolean)");
            return false;
        }
        if (f10 < this.f272d.getMinZoomScale() || f10 > this.f272d.getMaxZoomScale()) {
            nd.e.w(NAME, "Scale must be within the range of %s(minScale) and %s(maxScale). %s", Float.valueOf(this.f272d.getMinZoomScale()), Float.valueOf(this.f272d.getMaxZoomScale()), Float.valueOf(f10));
            return false;
        }
        this.f282n.x(f10, f11, f12, z10);
        return true;
    }

    public boolean location(float f10, float f11) {
        return location(f10, f11, false);
    }

    public boolean zoom(float f10, boolean z10) {
        if (!isWorking()) {
            nd.e.w(NAME, "not working. zoom(float, boolean)");
            return false;
        }
        ImageView imageView = getImageView();
        return zoom(f10, imageView.getRight() / 2, imageView.getBottom() / 2, z10);
    }

    public boolean zoom(float f10) {
        return zoom(f10, false);
    }

    public void setOnDragFlingListener(a aVar) {
    }

    public void setOnRotateChangeListener(c cVar) {
    }

    public void setOnScaleChangeListener(InterfaceC0006d interfaceC0006d) {
    }
}
