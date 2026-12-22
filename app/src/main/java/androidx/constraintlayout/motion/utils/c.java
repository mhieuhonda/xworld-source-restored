package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.google.common.base.Ascii;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends androidx.constraintlayout.core.motion.utils.g {

    public static class a extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setAlpha(get(f10));
        }
    }

    public static class b extends c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float[] f11479g = new float[1];
        protected ConstraintAttribute mCustom;

        @Override // androidx.constraintlayout.core.motion.utils.g
        public void setCustom(Object obj) {
            this.mCustom = (ConstraintAttribute) obj;
        }

        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            this.f11479g[0] = get(f10);
            androidx.constraintlayout.motion.utils.a.setInterpolatedValue(this.mCustom, view, this.f11479g);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.c$c, reason: collision with other inner class name */
    public static class C0164c extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setElevation(get(f10));
        }
    }

    public static class d extends c {
        public void setPathRotate(View view, float f10, double d10, double d11) {
            view.setRotation(get(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
        }
    }

    public static class e extends c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f11480g = false;

        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(f10));
                return;
            }
            if (this.f11480g) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f11480g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(f10)));
                } catch (IllegalAccessException e10) {
                    Log.e("ViewOscillator", "unable to setProgress", e10);
                } catch (InvocationTargetException e11) {
                    Log.e("ViewOscillator", "unable to setProgress", e11);
                }
            }
        }
    }

    public static class f extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setRotation(get(f10));
        }
    }

    public static class g extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setRotationX(get(f10));
        }
    }

    public static class h extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setRotationY(get(f10));
        }
    }

    public static class i extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setScaleX(get(f10));
        }
    }

    public static class j extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setScaleY(get(f10));
        }
    }

    public static class k extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setTranslationX(get(f10));
        }
    }

    public static class l extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setTranslationY(get(f10));
        }
    }

    public static class m extends c {
        @Override // androidx.constraintlayout.motion.utils.c
        public void setProperty(View view, float f10) {
            view.setTranslationZ(get(f10));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static c makeSpline(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 1;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 2;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 3;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 4;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b10 = 5;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = 6;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = 7;
                }
                break;
            case -797520672:
                if (str.equals(androidx.constraintlayout.motion.widget.e.WAVE_VARIES_BY)) {
                    b10 = 8;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = Ascii.VT;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = Ascii.FF;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b10 = Ascii.CR;
                }
                break;
        }
        switch (b10) {
            case 0:
                return new g();
            case 1:
                return new h();
            case 2:
                return new k();
            case 3:
                return new l();
            case 4:
                return new m();
            case 5:
                return new e();
            case 6:
                return new i();
            case 7:
                return new j();
            case 8:
                return new a();
            case 9:
                return new f();
            case 10:
                return new C0164c();
            case 11:
                return new d();
            case 12:
                return new a();
            case 13:
                return new a();
            default:
                return null;
        }
    }

    public abstract void setProperty(View view, float f10);
}
