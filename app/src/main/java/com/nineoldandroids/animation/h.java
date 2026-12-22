package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.g;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f19642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f19643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Interpolator f19644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f19645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f19646f;

    public h(g... gVarArr) {
        this.f19641a = gVarArr.length;
        ArrayList arrayList = new ArrayList();
        this.f19645e = arrayList;
        arrayList.addAll(Arrays.asList(gVarArr));
        this.f19642b = (g) this.f19645e.get(0);
        g gVar = (g) this.f19645e.get(this.f19641a - 1);
        this.f19643c = gVar;
        this.f19644d = gVar.getInterpolator();
    }

    public static h ofFloat(float... fArr) {
        int length = fArr.length;
        g.a[] aVarArr = new g.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (g.a) g.ofFloat(0.0f);
            aVarArr[1] = (g.a) g.ofFloat(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (g.a) g.ofFloat(0.0f, fArr[0]);
            for (int i10 = 1; i10 < length; i10++) {
                aVarArr[i10] = (g.a) g.ofFloat(i10 / (length - 1), fArr[i10]);
            }
        }
        return new d(aVarArr);
    }

    public static h ofInt(int... iArr) {
        int length = iArr.length;
        g.b[] bVarArr = new g.b[Math.max(length, 2)];
        if (length == 1) {
            bVarArr[0] = (g.b) g.ofInt(0.0f);
            bVarArr[1] = (g.b) g.ofInt(1.0f, iArr[0]);
        } else {
            bVarArr[0] = (g.b) g.ofInt(0.0f, iArr[0]);
            for (int i10 = 1; i10 < length; i10++) {
                bVarArr[i10] = (g.b) g.ofInt(i10 / (length - 1), iArr[i10]);
            }
        }
        return new f(bVarArr);
    }

    public static h ofKeyframe(g... gVarArr) {
        int length = gVarArr.length;
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (g gVar : gVarArr) {
            if (gVar instanceof g.a) {
                z10 = true;
            } else if (gVar instanceof g.b) {
                z11 = true;
            } else {
                z12 = true;
            }
        }
        if (z10 && !z11 && !z12) {
            g.a[] aVarArr = new g.a[length];
            while (i10 < length) {
                aVarArr[i10] = (g.a) gVarArr[i10];
                i10++;
            }
            return new d(aVarArr);
        }
        if (!z11 || z10 || z12) {
            return new h(gVarArr);
        }
        g.b[] bVarArr = new g.b[length];
        while (i10 < length) {
            bVarArr[i10] = (g.b) gVarArr[i10];
            i10++;
        }
        return new f(bVarArr);
    }

    public static h ofObject(Object... objArr) {
        int length = objArr.length;
        g.c[] cVarArr = new g.c[Math.max(length, 2)];
        if (length == 1) {
            cVarArr[0] = (g.c) g.ofObject(0.0f);
            cVarArr[1] = (g.c) g.ofObject(1.0f, objArr[0]);
        } else {
            cVarArr[0] = (g.c) g.ofObject(0.0f, objArr[0]);
            for (int i10 = 1; i10 < length; i10++) {
                cVarArr[i10] = (g.c) g.ofObject(i10 / (length - 1), objArr[i10]);
            }
        }
        return new h(cVarArr);
    }

    public Object getValue(float f10) {
        int i10 = this.f19641a;
        if (i10 == 2) {
            Interpolator interpolator = this.f19644d;
            if (interpolator != null) {
                f10 = interpolator.getInterpolation(f10);
            }
            return this.f19646f.evaluate(f10, this.f19642b.getValue(), this.f19643c.getValue());
        }
        int i11 = 1;
        if (f10 <= 0.0f) {
            g gVar = (g) this.f19645e.get(1);
            Interpolator interpolator2 = gVar.getInterpolator();
            if (interpolator2 != null) {
                f10 = interpolator2.getInterpolation(f10);
            }
            float fraction = this.f19642b.getFraction();
            return this.f19646f.evaluate((f10 - fraction) / (gVar.getFraction() - fraction), this.f19642b.getValue(), gVar.getValue());
        }
        if (f10 >= 1.0f) {
            g gVar2 = (g) this.f19645e.get(i10 - 2);
            Interpolator interpolator3 = this.f19643c.getInterpolator();
            if (interpolator3 != null) {
                f10 = interpolator3.getInterpolation(f10);
            }
            float fraction2 = gVar2.getFraction();
            return this.f19646f.evaluate((f10 - fraction2) / (this.f19643c.getFraction() - fraction2), gVar2.getValue(), this.f19643c.getValue());
        }
        g gVar3 = this.f19642b;
        while (i11 < this.f19641a) {
            g gVar4 = (g) this.f19645e.get(i11);
            if (f10 < gVar4.getFraction()) {
                Interpolator interpolator4 = gVar4.getInterpolator();
                if (interpolator4 != null) {
                    f10 = interpolator4.getInterpolation(f10);
                }
                float fraction3 = gVar3.getFraction();
                return this.f19646f.evaluate((f10 - fraction3) / (gVar4.getFraction() - fraction3), gVar3.getValue(), gVar4.getValue());
            }
            i11++;
            gVar3 = gVar4;
        }
        return this.f19643c.getValue();
    }

    public void setEvaluator(l lVar) {
        this.f19646f = lVar;
    }

    public String toString() {
        String str = " ";
        for (int i10 = 0; i10 < this.f19641a; i10++) {
            str = str + ((g) this.f19645e.get(i10)).getValue() + "  ";
        }
        return str;
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public h mo4219clone() {
        ArrayList arrayList = this.f19645e;
        int size = arrayList.size();
        g[] gVarArr = new g[size];
        for (int i10 = 0; i10 < size; i10++) {
            gVarArr[i10] = ((g) arrayList.get(i10)).mo4220clone();
        }
        return new h(gVarArr);
    }
}
