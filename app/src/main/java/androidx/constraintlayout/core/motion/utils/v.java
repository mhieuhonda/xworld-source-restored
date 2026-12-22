package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f11195a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f11196b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11197c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f11198d = new int[10];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f11199e = new float[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11200f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f11201g = new int[5];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f11202h = new String[5];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11203i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f11204j = new int[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f11205k = new boolean[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11206l = 0;

    public void add(int i10, int i11) {
        int i12 = this.f11197c;
        int[] iArr = this.f11195a;
        if (i12 >= iArr.length) {
            this.f11195a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f11196b;
            this.f11196b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f11195a;
        int i13 = this.f11197c;
        iArr3[i13] = i10;
        int[] iArr4 = this.f11196b;
        this.f11197c = i13 + 1;
        iArr4[i13] = i11;
    }

    public void addIfNotNull(int i10, String str) {
        if (str != null) {
            add(i10, str);
        }
    }

    public void applyDelta(x xVar) {
        for (int i10 = 0; i10 < this.f11197c; i10++) {
            xVar.setValue(this.f11195a[i10], this.f11196b[i10]);
        }
        for (int i11 = 0; i11 < this.f11200f; i11++) {
            xVar.setValue(this.f11198d[i11], this.f11199e[i11]);
        }
        for (int i12 = 0; i12 < this.f11203i; i12++) {
            xVar.setValue(this.f11201g[i12], this.f11202h[i12]);
        }
        for (int i13 = 0; i13 < this.f11206l; i13++) {
            xVar.setValue(this.f11204j[i13], this.f11205k[i13]);
        }
    }

    public void clear() {
        this.f11206l = 0;
        this.f11203i = 0;
        this.f11200f = 0;
        this.f11197c = 0;
    }

    public int getInteger(int i10) {
        for (int i11 = 0; i11 < this.f11197c; i11++) {
            if (this.f11195a[i11] == i10) {
                return this.f11196b[i11];
            }
        }
        return -1;
    }

    public void add(int i10, float f10) {
        int i11 = this.f11200f;
        int[] iArr = this.f11198d;
        if (i11 >= iArr.length) {
            this.f11198d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f11199e;
            this.f11199e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f11198d;
        int i12 = this.f11200f;
        iArr2[i12] = i10;
        float[] fArr2 = this.f11199e;
        this.f11200f = i12 + 1;
        fArr2[i12] = f10;
    }

    public void applyDelta(v vVar) {
        for (int i10 = 0; i10 < this.f11197c; i10++) {
            vVar.add(this.f11195a[i10], this.f11196b[i10]);
        }
        for (int i11 = 0; i11 < this.f11200f; i11++) {
            vVar.add(this.f11198d[i11], this.f11199e[i11]);
        }
        for (int i12 = 0; i12 < this.f11203i; i12++) {
            vVar.add(this.f11201g[i12], this.f11202h[i12]);
        }
        for (int i13 = 0; i13 < this.f11206l; i13++) {
            vVar.add(this.f11204j[i13], this.f11205k[i13]);
        }
    }

    public void add(int i10, String str) {
        int i11 = this.f11203i;
        int[] iArr = this.f11201g;
        if (i11 >= iArr.length) {
            this.f11201g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f11202h;
            this.f11202h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f11201g;
        int i12 = this.f11203i;
        iArr2[i12] = i10;
        String[] strArr2 = this.f11202h;
        this.f11203i = i12 + 1;
        strArr2[i12] = str;
    }

    public void add(int i10, boolean z10) {
        int i11 = this.f11206l;
        int[] iArr = this.f11204j;
        if (i11 >= iArr.length) {
            this.f11204j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f11205k;
            this.f11205k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f11204j;
        int i12 = this.f11206l;
        iArr2[i12] = i10;
        boolean[] zArr2 = this.f11205k;
        this.f11206l = i12 + 1;
        zArr2[i12] = z10;
    }
}
