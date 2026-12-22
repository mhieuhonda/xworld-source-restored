package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class i implements b.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static float f10954m = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10955a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10956b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10957c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f10958d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10959e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f10960f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10961g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f10962h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f10963i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10964j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10965k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f10966l;
    protected final c mCache;

    public i(b bVar, c cVar) {
        this.f10966l = bVar;
        this.mCache = cVar;
        clear();
    }

    public final void a(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f10903id % this.f10957c;
        int[] iArr2 = this.f10958d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f10959e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f10959e[i10] = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void add(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f10954m;
        if (f10 <= (-f11) || f10 >= f11) {
            int iIndexOf = indexOf(solverVariable);
            if (iIndexOf == -1) {
                put(solverVariable, f10);
                return;
            }
            float[] fArr = this.f10961g;
            float f12 = fArr[iIndexOf] + f10;
            fArr[iIndexOf] = f12;
            float f13 = f10954m;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iIndexOf] = 0.0f;
            remove(solverVariable, z10);
        }
    }

    public final void b(int i10, SolverVariable solverVariable, float f10) {
        this.f10960f[i10] = solverVariable.f10903id;
        this.f10961g[i10] = f10;
        this.f10962h[i10] = -1;
        this.f10963i[i10] = -1;
        solverVariable.addToRow(this.f10966l);
        solverVariable.usageInRowCount++;
        this.f10964j++;
    }

    public final int c() {
        for (int i10 = 0; i10 < this.f10956b; i10++) {
            if (this.f10960f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void clear() {
        int i10 = this.f10964j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable variable = getVariable(i11);
            if (variable != null) {
                variable.removeFromRow(this.f10966l);
            }
        }
        for (int i12 = 0; i12 < this.f10956b; i12++) {
            this.f10960f[i12] = -1;
            this.f10959e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f10957c; i13++) {
            this.f10958d[i13] = -1;
        }
        this.f10964j = 0;
        this.f10965k = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean contains(SolverVariable solverVariable) {
        return indexOf(solverVariable) != -1;
    }

    public final void d() {
        int i10 = this.f10956b * 2;
        this.f10960f = Arrays.copyOf(this.f10960f, i10);
        this.f10961g = Arrays.copyOf(this.f10961g, i10);
        this.f10962h = Arrays.copyOf(this.f10962h, i10);
        this.f10963i = Arrays.copyOf(this.f10963i, i10);
        this.f10959e = Arrays.copyOf(this.f10959e, i10);
        for (int i11 = this.f10956b; i11 < i10; i11++) {
            this.f10960f[i11] = -1;
            this.f10959e[i11] = -1;
        }
        this.f10956b = i10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void display() {
        int i10 = this.f10964j;
        System.out.print("{ ");
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable variable = getVariable(i11);
            if (variable != null) {
                System.out.print(variable + " = " + getVariableValue(i11) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override // androidx.constraintlayout.core.b.a
    public void divideByAmount(float f10) {
        int i10 = this.f10964j;
        int i11 = this.f10965k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f10961g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f10963i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public final void e(int i10, SolverVariable solverVariable, float f10) {
        int iC = c();
        b(iC, solverVariable, f10);
        if (i10 != -1) {
            this.f10962h[iC] = i10;
            int[] iArr = this.f10963i;
            iArr[iC] = iArr[i10];
            iArr[i10] = iC;
        } else {
            this.f10962h[iC] = -1;
            if (this.f10964j > 0) {
                this.f10963i[iC] = this.f10965k;
                this.f10965k = iC;
            } else {
                this.f10963i[iC] = -1;
            }
        }
        int i11 = this.f10963i[iC];
        if (i11 != -1) {
            this.f10962h[i11] = iC;
        }
        a(solverVariable, iC);
    }

    public final void f(SolverVariable solverVariable) {
        int[] iArr;
        int i10;
        int i11 = solverVariable.f10903id;
        int i12 = i11 % this.f10957c;
        int[] iArr2 = this.f10958d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f10960f[i13] == i11) {
            int[] iArr3 = this.f10959e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f10959e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f10960f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f10960f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float get(SolverVariable solverVariable) {
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf != -1) {
            return this.f10961g[iIndexOf];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int getCurrentSize() {
        return this.f10964j;
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable getVariable(int i10) {
        int i11 = this.f10964j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f10965k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.mCache.f10925d[this.f10960f[i12]];
            }
            i12 = this.f10963i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float getVariableValue(int i10) {
        int i11 = this.f10964j;
        int i12 = this.f10965k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f10961g[i12];
            }
            i12 = this.f10963i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int indexOf(SolverVariable solverVariable) {
        if (this.f10964j != 0 && solverVariable != null) {
            int i10 = solverVariable.f10903id;
            int i11 = this.f10958d[i10 % this.f10957c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f10960f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f10959e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f10960f[i11] != i10);
            if (i11 != -1 && this.f10960f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void invert() {
        int i10 = this.f10964j;
        int i11 = this.f10965k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f10961g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f10963i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void put(SolverVariable solverVariable, float f10) {
        float f11 = f10954m;
        if (f10 > (-f11) && f10 < f11) {
            remove(solverVariable, true);
            return;
        }
        if (this.f10964j == 0) {
            b(0, solverVariable, f10);
            a(solverVariable, 0);
            this.f10965k = 0;
            return;
        }
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf != -1) {
            this.f10961g[iIndexOf] = f10;
            return;
        }
        if (this.f10964j + 1 >= this.f10956b) {
            d();
        }
        int i10 = this.f10964j;
        int i11 = this.f10965k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f10960f[i11];
            int i15 = solverVariable.f10903id;
            if (i14 == i15) {
                this.f10961g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f10963i[i11];
            if (i11 == -1) {
                break;
            }
        }
        e(i12, solverVariable, f10);
    }

    @Override // androidx.constraintlayout.core.b.a
    public float remove(SolverVariable solverVariable, boolean z10) {
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf == -1) {
            return 0.0f;
        }
        f(solverVariable);
        float f10 = this.f10961g[iIndexOf];
        if (this.f10965k == iIndexOf) {
            this.f10965k = this.f10963i[iIndexOf];
        }
        this.f10960f[iIndexOf] = -1;
        int[] iArr = this.f10962h;
        int i10 = iArr[iIndexOf];
        if (i10 != -1) {
            int[] iArr2 = this.f10963i;
            iArr2[i10] = iArr2[iIndexOf];
        }
        int i11 = this.f10963i[iIndexOf];
        if (i11 != -1) {
            iArr[i11] = iArr[iIndexOf];
        }
        this.f10964j--;
        solverVariable.usageInRowCount--;
        if (z10) {
            solverVariable.removeFromRow(this.f10966l);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int sizeInBytes() {
        return 0;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f10964j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable variable = getVariable(i11);
            if (variable != null) {
                String str2 = str + variable + " = " + getVariableValue(i11) + " ";
                int iIndexOf = indexOf(variable);
                String str3 = str2 + "[p: ";
                String str4 = (this.f10962h[iIndexOf] != -1 ? str3 + this.mCache.f10925d[this.f10960f[this.f10962h[iIndexOf]]] : str3 + "none") + ", n: ";
                str = (this.f10963i[iIndexOf] != -1 ? str4 + this.mCache.f10925d[this.f10960f[this.f10963i[iIndexOf]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.core.b.a
    public float use(b bVar, boolean z10) {
        float f10 = get(bVar.f10917a);
        remove(bVar.f10917a, z10);
        i iVar = (i) bVar.variables;
        int currentSize = iVar.getCurrentSize();
        int i10 = 0;
        int i11 = 0;
        while (i10 < currentSize) {
            int i12 = iVar.f10960f[i11];
            if (i12 != -1) {
                add(this.mCache.f10925d[i12], iVar.f10961g[i11] * f10, z10);
                i10++;
            }
            i11++;
        }
        return f10;
    }
}
