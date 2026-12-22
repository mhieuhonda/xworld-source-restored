package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class d extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f19628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19629j;

    public d(g.a... aVarArr) {
        super(aVarArr);
        this.f19629j = true;
    }

    public float getFloatValue(float f10) {
        float floatValue;
        float f11;
        float floatValue2;
        float floatValue3;
        float f12;
        int i10 = this.f19641a;
        if (i10 != 2) {
            if (f10 <= 0.0f) {
                g.a aVar = (g.a) this.f19645e.get(0);
                g.a aVar2 = (g.a) this.f19645e.get(1);
                floatValue2 = aVar.getFloatValue();
                floatValue3 = aVar2.getFloatValue();
                float fraction = aVar.getFraction();
                float fraction2 = aVar2.getFraction();
                Interpolator interpolator = aVar2.getInterpolator();
                if (interpolator != null) {
                    f10 = interpolator.getInterpolation(f10);
                }
                f12 = (f10 - fraction) / (fraction2 - fraction);
                l lVar = this.f19646f;
                if (lVar != null) {
                    return ((Number) lVar.evaluate(f12, Float.valueOf(floatValue2), Float.valueOf(floatValue3))).floatValue();
                }
            } else if (f10 >= 1.0f) {
                g.a aVar3 = (g.a) this.f19645e.get(i10 - 2);
                g.a aVar4 = (g.a) this.f19645e.get(this.f19641a - 1);
                floatValue2 = aVar3.getFloatValue();
                floatValue3 = aVar4.getFloatValue();
                float fraction3 = aVar3.getFraction();
                float fraction4 = aVar4.getFraction();
                Interpolator interpolator2 = aVar4.getInterpolator();
                if (interpolator2 != null) {
                    f10 = interpolator2.getInterpolation(f10);
                }
                f12 = (f10 - fraction3) / (fraction4 - fraction3);
                l lVar2 = this.f19646f;
                if (lVar2 != null) {
                    return ((Number) lVar2.evaluate(f12, Float.valueOf(floatValue2), Float.valueOf(floatValue3))).floatValue();
                }
            } else {
                g.a aVar5 = (g.a) this.f19645e.get(0);
                int i11 = 1;
                while (true) {
                    int i12 = this.f19641a;
                    if (i11 >= i12) {
                        return ((Number) ((g) this.f19645e.get(i12 - 1)).getValue()).floatValue();
                    }
                    g.a aVar6 = (g.a) this.f19645e.get(i11);
                    if (f10 < aVar6.getFraction()) {
                        Interpolator interpolator3 = aVar6.getInterpolator();
                        if (interpolator3 != null) {
                            f10 = interpolator3.getInterpolation(f10);
                        }
                        f10 = (f10 - aVar5.getFraction()) / (aVar6.getFraction() - aVar5.getFraction());
                        floatValue = aVar5.getFloatValue();
                        float floatValue4 = aVar6.getFloatValue();
                        l lVar3 = this.f19646f;
                        if (lVar3 != null) {
                            return ((Number) lVar3.evaluate(f10, Float.valueOf(floatValue), Float.valueOf(floatValue4))).floatValue();
                        }
                        f11 = floatValue4 - floatValue;
                    } else {
                        i11++;
                        aVar5 = aVar6;
                    }
                }
            }
            return floatValue2 + (f12 * (floatValue3 - floatValue2));
        }
        if (this.f19629j) {
            this.f19629j = false;
            this.f19626g = ((g.a) this.f19645e.get(0)).getFloatValue();
            float floatValue5 = ((g.a) this.f19645e.get(1)).getFloatValue();
            this.f19627h = floatValue5;
            this.f19628i = floatValue5 - this.f19626g;
        }
        Interpolator interpolator4 = this.f19644d;
        if (interpolator4 != null) {
            f10 = interpolator4.getInterpolation(f10);
        }
        l lVar4 = this.f19646f;
        if (lVar4 != null) {
            return ((Number) lVar4.evaluate(f10, Float.valueOf(this.f19626g), Float.valueOf(this.f19627h))).floatValue();
        }
        floatValue = this.f19626g;
        f11 = this.f19628i;
        return floatValue + (f10 * f11);
    }

    @Override // com.nineoldandroids.animation.h
    public Object getValue(float f10) {
        return Float.valueOf(getFloatValue(f10));
    }

    @Override // com.nineoldandroids.animation.h
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public d mo4219clone() {
        ArrayList arrayList = this.f19645e;
        int size = arrayList.size();
        g.a[] aVarArr = new g.a[size];
        for (int i10 = 0; i10 < size; i10++) {
            aVarArr[i10] = (g.a) ((g) arrayList.get(i10)).mo4220clone();
        }
        return new d(aVarArr);
    }
}
