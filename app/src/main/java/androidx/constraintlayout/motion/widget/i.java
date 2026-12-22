package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class i extends j {
    public static final String DRAWPATH = "drawPath";
    public static final String PERCENT_HEIGHT = "percentHeight";
    public static final String PERCENT_WIDTH = "percentWidth";
    public static final String PERCENT_X = "percentX";
    public static final String PERCENT_Y = "percentY";
    public static final String SIZE_PERCENT = "sizePercent";
    public static final String TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11652f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11653g = e.UNSET;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11654h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11655i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11656j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11657k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11658l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11659m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11660n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11661o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11662p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11663q = Float.NaN;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f11664a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f11664a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyPosition_motionTarget, 1);
            f11664a.append(R$styleable.KeyPosition_framePosition, 2);
            f11664a.append(R$styleable.KeyPosition_transitionEasing, 3);
            f11664a.append(R$styleable.KeyPosition_curveFit, 4);
            f11664a.append(R$styleable.KeyPosition_drawPath, 5);
            f11664a.append(R$styleable.KeyPosition_percentX, 6);
            f11664a.append(R$styleable.KeyPosition_percentY, 7);
            f11664a.append(R$styleable.KeyPosition_keyPositionType, 9);
            f11664a.append(R$styleable.KeyPosition_sizePercent, 8);
            f11664a.append(R$styleable.KeyPosition_percentWidth, 11);
            f11664a.append(R$styleable.KeyPosition_percentHeight, 12);
            f11664a.append(R$styleable.KeyPosition_pathMotionArc, 10);
        }

        public static void b(i iVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f11664a.get(index)) {
                    case 1:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, iVar.f11608b);
                            iVar.f11608b = resourceId;
                            if (resourceId == -1) {
                                iVar.f11609c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            iVar.f11609c = typedArray.getString(index);
                        } else {
                            iVar.f11608b = typedArray.getResourceId(index, iVar.f11608b);
                        }
                        break;
                    case 2:
                        iVar.f11607a = typedArray.getInt(index, iVar.f11607a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            iVar.f11652f = typedArray.getString(index);
                        } else {
                            iVar.f11652f = androidx.constraintlayout.core.motion.utils.d.NAMED_EASING[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        iVar.f11665e = typedArray.getInteger(index, iVar.f11665e);
                        break;
                    case 5:
                        iVar.f11654h = typedArray.getInt(index, iVar.f11654h);
                        break;
                    case 6:
                        iVar.f11657k = typedArray.getFloat(index, iVar.f11657k);
                        break;
                    case 7:
                        iVar.f11658l = typedArray.getFloat(index, iVar.f11658l);
                        break;
                    case 8:
                        float f10 = typedArray.getFloat(index, iVar.f11656j);
                        iVar.f11655i = f10;
                        iVar.f11656j = f10;
                        break;
                    case 9:
                        iVar.f11661o = typedArray.getInt(index, iVar.f11661o);
                        break;
                    case 10:
                        iVar.f11653g = typedArray.getInt(index, iVar.f11653g);
                        break;
                    case 11:
                        iVar.f11655i = typedArray.getFloat(index, iVar.f11655i);
                        break;
                    case 12:
                        iVar.f11656j = typedArray.getFloat(index, iVar.f11656j);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f11664a.get(index));
                        break;
                }
            }
            if (iVar.f11607a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public i() {
        this.mType = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void addValues(HashMap<String, androidx.constraintlayout.motion.utils.d> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public e copy(e eVar) {
        super.copy(eVar);
        i iVar = (i) eVar;
        this.f11652f = iVar.f11652f;
        this.f11653g = iVar.f11653g;
        this.f11654h = iVar.f11654h;
        this.f11655i = iVar.f11655i;
        this.f11656j = Float.NaN;
        this.f11657k = iVar.f11657k;
        this.f11658l = iVar.f11658l;
        this.f11659m = iVar.f11659m;
        this.f11660n = iVar.f11660n;
        this.f11662p = iVar.f11662p;
        this.f11663q = iVar.f11663q;
        return this;
    }

    public final void e(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = Float.isNaN(this.f11657k) ? 0.0f : this.f11657k;
        float f17 = Float.isNaN(this.f11660n) ? 0.0f : this.f11660n;
        float f18 = Float.isNaN(this.f11658l) ? 0.0f : this.f11658l;
        this.f11662p = (int) (f10 + (f16 * f14) + ((Float.isNaN(this.f11659m) ? 0.0f : this.f11659m) * f15));
        this.f11663q = (int) (f11 + (f14 * f17) + (f15 * f18));
    }

    public final void f(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = this.f11657k;
        float f17 = this.f11658l;
        this.f11662p = f10 + (f14 * f16) + ((-f15) * f17);
        this.f11663q = f11 + (f15 * f16) + (f14 * f17);
    }

    public void g(int i10, int i11, float f10, float f11, float f12, float f13) {
        int i12 = this.f11661o;
        if (i12 == 1) {
            f(f10, f11, f12, f13);
        } else if (i12 != 2) {
            e(f10, f11, f12, f13);
        } else {
            h(i10, i11);
        }
    }

    public final void h(int i10, int i11) {
        float f10 = this.f11657k;
        float f11 = 0;
        this.f11662p = (i10 * f10) + f11;
        this.f11663q = (i11 * f10) + f11;
    }

    public void i(RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fCenterX2 = rectF2.centerX() - fCenterX;
        float fCenterY2 = rectF2.centerY() - fCenterY;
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

    @Override // androidx.constraintlayout.motion.widget.j
    public boolean intersects(int i10, int i11, RectF rectF, RectF rectF2, float f10, float f11) {
        g(i10, i11, rectF.centerX(), rectF.centerY(), rectF2.centerX(), rectF2.centerY());
        return Math.abs(f10 - this.f11662p) < 20.0f && Math.abs(f11 - this.f11663q) < 20.0f;
    }

    public void j(RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fCenterX2 = rectF2.centerX() - fCenterX;
        float fCenterY2 = rectF2.centerY() - fCenterY;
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

    public void k(View view, RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        rectF.centerX();
        rectF.centerY();
        rectF2.centerX();
        rectF2.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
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

    @Override // androidx.constraintlayout.motion.widget.e
    public void load(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyPosition));
    }

    @Override // androidx.constraintlayout.motion.widget.j
    public void positionAttributes(View view, RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        int i10 = this.f11661o;
        if (i10 == 1) {
            j(rectF, rectF2, f10, f11, strArr, fArr);
        } else if (i10 != 2) {
            i(rectF, rectF2, f10, f11, strArr, fArr);
        } else {
            k(view, rectF, rectF2, f10, f11, strArr, fArr);
        }
    }

    public void setType(int i10) {
        this.f11661o = i10;
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void setValue(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "transitionEasing":
                this.f11652f = obj.toString();
                break;
            case "percentWidth":
                this.f11655i = c(obj);
                break;
            case "percentHeight":
                this.f11656j = c(obj);
                break;
            case "drawPath":
                this.f11654h = d(obj);
                break;
            case "sizePercent":
                float fC = c(obj);
                this.f11655i = fC;
                this.f11656j = fC;
                break;
            case "percentX":
                this.f11657k = c(obj);
                break;
            case "percentY":
                this.f11658l = c(obj);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    /* JADX INFO: renamed from: clone */
    public e mo3802clone() {
        return new i().copy(this);
    }
}
