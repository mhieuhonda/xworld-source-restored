package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.a0;
import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.x;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class d extends a {
    protected static final float SELECTION_SLOPE = 20.0f;
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11015d;
    public float mAltPercentX;
    public float mAltPercentY;
    public int mCurveFit;
    public int mDrawPath;
    public int mPathMotionArc;
    public float mPercentHeight;
    public float mPercentWidth;
    public float mPercentX;
    public float mPercentY;
    public int mPositionType;
    public String mTransitionEasing;

    public d() {
        int i10 = a.UNSET;
        this.mCurveFit = i10;
        this.mTransitionEasing = null;
        this.mPathMotionArc = i10;
        this.mDrawPath = 0;
        this.mPercentWidth = Float.NaN;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = Float.NaN;
        this.mPercentY = Float.NaN;
        this.mAltPercentX = Float.NaN;
        this.mAltPercentY = Float.NaN;
        this.mPositionType = 0;
        this.f11014c = Float.NaN;
        this.f11015d = Float.NaN;
        this.mType = 2;
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void addValues(HashMap<String, p> map) {
    }

    public final void c(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = Float.isNaN(this.mPercentX) ? 0.0f : this.mPercentX;
        float f17 = Float.isNaN(this.mAltPercentY) ? 0.0f : this.mAltPercentY;
        float f18 = Float.isNaN(this.mPercentY) ? 0.0f : this.mPercentY;
        this.f11014c = (int) (f10 + (f16 * f14) + ((Float.isNaN(this.mAltPercentX) ? 0.0f : this.mAltPercentX) * f15));
        this.f11015d = (int) (f11 + (f14 * f17) + (f15 * f18));
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public a copy(a aVar) {
        super.copy(aVar);
        d dVar = (d) aVar;
        this.mTransitionEasing = dVar.mTransitionEasing;
        this.mPathMotionArc = dVar.mPathMotionArc;
        this.mDrawPath = dVar.mDrawPath;
        this.mPercentWidth = dVar.mPercentWidth;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = dVar.mPercentX;
        this.mPercentY = dVar.mPercentY;
        this.mAltPercentX = dVar.mAltPercentX;
        this.mAltPercentY = dVar.mAltPercentY;
        this.f11014c = dVar.f11014c;
        this.f11015d = dVar.f11015d;
        return this;
    }

    public final void d(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = this.mPercentX;
        float f17 = this.mPercentY;
        this.f11014c = f10 + (f14 * f16) + ((-f15) * f17);
        this.f11015d = f11 + (f15 * f16) + (f14 * f17);
    }

    public void e(int i10, int i11, float f10, float f11, float f12, float f13) {
        int i12 = this.mPositionType;
        if (i12 == 1) {
            d(f10, f11, f12, f13);
        } else if (i12 != 2) {
            c(f10, f11, f12, f13);
        } else {
            f(i10, i11);
        }
    }

    public final void f(int i10, int i11) {
        float f10 = this.mPercentX;
        float f11 = 0;
        this.f11014c = (i10 * f10) + f11;
        this.f11015d = (i11 * f10) + f11;
    }

    public void g(androidx.constraintlayout.core.motion.utils.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, float f10, float f11, String[] strArr, float[] fArr) {
        float fCenterX = eVar.centerX();
        float fCenterY = eVar.centerY();
        float fCenterX2 = eVar2.centerX() - fCenterX;
        float fCenterY2 = eVar2.centerY() - fCenterY;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = (f10 - fCenterX) / fCenterX2;
            strArr[1] = "percentY";
            fArr[1] = (f11 - fCenterY) / fCenterY2;
            return;
        }
        if ("percentX".equals(str)) {
            fArr[0] = (f10 - fCenterX) / fCenterX2;
            fArr[1] = (f11 - fCenterY) / fCenterY2;
        } else {
            fArr[1] = (f10 - fCenterX) / fCenterX2;
            fArr[0] = (f11 - fCenterY) / fCenterY2;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void getAttributeNames(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        return a0.a(str);
    }

    public void h(androidx.constraintlayout.core.motion.utils.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, float f10, float f11, String[] strArr, float[] fArr) {
        float fCenterX = eVar.centerX();
        float fCenterY = eVar.centerY();
        float fCenterX2 = eVar2.centerX() - fCenterX;
        float fCenterY2 = eVar2.centerY() - fCenterY;
        float fHypot = (float) Math.hypot(fCenterX2, fCenterY2);
        if (fHypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f12 = fCenterX2 / fHypot;
        float f13 = fCenterY2 / fHypot;
        float f14 = f11 - fCenterY;
        float f15 = f10 - fCenterX;
        float f16 = ((f12 * f14) - (f15 * f13)) / fHypot;
        float f17 = ((f12 * f15) + (f13 * f14)) / fHypot;
        String str = strArr[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                fArr[0] = f17;
                fArr[1] = f16;
                return;
            }
            return;
        }
        strArr[0] = "percentX";
        strArr[1] = "percentY";
        fArr[0] = f17;
        fArr[1] = f16;
    }

    public void i(r4.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, androidx.constraintlayout.core.motion.utils.e eVar3, float f10, float f11, String[] strArr, float[] fArr) {
        eVar2.centerX();
        eVar2.centerY();
        eVar3.centerX();
        eVar3.centerY();
        r4.e parent = eVar.getParent();
        int width = parent.getWidth();
        int height = parent.getHeight();
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = f10 / width;
            strArr[1] = "percentY";
            fArr[1] = f11 / height;
            return;
        }
        if ("percentX".equals(str)) {
            fArr[0] = f10 / width;
            fArr[1] = f11 / height;
        } else {
            fArr[1] = f10 / width;
            fArr[0] = f11 / height;
        }
    }

    public boolean intersects(int i10, int i11, androidx.constraintlayout.core.motion.utils.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, float f10, float f11) {
        e(i10, i11, eVar.centerX(), eVar.centerY(), eVar2.centerX(), eVar2.centerY());
        return Math.abs(f10 - this.f11014c) < 20.0f && Math.abs(f11 - this.f11015d) < 20.0f;
    }

    public void positionAttributes(r4.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, androidx.constraintlayout.core.motion.utils.e eVar3, float f10, float f11, String[] strArr, float[] fArr) {
        int i10 = this.mPositionType;
        if (i10 == 1) {
            h(eVar2, eVar3, f10, f11, strArr, fArr);
        } else if (i10 != 2) {
            g(eVar2, eVar3, f10, f11, strArr, fArr);
        } else {
            i(eVar, eVar2, eVar3, f10, f11, strArr, fArr);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 == 100) {
            this.mFramePosition = i11;
            return true;
        }
        if (i10 == 508) {
            this.mCurveFit = i11;
            return true;
        }
        if (i10 != 510) {
            return super.setValue(i10, i11);
        }
        this.mPositionType = i11;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    /* JADX INFO: renamed from: clone */
    public a mo3801clone() {
        return new d().copy(this);
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        switch (i10) {
            case 503:
                this.mPercentWidth = f10;
                return true;
            case x.d.TYPE_PERCENT_HEIGHT /* 504 */:
                this.mPercentHeight = f10;
                return true;
            case x.d.TYPE_SIZE_PERCENT /* 505 */:
                this.mPercentWidth = f10;
                this.mPercentHeight = f10;
                return true;
            case x.d.TYPE_PERCENT_X /* 506 */:
                this.mPercentX = f10;
                return true;
            case x.d.TYPE_PERCENT_Y /* 507 */:
                this.mPercentY = f10;
                return true;
            default:
                return super.setValue(i10, f10);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (i10 != 501) {
            return super.setValue(i10, str);
        }
        this.mTransitionEasing = str.toString();
        return true;
    }
}
