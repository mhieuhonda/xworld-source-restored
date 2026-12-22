package e8;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends Animation {
    public static final boolean NEEDS_PROXY;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final WeakHashMap f24380q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f24381a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24383c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f24385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f24386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f24387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f24388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f24389i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f24392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f24393m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Camera f24382b = new Camera();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f24384d = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f24390j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f24391k = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f24394n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final RectF f24395o = new RectF();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Matrix f24396p = new Matrix();

    static {
        NEEDS_PROXY = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f24380q = new WeakHashMap();
    }

    public a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f24381a = new WeakReference(view);
    }

    public static a wrap(View view) {
        WeakHashMap weakHashMap = f24380q;
        a aVar = (a) weakHashMap.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        a aVar2 = new a(view);
        weakHashMap.put(view, aVar2);
        return aVar2;
    }

    public final void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f24396p;
        matrix.reset();
        d(matrix, view);
        this.f24396p.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f10 = rectF.right;
        float f11 = rectF.left;
        if (f10 < f11) {
            rectF.right = f11;
            rectF.left = f10;
        }
        float f12 = rectF.bottom;
        float f13 = rectF.top;
        if (f12 < f13) {
            rectF.top = f12;
            rectF.bottom = f13;
        }
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f10, Transformation transformation) {
        View view = (View) this.f24381a.get();
        if (view != null) {
            transformation.setAlpha(this.f24384d);
            d(transformation.getMatrix(), view);
        }
    }

    public final void b() {
        View view = (View) this.f24381a.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.f24395o;
        a(rectF, view);
        rectF.union(this.f24394n);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void c() {
        View view = (View) this.f24381a.get();
        if (view != null) {
            a(this.f24394n, view);
        }
    }

    public final void d(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z10 = this.f24383c;
        float f10 = z10 ? this.f24385e : width / 2.0f;
        float f11 = z10 ? this.f24386f : height / 2.0f;
        float f12 = this.f24387g;
        float f13 = this.f24388h;
        float f14 = this.f24389i;
        if (f12 != 0.0f || f13 != 0.0f || f14 != 0.0f) {
            Camera camera = this.f24382b;
            camera.save();
            camera.rotateX(f12);
            camera.rotateY(f13);
            camera.rotateZ(-f14);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f10, -f11);
            matrix.postTranslate(f10, f11);
        }
        float f15 = this.f24390j;
        float f16 = this.f24391k;
        if (f15 != 1.0f || f16 != 1.0f) {
            matrix.postScale(f15, f16);
            matrix.postTranslate((-(f10 / width)) * ((f15 * width) - width), (-(f11 / height)) * ((f16 * height) - height));
        }
        matrix.postTranslate(this.f24392l, this.f24393m);
    }

    public float getAlpha() {
        return this.f24384d;
    }

    public float getPivotX() {
        return this.f24385e;
    }

    public float getPivotY() {
        return this.f24386f;
    }

    public float getRotation() {
        return this.f24389i;
    }

    public float getRotationX() {
        return this.f24387g;
    }

    public float getRotationY() {
        return this.f24388h;
    }

    public float getScaleX() {
        return this.f24390j;
    }

    public float getScaleY() {
        return this.f24391k;
    }

    public int getScrollX() {
        View view = (View) this.f24381a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    public int getScrollY() {
        View view = (View) this.f24381a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    public float getTranslationX() {
        return this.f24392l;
    }

    public float getTranslationY() {
        return this.f24393m;
    }

    public float getX() {
        if (((View) this.f24381a.get()) == null) {
            return 0.0f;
        }
        return r0.getLeft() + this.f24392l;
    }

    public float getY() {
        if (((View) this.f24381a.get()) == null) {
            return 0.0f;
        }
        return r0.getTop() + this.f24393m;
    }

    public void setAlpha(float f10) {
        if (this.f24384d != f10) {
            this.f24384d = f10;
            View view = (View) this.f24381a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void setPivotX(float f10) {
        if (this.f24383c && this.f24385e == f10) {
            return;
        }
        c();
        this.f24383c = true;
        this.f24385e = f10;
        b();
    }

    public void setPivotY(float f10) {
        if (this.f24383c && this.f24386f == f10) {
            return;
        }
        c();
        this.f24383c = true;
        this.f24386f = f10;
        b();
    }

    public void setRotation(float f10) {
        if (this.f24389i != f10) {
            c();
            this.f24389i = f10;
            b();
        }
    }

    public void setRotationX(float f10) {
        if (this.f24387g != f10) {
            c();
            this.f24387g = f10;
            b();
        }
    }

    public void setRotationY(float f10) {
        if (this.f24388h != f10) {
            c();
            this.f24388h = f10;
            b();
        }
    }

    public void setScaleX(float f10) {
        if (this.f24390j != f10) {
            c();
            this.f24390j = f10;
            b();
        }
    }

    public void setScaleY(float f10) {
        if (this.f24391k != f10) {
            c();
            this.f24391k = f10;
            b();
        }
    }

    public void setScrollX(int i10) {
        View view = (View) this.f24381a.get();
        if (view != null) {
            view.scrollTo(i10, view.getScrollY());
        }
    }

    public void setScrollY(int i10) {
        View view = (View) this.f24381a.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i10);
        }
    }

    public void setTranslationX(float f10) {
        if (this.f24392l != f10) {
            c();
            this.f24392l = f10;
            b();
        }
    }

    public void setTranslationY(float f10) {
        if (this.f24393m != f10) {
            c();
            this.f24393m = f10;
            b();
        }
    }

    public void setX(float f10) {
        if (((View) this.f24381a.get()) != null) {
            setTranslationX(f10 - r0.getLeft());
        }
    }

    public void setY(float f10) {
        if (((View) this.f24381a.get()) != null) {
            setTranslationY(f10 - r0.getTop());
        }
    }
}
