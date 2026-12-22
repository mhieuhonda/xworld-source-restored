package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class f extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19633j;

    public f(g.b... bVarArr) {
        super(bVarArr);
        this.f19633j = true;
    }

    public int getIntValue(float f10) {
        int intValue;
        int i10;
        int intValue2;
        int intValue3;
        float f11;
        int i11 = this.f19641a;
        if (i11 != 2) {
            if (f10 <= 0.0f) {
                g.b bVar = (g.b) this.f19645e.get(0);
                g.b bVar2 = (g.b) this.f19645e.get(1);
                intValue2 = bVar.getIntValue();
                intValue3 = bVar2.getIntValue();
                float fraction = bVar.getFraction();
                float fraction2 = bVar2.getFraction();
                Interpolator interpolator = bVar2.getInterpolator();
                if (interpolator != null) {
                    f10 = interpolator.getInterpolation(f10);
                }
                f11 = (f10 - fraction) / (fraction2 - fraction);
                l lVar = this.f19646f;
                if (lVar != null) {
                    return ((Number) lVar.evaluate(f11, Integer.valueOf(intValue2), Integer.valueOf(intValue3))).intValue();
                }
            } else if (f10 >= 1.0f) {
                g.b bVar3 = (g.b) this.f19645e.get(i11 - 2);
                g.b bVar4 = (g.b) this.f19645e.get(this.f19641a - 1);
                intValue2 = bVar3.getIntValue();
                intValue3 = bVar4.getIntValue();
                float fraction3 = bVar3.getFraction();
                float fraction4 = bVar4.getFraction();
                Interpolator interpolator2 = bVar4.getInterpolator();
                if (interpolator2 != null) {
                    f10 = interpolator2.getInterpolation(f10);
                }
                f11 = (f10 - fraction3) / (fraction4 - fraction3);
                l lVar2 = this.f19646f;
                if (lVar2 != null) {
                    return ((Number) lVar2.evaluate(f11, Integer.valueOf(intValue2), Integer.valueOf(intValue3))).intValue();
                }
            } else {
                g.b bVar5 = (g.b) this.f19645e.get(0);
                int i12 = 1;
                while (true) {
                    int i13 = this.f19641a;
                    if (i12 >= i13) {
                        return ((Number) ((g) this.f19645e.get(i13 - 1)).getValue()).intValue();
                    }
                    g.b bVar6 = (g.b) this.f19645e.get(i12);
                    if (f10 < bVar6.getFraction()) {
                        Interpolator interpolator3 = bVar6.getInterpolator();
                        if (interpolator3 != null) {
                            f10 = interpolator3.getInterpolation(f10);
                        }
                        f10 = (f10 - bVar5.getFraction()) / (bVar6.getFraction() - bVar5.getFraction());
                        intValue = bVar5.getIntValue();
                        int intValue4 = bVar6.getIntValue();
                        l lVar3 = this.f19646f;
                        if (lVar3 != null) {
                            return ((Number) lVar3.evaluate(f10, Integer.valueOf(intValue), Integer.valueOf(intValue4))).intValue();
                        }
                        i10 = intValue4 - intValue;
                    } else {
                        i12++;
                        bVar5 = bVar6;
                    }
                }
            }
            return intValue2 + ((int) (f11 * (intValue3 - intValue2)));
        }
        if (this.f19633j) {
            this.f19633j = false;
            this.f19630g = ((g.b) this.f19645e.get(0)).getIntValue();
            int intValue5 = ((g.b) this.f19645e.get(1)).getIntValue();
            this.f19631h = intValue5;
            this.f19632i = intValue5 - this.f19630g;
        }
        Interpolator interpolator4 = this.f19644d;
        if (interpolator4 != null) {
            f10 = interpolator4.getInterpolation(f10);
        }
        l lVar4 = this.f19646f;
        if (lVar4 != null) {
            return ((Number) lVar4.evaluate(f10, Integer.valueOf(this.f19630g), Integer.valueOf(this.f19631h))).intValue();
        }
        intValue = this.f19630g;
        i10 = this.f19632i;
        return intValue + ((int) (f10 * i10));
    }

    @Override // com.nineoldandroids.animation.h
    public Object getValue(float f10) {
        return Integer.valueOf(getIntValue(f10));
    }

    @Override // com.nineoldandroids.animation.h
    /* JADX INFO: renamed from: clone */
    public f mo4219clone() {
        ArrayList arrayList = this.f19645e;
        int size = arrayList.size();
        g.b[] bVarArr = new g.b[size];
        for (int i10 = 0; i10 < size; i10++) {
            bVarArr[i10] = (g.b) ((g) arrayList.get(i10)).mo4220clone();
        }
        return new f(bVarArr);
    }
}
