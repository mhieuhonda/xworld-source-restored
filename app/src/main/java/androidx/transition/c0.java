package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f15272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Property f15273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Property f15274c;

    public class a extends Property {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(c0.c(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f10) {
            c0.g(view, f10.floatValue());
        }
    }

    public class b extends Property {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            return q1.getClipBounds(view);
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            q1.setClipBounds(view, rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f15272a = new n0();
        } else {
            f15272a = new m0();
        }
        f15273b = new a(Float.class, "translationAlpha");
        f15274c = new b(Rect.class, "clipBounds");
    }

    public static void a(View view) {
        f15272a.clearNonTransitionAlpha(view);
    }

    public static b0 b(View view) {
        return new a0(view);
    }

    public static float c(View view) {
        return f15272a.getTransitionAlpha(view);
    }

    public static r0 d(View view) {
        return new q0(view);
    }

    public static void e(View view) {
        f15272a.saveNonTransitionAlpha(view);
    }

    public static void f(View view, int i10, int i11, int i12, int i13) {
        f15272a.setLeftTopRightBottom(view, i10, i11, i12, i13);
    }

    public static void g(View view, float f10) {
        f15272a.setTransitionAlpha(view, f10);
    }

    public static void h(View view, int i10) {
        f15272a.setTransitionVisibility(view, i10);
    }

    public static void i(View view, Matrix matrix) {
        f15272a.transformMatrixToGlobal(view, matrix);
    }

    public static void j(View view, Matrix matrix) {
        f15272a.transformMatrixToLocal(view, matrix);
    }
}
