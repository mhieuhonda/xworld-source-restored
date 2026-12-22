package androidx.compose.animation.core;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f4458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4461d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f4462e;

    public o0(@NotNull float[] fArr, @NotNull List<float[]> list) {
        int i10;
        int length = fArr.length;
        int i11 = 0;
        int length2 = list.get(0).length;
        this.f4462e = new float[length2];
        int i12 = length - 1;
        ArrayList arrayListE = e(i12, length2);
        ArrayList arrayListE2 = e(length, length2);
        for (int i13 = 0; i13 < length2; i13++) {
            int i14 = 0;
            while (i14 < i12) {
                int i15 = i14 + 1;
                ((float[]) arrayListE.get(i14))[i13] = (list.get(i15)[i13] - list.get(i14)[i13]) / (fArr[i15] - fArr[i14]);
                if (i14 == 0) {
                    ((float[]) arrayListE2.get(i14))[i13] = ((float[]) arrayListE.get(i14))[i13];
                } else {
                    ((float[]) arrayListE2.get(i14))[i13] = (((float[]) arrayListE.get(i14 - 1))[i13] + ((float[]) arrayListE.get(i14))[i13]) * 0.5f;
                }
                i14 = i15;
            }
            ((float[]) arrayListE2.get(i12))[i13] = ((float[]) arrayListE.get(length - 2))[i13];
        }
        int i16 = 0;
        while (i16 < i12) {
            int i17 = i11;
            while (i17 < length2) {
                if (((float[]) arrayListE.get(i16))[i17] == 0.0f) {
                    ((float[]) arrayListE2.get(i16))[i17] = 0.0f;
                    ((float[]) arrayListE2.get(i16 + 1))[i17] = 0.0f;
                    i10 = length2;
                } else {
                    float f10 = ((float[]) arrayListE2.get(i16))[i17] / ((float[]) arrayListE.get(i16))[i17];
                    int i18 = i16 + 1;
                    float f11 = ((float[]) arrayListE2.get(i18))[i17] / ((float[]) arrayListE.get(i16))[i17];
                    i10 = length2;
                    float fHypot = (float) Math.hypot(f10, f11);
                    if (fHypot > 9.0d) {
                        float f12 = 3.0f / fHypot;
                        ((float[]) arrayListE2.get(i16))[i17] = f10 * f12 * ((float[]) arrayListE.get(i16))[i17];
                        ((float[]) arrayListE2.get(i18))[i17] = f12 * f11 * ((float[]) arrayListE.get(i16))[i17];
                    }
                }
                i17++;
                length2 = i10;
            }
            i16++;
            i11 = 0;
        }
        this.f4458a = fArr;
        this.f4459b = a(list);
        this.f4460c = arrayListE2;
    }

    public final ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        return arrayList;
    }

    public final float b(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f11 * f11;
        float f17 = 6;
        float f18 = f17 * f11;
        float f19 = (((((-6) * f16) * f13) + (f13 * f18)) + ((f17 * f16) * f12)) - (f18 * f12);
        float f20 = 3 * f10;
        return ((((f19 + ((f20 * f15) * f16)) + ((f20 * f14) * f16)) - (((2 * f10) * f15) * f11)) - (((4 * f10) * f14) * f11)) + (f10 * f14);
    }

    public final float c(float f10, int i10) {
        float[] fArr = this.f4458a;
        int length = fArr.length;
        int i11 = 0;
        float f11 = fArr[0];
        if (f10 < f11) {
            f10 = f11;
        } else {
            float f12 = fArr[length - 1];
            if (f10 >= f12) {
                f10 = f12;
            }
        }
        int i12 = length - 1;
        while (i11 < i12) {
            float[] fArr2 = this.f4458a;
            int i13 = i11 + 1;
            float f13 = fArr2[i13];
            if (f10 <= f13) {
                float f14 = fArr2[i11];
                float f15 = f13 - f14;
                return b(f15, (f10 - f14) / f15, ((float[]) this.f4459b.get(i11))[i10], ((float[]) this.f4459b.get(i13))[i10], ((float[]) this.f4460c.get(i11))[i10], ((float[]) this.f4460c.get(i13))[i10]) / f15;
            }
            i11 = i13;
        }
        return 0.0f;
    }

    public final float d(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f11 * f11;
        float f17 = f16 * f11;
        float f18 = 3 * f16;
        float f19 = ((-2) * f17 * f13) + (f13 * f18);
        float f20 = 2;
        float f21 = f15 * f10;
        float f22 = ((f19 + ((f20 * f17) * f12)) - (f18 * f12)) + f12 + (f21 * f17);
        float f23 = f10 * f14;
        return (((f22 + (f17 * f23)) - (f21 * f16)) - (((f20 * f10) * f14) * f16)) + (f23 * f11);
    }

    public final ArrayList e(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < i10; i12++) {
            arrayList.add(new float[i11]);
        }
        return arrayList;
    }

    public final void getPos(float f10, @NotNull float[] fArr) {
        int length = this.f4458a.length;
        int i10 = 0;
        int length2 = ((float[]) this.f4459b.get(0)).length;
        if (this.f4461d) {
            float[] fArr2 = this.f4458a;
            float f11 = fArr2[0];
            if (f10 <= f11) {
                getSlope(f11, this.f4462e);
                for (int i11 = 0; i11 < length2; i11++) {
                    fArr[i11] = ((float[]) this.f4459b.get(0))[i11] + ((f10 - this.f4458a[0]) * this.f4462e[i11]);
                }
                return;
            }
            int i12 = length - 1;
            float f12 = fArr2[i12];
            if (f10 >= f12) {
                getSlope(f12, this.f4462e);
                while (i10 < length2) {
                    fArr[i10] = ((float[]) this.f4459b.get(i12))[i10] + ((f10 - this.f4458a[i12]) * this.f4462e[i10]);
                    i10++;
                }
                return;
            }
        } else {
            float[] fArr3 = this.f4458a;
            if (f10 <= fArr3[0]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    fArr[i13] = ((float[]) this.f4459b.get(0))[i13];
                }
                return;
            }
            int i14 = length - 1;
            if (f10 >= fArr3[i14]) {
                while (i10 < length2) {
                    fArr[i10] = ((float[]) this.f4459b.get(i14))[i10];
                    i10++;
                }
                return;
            }
        }
        int i15 = length - 1;
        int i16 = 0;
        while (i16 < i15) {
            if (f10 == this.f4458a[i16]) {
                for (int i17 = 0; i17 < length2; i17++) {
                    fArr[i17] = ((float[]) this.f4459b.get(i16))[i17];
                }
            }
            float[] fArr4 = this.f4458a;
            int i18 = i16 + 1;
            float f13 = fArr4[i18];
            if (f10 < f13) {
                float f14 = fArr4[i16];
                float f15 = f13 - f14;
                float f16 = (f10 - f14) / f15;
                int i19 = 0;
                while (i19 < length2) {
                    float f17 = f15;
                    fArr[i19] = d(f17, f16, ((float[]) this.f4459b.get(i16))[i19], ((float[]) this.f4459b.get(i18))[i19], ((float[]) this.f4460c.get(i16))[i19], ((float[]) this.f4460c.get(i18))[i19]);
                    i19++;
                    f15 = f17;
                }
                return;
            }
            i16 = i18;
        }
    }

    public final void getSlope(float f10, @NotNull float[] fArr) {
        float f11;
        int length = this.f4458a.length;
        int length2 = ((float[]) this.f4459b.get(0)).length;
        float[] fArr2 = this.f4458a;
        float f12 = fArr2[0];
        if (f10 <= f12) {
            f11 = f12;
        } else {
            f11 = fArr2[length - 1];
            if (f10 < f11) {
                f11 = f10;
            }
        }
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < i10) {
            float[] fArr3 = this.f4458a;
            int i12 = i11 + 1;
            float f13 = fArr3[i12];
            if (f11 <= f13) {
                float f14 = fArr3[i11];
                float f15 = f13 - f14;
                float f16 = (f11 - f14) / f15;
                int i13 = 0;
                while (i13 < length2) {
                    float f17 = f15;
                    fArr[i13] = b(f17, f16, ((float[]) this.f4459b.get(i11))[i13], ((float[]) this.f4459b.get(i12))[i13], ((float[]) this.f4460c.get(i11))[i13], ((float[]) this.f4460c.get(i12))[i13]) / f17;
                    i13++;
                    f15 = f17;
                }
                return;
            }
            i11 = i12;
        }
    }

    public final void getSlope(float f10, @NotNull n nVar) {
        float f11;
        int length = this.f4458a.length;
        int length2 = ((float[]) this.f4459b.get(0)).length;
        float[] fArr = this.f4458a;
        float f12 = fArr[0];
        if (f10 <= f12) {
            f11 = f12;
        } else {
            f11 = fArr[length - 1];
            if (f10 < f11) {
                f11 = f10;
            }
        }
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < i10) {
            float[] fArr2 = this.f4458a;
            int i12 = i11 + 1;
            float f13 = fArr2[i12];
            if (f11 <= f13) {
                float f14 = fArr2[i11];
                float f15 = f13 - f14;
                float f16 = (f11 - f14) / f15;
                int i13 = 0;
                while (i13 < length2) {
                    float f17 = f15;
                    nVar.set$animation_core_release(i13, b(f17, f16, ((float[]) this.f4459b.get(i11))[i13], ((float[]) this.f4459b.get(i12))[i13], ((float[]) this.f4460c.get(i11))[i13], ((float[]) this.f4460c.get(i12))[i13]) / f17);
                    i13++;
                    f15 = f17;
                }
                return;
            }
            i11 = i12;
        }
    }

    public final float getPos(float f10, int i10) {
        float f11;
        float f12;
        float fC;
        float[] fArr = this.f4458a;
        int length = fArr.length;
        int i11 = 0;
        if (this.f4461d) {
            if (f10 <= fArr[0]) {
                f11 = ((float[]) this.f4459b.get(0))[i10];
                float f13 = this.f4458a[0];
                f12 = f10 - f13;
                fC = c(f13, i10);
            } else {
                int i12 = length - 1;
                if (f10 >= fArr[i12]) {
                    f11 = ((float[]) this.f4459b.get(i12))[i10];
                    float f14 = this.f4458a[i12];
                    f12 = f10 - f14;
                    fC = c(f14, i10);
                }
            }
            return f11 + (f12 * fC);
        }
        if (f10 <= fArr[0]) {
            return ((float[]) this.f4459b.get(0))[i10];
        }
        int i13 = length - 1;
        if (f10 >= fArr[i13]) {
            return ((float[]) this.f4459b.get(i13))[i10];
        }
        int i14 = length - 1;
        while (i11 < i14) {
            float[] fArr2 = this.f4458a;
            float f15 = fArr2[i11];
            if (f10 == f15) {
                return ((float[]) this.f4459b.get(i11))[i10];
            }
            int i15 = i11 + 1;
            float f16 = fArr2[i15];
            if (f10 < f16) {
                float f17 = f16 - f15;
                return d(f17, (f10 - f15) / f17, ((float[]) this.f4459b.get(i11))[i10], ((float[]) this.f4459b.get(i15))[i10], ((float[]) this.f4460c.get(i11))[i10], ((float[]) this.f4460c.get(i15))[i10]);
            }
            i11 = i15;
        }
        return 0.0f;
    }

    public final void getPos(float f10, @NotNull n nVar) {
        int length = this.f4458a.length;
        int i10 = 0;
        int length2 = ((float[]) this.f4459b.get(0)).length;
        if (this.f4461d) {
            float[] fArr = this.f4458a;
            float f11 = fArr[0];
            if (f10 <= f11) {
                getSlope(f11, this.f4462e);
                for (int i11 = 0; i11 < length2; i11++) {
                    nVar.set$animation_core_release(i11, ((float[]) this.f4459b.get(0))[i11] + ((f10 - this.f4458a[0]) * this.f4462e[i11]));
                }
                return;
            }
            int i12 = length - 1;
            float f12 = fArr[i12];
            if (f10 >= f12) {
                getSlope(f12, this.f4462e);
                while (i10 < length2) {
                    nVar.set$animation_core_release(i10, ((float[]) this.f4459b.get(i12))[i10] + ((f10 - this.f4458a[i12]) * this.f4462e[i10]));
                    i10++;
                }
                return;
            }
        } else {
            float[] fArr2 = this.f4458a;
            if (f10 <= fArr2[0]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    nVar.set$animation_core_release(i13, ((float[]) this.f4459b.get(0))[i13]);
                }
                return;
            }
            int i14 = length - 1;
            if (f10 >= fArr2[i14]) {
                while (i10 < length2) {
                    nVar.set$animation_core_release(i10, ((float[]) this.f4459b.get(i14))[i10]);
                    i10++;
                }
                return;
            }
        }
        int i15 = length - 1;
        int i16 = 0;
        while (i16 < i15) {
            if (f10 == this.f4458a[i16]) {
                for (int i17 = 0; i17 < length2; i17++) {
                    nVar.set$animation_core_release(i17, ((float[]) this.f4459b.get(i16))[i17]);
                }
            }
            float[] fArr3 = this.f4458a;
            int i18 = i16 + 1;
            float f13 = fArr3[i18];
            if (f10 < f13) {
                float f14 = fArr3[i16];
                float f15 = f13 - f14;
                float f16 = (f10 - f14) / f15;
                int i19 = 0;
                while (i19 < length2) {
                    float f17 = f15;
                    nVar.set$animation_core_release(i19, d(f17, f16, ((float[]) this.f4459b.get(i16))[i19], ((float[]) this.f4459b.get(i18))[i19], ((float[]) this.f4460c.get(i16))[i19], ((float[]) this.f4460c.get(i18))[i19]));
                    i19++;
                    f15 = f17;
                }
                return;
            }
            i16 = i18;
        }
    }
}
