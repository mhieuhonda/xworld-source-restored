package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.appcompat.app.d0;
import androidx.core.view.q1;
import androidx.dynamicanimation.animation.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements a.b {
    public static final float MIN_VISIBLE_CHANGE_ALPHA = 0.00390625f;
    public static final float MIN_VISIBLE_CHANGE_PIXELS = 1.0f;
    public static final float MIN_VISIBLE_CHANGE_ROTATION_DEGREES = 0.1f;
    public static final float MIN_VISIBLE_CHANGE_SCALE = 0.002f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f13650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f13651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.f f13654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f13659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f13660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f13661l;
    public static final s TRANSLATION_X = new g("translationX");
    public static final s TRANSLATION_Y = new h("translationY");
    public static final s TRANSLATION_Z = new i("translationZ");
    public static final s SCALE_X = new j("scaleX");
    public static final s SCALE_Y = new k("scaleY");
    public static final s ROTATION = new l("rotation");
    public static final s ROTATION_X = new m("rotationX");
    public static final s ROTATION_Y = new n("rotationY");
    public static final s X = new o("x");
    public static final s Y = new a("y");
    public static final s Z = new C0200b("z");
    public static final s ALPHA = new c("alpha");
    public static final s SCROLL_X = new d("scrollX");
    public static final s SCROLL_Y = new e("scrollY");

    public static class a extends s {
        public a(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getY();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.b$b, reason: collision with other inner class name */
    public static class C0200b extends s {
        public C0200b(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return q1.getZ(view);
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            q1.setZ(view, f10);
        }
    }

    public static class c extends s {
        public c(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getAlpha();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    public static class d extends s {
        public d(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getScrollX();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    public static class e extends s {
        public e(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getScrollY();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    public class f extends androidx.dynamicanimation.animation.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.dynamicanimation.animation.g f13662a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, androidx.dynamicanimation.animation.g gVar) {
            super(str);
            this.f13662a = gVar;
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(Object obj) {
            return this.f13662a.getValue();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(Object obj, float f10) {
            this.f13662a.setValue(f10);
        }
    }

    public static class g extends s {
        public g(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    public static class h extends s {
        public h(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    public static class i extends s {
        public i(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return q1.getTranslationZ(view);
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            q1.setTranslationZ(view, f10);
        }
    }

    public static class j extends s {
        public j(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    public static class k extends s {
        public k(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getScaleY();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    public static class l extends s {
        public l(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getRotation();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setRotation(f10);
        }
    }

    public static class m extends s {
        public m(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getRotationX();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    public static class n extends s {
        public n(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getRotationY();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    public static class o extends s {
        public o(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(View view) {
            return view.getX();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(View view, float f10) {
            view.setX(f10);
        }
    }

    public static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f13664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f13665b;
    }

    public interface q {
    }

    public interface r {
    }

    public static abstract class s extends androidx.dynamicanimation.animation.f {
        public /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        public s(String str) {
            super(str);
        }
    }

    public b(androidx.dynamicanimation.animation.g gVar) {
        this.f13650a = 0.0f;
        this.f13651b = Float.MAX_VALUE;
        this.f13652c = false;
        this.f13655f = false;
        this.f13656g = Float.MAX_VALUE;
        this.f13657h = -Float.MAX_VALUE;
        this.f13658i = 0L;
        this.f13660k = new ArrayList();
        this.f13661l = new ArrayList();
        this.f13653d = null;
        this.f13654e = new f("FloatValueHolder", gVar);
        this.f13659j = 1.0f;
    }

    public static void d(ArrayList arrayList, Object obj) {
        int iIndexOf = arrayList.indexOf(obj);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public static void e(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void a(boolean z10) {
        this.f13655f = false;
        androidx.dynamicanimation.animation.a.getInstance().removeCallback(this);
        this.f13658i = 0L;
        this.f13652c = false;
        for (int i10 = 0; i10 < this.f13660k.size(); i10++) {
            if (this.f13660k.get(i10) != null) {
                d0.a(this.f13660k.get(i10));
                throw null;
            }
        }
        e(this.f13660k);
    }

    public b addEndListener(q qVar) {
        if (!this.f13660k.contains(qVar)) {
            this.f13660k.add(qVar);
        }
        return this;
    }

    public b addUpdateListener(r rVar) {
        if (isRunning()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f13661l.contains(rVar)) {
            this.f13661l.add(rVar);
        }
        return this;
    }

    public final float b() {
        return this.f13654e.getValue(this.f13653d);
    }

    public float c() {
        return this.f13659j * 0.75f;
    }

    public void cancel() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f13655f) {
            a(true);
        }
    }

    @Override // androidx.dynamicanimation.animation.a.b
    public boolean doAnimationFrame(long j10) {
        long j11 = this.f13658i;
        if (j11 == 0) {
            this.f13658i = j10;
            f(this.f13651b);
            return false;
        }
        this.f13658i = j10;
        boolean zI = i(j10 - j11);
        float fMin = Math.min(this.f13651b, this.f13656g);
        this.f13651b = fMin;
        float fMax = Math.max(fMin, this.f13657h);
        this.f13651b = fMax;
        f(fMax);
        if (zI) {
            a(false);
        }
        return zI;
    }

    public void f(float f10) {
        this.f13654e.setValue(this.f13653d, f10);
        for (int i10 = 0; i10 < this.f13661l.size(); i10++) {
            if (this.f13661l.get(i10) != null) {
                d0.a(this.f13661l.get(i10));
                throw null;
            }
        }
        e(this.f13661l);
    }

    public abstract void g(float f10);

    public float getMinimumVisibleChange() {
        return this.f13659j;
    }

    public final void h() {
        if (this.f13655f) {
            return;
        }
        this.f13655f = true;
        if (!this.f13652c) {
            this.f13651b = b();
        }
        float f10 = this.f13651b;
        if (f10 > this.f13656g || f10 < this.f13657h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        androidx.dynamicanimation.animation.a.getInstance().addAnimationFrameCallback(this, 0L);
    }

    public abstract boolean i(long j10);

    public boolean isRunning() {
        return this.f13655f;
    }

    public void removeEndListener(q qVar) {
        d(this.f13660k, qVar);
    }

    public void removeUpdateListener(r rVar) {
        d(this.f13661l, rVar);
    }

    public b setMaxValue(float f10) {
        this.f13656g = f10;
        return this;
    }

    public b setMinValue(float f10) {
        this.f13657h = f10;
        return this;
    }

    public b setMinimumVisibleChange(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f13659j = f10;
        g(f10 * 0.75f);
        return this;
    }

    public b setStartValue(float f10) {
        this.f13651b = f10;
        this.f13652c = true;
        return this;
    }

    public b setStartVelocity(float f10) {
        this.f13650a = f10;
        return this;
    }

    public void start() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f13655f) {
            return;
        }
        h();
    }

    public b(Object obj, androidx.dynamicanimation.animation.f fVar) {
        this.f13650a = 0.0f;
        this.f13651b = Float.MAX_VALUE;
        this.f13652c = false;
        this.f13655f = false;
        this.f13656g = Float.MAX_VALUE;
        this.f13657h = -Float.MAX_VALUE;
        this.f13658i = 0L;
        this.f13660k = new ArrayList();
        this.f13661l = new ArrayList();
        this.f13653d = obj;
        this.f13654e = fVar;
        if (fVar != ROTATION && fVar != ROTATION_X && fVar != ROTATION_Y) {
            if (fVar == ALPHA) {
                this.f13659j = 0.00390625f;
                return;
            } else if (fVar != SCALE_X && fVar != SCALE_Y) {
                this.f13659j = 1.0f;
                return;
            } else {
                this.f13659j = 0.00390625f;
                return;
            }
        }
        this.f13659j = 0.1f;
    }
}
