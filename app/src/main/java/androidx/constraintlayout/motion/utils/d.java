package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.google.common.base.Ascii;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends p {

    public static class a extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setAlpha(get(f10));
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f11481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SparseArray f11482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f11483e;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f11481c = str.split(",")[1];
            this.f11482d = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setPoint(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            this.mCurveFit.getPos(f10, this.f11483e);
            androidx.constraintlayout.motion.utils.a.setInterpolatedValue((ConstraintAttribute) this.f11482d.valueAt(0), view, this.f11483e);
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setup(int i10) {
            int size = this.f11482d.size();
            int iNumberOfInterpolatedValues = ((ConstraintAttribute) this.f11482d.valueAt(0)).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.f11483e = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.f11482d.keyAt(i11);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11482d.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.getValuesToInterpolate(this.f11483e);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f11483e.length) {
                        dArr2[i11][i12] = r6[i12];
                        i12++;
                    }
                }
            }
            this.mCurveFit = androidx.constraintlayout.core.motion.utils.b.get(i10, dArr, dArr2);
        }

        public void setPoint(int i10, ConstraintAttribute constraintAttribute) {
            this.f11482d.append(i10, constraintAttribute);
        }
    }

    public static class c extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setElevation(get(f10));
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.d$d, reason: collision with other inner class name */
    public static class C0165d extends d {
        public void setPathRotate(View view, float f10, double d10, double d11) {
            view.setRotation(get(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
        }
    }

    public static class e extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setPivotX(get(f10));
        }
    }

    public static class f extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setPivotY(get(f10));
        }
    }

    public static class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11484c = false;

        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(f10));
                return;
            }
            if (this.f11484c) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f11484c = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(f10)));
                } catch (IllegalAccessException e10) {
                    Log.e("ViewSpline", "unable to setProgress", e10);
                } catch (InvocationTargetException e11) {
                    Log.e("ViewSpline", "unable to setProgress", e11);
                }
            }
        }
    }

    public static class h extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setRotation(get(f10));
        }
    }

    public static class i extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setRotationX(get(f10));
        }
    }

    public static class j extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setRotationY(get(f10));
        }
    }

    public static class k extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setScaleX(get(f10));
        }
    }

    public static class l extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setScaleY(get(f10));
        }
    }

    public static class m extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setTranslationX(get(f10));
        }
    }

    public static class n extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setTranslationY(get(f10));
        }
    }

    public static class o extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void setProperty(View view, float f10) {
            view.setTranslationZ(get(f10));
        }
    }

    public static d makeCustomSpline(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static d makeSpline(String str) {
        str.getClass();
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
            case -760884510:
                if (str.equals(androidx.constraintlayout.motion.widget.e.PIVOT_X)) {
                    b10 = 9;
                }
                break;
            case -760884509:
                if (str.equals(androidx.constraintlayout.motion.widget.e.PIVOT_Y)) {
                    b10 = 10;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = Ascii.VT;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = Ascii.FF;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = Ascii.CR;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = Ascii.SO;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b10 = Ascii.SI;
                }
                break;
        }
        switch (b10) {
        }
        return new a();
    }

    public abstract void setProperty(View view, float f10);
}
