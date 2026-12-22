package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.google.common.base.Ascii;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends u {

    public static class a extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setAlpha(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray f11486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SparseArray f11487c = new SparseArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f11488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f11489e;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f11485a = str.split(",")[1];
            this.f11486b = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.u
        public void setPoint(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            this.mCurveFit.getPos(f10, this.f11488d);
            float[] fArr = this.f11488d;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                float floatValue = fVar.getFloatValue(view, this.f11485a, 0);
                this.last_cycle = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.last_cycle = 0.0f;
                }
            }
            float f13 = (float) ((((double) this.last_cycle) + ((j11 * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.last_cycle = f13;
            this.last_time = j10;
            float fCalcWave = calcWave(f13);
            this.mContinue = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f11489e;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.mContinue;
                float f14 = this.f11488d[i10];
                this.mContinue = z10 | (((double) f14) != androidx.camera.video.b.AUDIO_AMPLITUDE_NONE);
                fArr2[i10] = (f14 * fCalcWave) + f12;
                i10++;
            }
            androidx.constraintlayout.motion.utils.a.setInterpolatedValue((ConstraintAttribute) this.f11486b.valueAt(0), view, this.f11489e);
            if (f11 != 0.0f) {
                this.mContinue = true;
            }
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.u
        public void setup(int i10) {
            int size = this.f11486b.size();
            int iNumberOfInterpolatedValues = ((ConstraintAttribute) this.f11486b.valueAt(0)).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i11 = iNumberOfInterpolatedValues + 2;
            this.f11488d = new float[i11];
            this.f11489e = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f11486b.keyAt(i12);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11486b.valueAt(i12);
                float[] fArr = (float[]) this.f11487c.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.getValuesToInterpolate(this.f11488d);
                int i13 = 0;
                while (true) {
                    if (i13 < this.f11488d.length) {
                        dArr2[i12][i13] = r8[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iNumberOfInterpolatedValues] = fArr[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArr[1];
            }
            this.mCurveFit = androidx.constraintlayout.core.motion.utils.b.get(i10, dArr, dArr2);
        }

        public void setPoint(int i10, ConstraintAttribute constraintAttribute, float f10, int i11, float f11) {
            this.f11486b.append(i10, constraintAttribute);
            this.f11487c.append(i10, new float[]{f10, f11});
            this.mWaveShape = Math.max(this.mWaveShape, i11);
        }
    }

    public static class c extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setElevation(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class d extends f {
        public boolean setPathRotate(View view, androidx.constraintlayout.core.motion.utils.f fVar, float f10, long j10, double d10, double d11) {
            view.setRotation(get(f10, j10, view, fVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            return this.mContinue;
        }
    }

    public static class e extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11490a = false;

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).setProgress(get(f10, j10, view, fVar));
            } else {
                eVar = this;
                if (eVar.f11490a) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.f11490a = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.get(f10, j10, view, fVar)));
                    } catch (IllegalAccessException e10) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e10);
                    } catch (InvocationTargetException e11) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e11);
                    }
                }
            }
            return eVar.mContinue;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.f$f, reason: collision with other inner class name */
    public static class C0166f extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setRotation(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class g extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setRotationX(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class h extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setRotationY(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class i extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setScaleX(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class j extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setScaleY(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class k extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setTranslationX(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class l extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setTranslationY(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static class m extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
            view.setTranslationZ(get(f10, j10, view, fVar));
            return this.mContinue;
        }
    }

    public static f makeCustomSpline(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static f makeSpline(String str, long j10) {
        f gVar;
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
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = 8;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = 9;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = Ascii.VT;
                }
                break;
        }
        switch (b10) {
            case 0:
                gVar = new g();
                break;
            case 1:
                gVar = new h();
                break;
            case 2:
                gVar = new k();
                break;
            case 3:
                gVar = new l();
                break;
            case 4:
                gVar = new m();
                break;
            case 5:
                gVar = new e();
                break;
            case 6:
                gVar = new i();
                break;
            case 7:
                gVar = new j();
                break;
            case 8:
                gVar = new C0166f();
                break;
            case 9:
                gVar = new c();
                break;
            case 10:
                gVar = new d();
                break;
            case 11:
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.setStartTime(j10);
        return gVar;
    }

    public float get(float f10, long j10, View view, androidx.constraintlayout.core.motion.utils.f fVar) {
        this.mCurveFit.getPos(f10, this.mCache);
        float[] fArr = this.mCache;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.mContinue = false;
            return fArr[2];
        }
        if (Float.isNaN(this.last_cycle)) {
            float floatValue = fVar.getFloatValue(view, this.mType, 0);
            this.last_cycle = floatValue;
            if (Float.isNaN(floatValue)) {
                this.last_cycle = 0.0f;
            }
        }
        float f12 = (float) ((((double) this.last_cycle) + (((j10 - this.last_time) * 1.0E-9d) * ((double) f11))) % 1.0d);
        this.last_cycle = f12;
        fVar.setFloatValue(view, this.mType, 0, f12);
        this.last_time = j10;
        float f13 = this.mCache[0];
        float fCalcWave = (calcWave(this.last_cycle) * f13) + this.mCache[2];
        this.mContinue = (f13 == 0.0f && f11 == 0.0f) ? false : true;
        return fCalcWave;
    }

    public abstract boolean setProperty(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar);
}
