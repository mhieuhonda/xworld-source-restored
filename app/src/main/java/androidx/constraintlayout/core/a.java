package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static float f10906k = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10908b;
    protected final c mCache;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10907a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10909c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SolverVariable f10910d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10911e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f10912f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10913g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10914h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10915i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10916j = false;

    public a(b bVar, c cVar) {
        this.f10908b = bVar;
        this.mCache = cVar;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void add(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f10906k;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f10914h;
            if (i10 == -1) {
                this.f10914h = 0;
                this.f10913g[0] = f10;
                this.f10911e[0] = solverVariable.f10903id;
                this.f10912f[0] = -1;
                solverVariable.usageInRowCount++;
                solverVariable.addToRow(this.f10908b);
                this.f10907a++;
                if (this.f10916j) {
                    return;
                }
                int i11 = this.f10915i + 1;
                this.f10915i = i11;
                int[] iArr = this.f10911e;
                if (i11 >= iArr.length) {
                    this.f10916j = true;
                    this.f10915i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f10907a; i13++) {
                int i14 = this.f10911e[i10];
                int i15 = solverVariable.f10903id;
                if (i14 == i15) {
                    float[] fArr = this.f10913g;
                    float f12 = fArr[i10] + f10;
                    float f13 = f10906k;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f10914h) {
                            this.f10914h = this.f10912f[i10];
                        } else {
                            int[] iArr2 = this.f10912f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            solverVariable.removeFromRow(this.f10908b);
                        }
                        if (this.f10916j) {
                            this.f10915i = i10;
                        }
                        solverVariable.usageInRowCount--;
                        this.f10907a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f10912f[i10];
            }
            int length = this.f10915i;
            int i16 = length + 1;
            if (this.f10916j) {
                int[] iArr3 = this.f10911e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f10911e;
            if (length >= iArr4.length && this.f10907a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f10911e;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f10911e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f10909c * 2;
                this.f10909c = i18;
                this.f10916j = false;
                this.f10915i = length - 1;
                this.f10913g = Arrays.copyOf(this.f10913g, i18);
                this.f10911e = Arrays.copyOf(this.f10911e, this.f10909c);
                this.f10912f = Arrays.copyOf(this.f10912f, this.f10909c);
            }
            this.f10911e[length] = solverVariable.f10903id;
            this.f10913g[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f10912f;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f10912f[length] = this.f10914h;
                this.f10914h = length;
            }
            solverVariable.usageInRowCount++;
            solverVariable.addToRow(this.f10908b);
            this.f10907a++;
            if (!this.f10916j) {
                this.f10915i++;
            }
            int i19 = this.f10915i;
            int[] iArr8 = this.f10911e;
            if (i19 >= iArr8.length) {
                this.f10916j = true;
                this.f10915i = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void clear() {
        int i10 = this.f10914h;
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            SolverVariable solverVariable = this.mCache.f10925d[this.f10911e[i10]];
            if (solverVariable != null) {
                solverVariable.removeFromRow(this.f10908b);
            }
            i10 = this.f10912f[i10];
        }
        this.f10914h = -1;
        this.f10915i = -1;
        this.f10916j = false;
        this.f10907a = 0;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean contains(SolverVariable solverVariable) {
        int i10 = this.f10914h;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            if (this.f10911e[i10] == solverVariable.f10903id) {
                return true;
            }
            i10 = this.f10912f[i10];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void display() {
        int i10 = this.f10907a;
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
        int i10 = this.f10914h;
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            float[] fArr = this.f10913g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f10912f[i10];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float get(SolverVariable solverVariable) {
        int i10 = this.f10914h;
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            if (this.f10911e[i10] == solverVariable.f10903id) {
                return this.f10913g[i10];
            }
            i10 = this.f10912f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int getCurrentSize() {
        return this.f10907a;
    }

    public int getHead() {
        return this.f10914h;
    }

    public final int getId(int i10) {
        return this.f10911e[i10];
    }

    public final int getNextIndice(int i10) {
        return this.f10912f[i10];
    }

    public final float getValue(int i10) {
        return this.f10913g[i10];
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable getVariable(int i10) {
        int i11 = this.f10914h;
        for (int i12 = 0; i11 != -1 && i12 < this.f10907a; i12++) {
            if (i12 == i10) {
                return this.mCache.f10925d[this.f10911e[i11]];
            }
            i11 = this.f10912f[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float getVariableValue(int i10) {
        int i11 = this.f10914h;
        for (int i12 = 0; i11 != -1 && i12 < this.f10907a; i12++) {
            if (i12 == i10) {
                return this.f10913g[i11];
            }
            i11 = this.f10912f[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int indexOf(SolverVariable solverVariable) {
        int i10 = this.f10914h;
        if (i10 == -1) {
            return -1;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            if (this.f10911e[i10] == solverVariable.f10903id) {
                return i10;
            }
            i10 = this.f10912f[i10];
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void invert() {
        int i10 = this.f10914h;
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            float[] fArr = this.f10913g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f10912f[i10];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void put(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            remove(solverVariable, true);
            return;
        }
        int i10 = this.f10914h;
        if (i10 == -1) {
            this.f10914h = 0;
            this.f10913g[0] = f10;
            this.f10911e[0] = solverVariable.f10903id;
            this.f10912f[0] = -1;
            solverVariable.usageInRowCount++;
            solverVariable.addToRow(this.f10908b);
            this.f10907a++;
            if (this.f10916j) {
                return;
            }
            int i11 = this.f10915i + 1;
            this.f10915i = i11;
            int[] iArr = this.f10911e;
            if (i11 >= iArr.length) {
                this.f10916j = true;
                this.f10915i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f10907a; i13++) {
            int i14 = this.f10911e[i10];
            int i15 = solverVariable.f10903id;
            if (i14 == i15) {
                this.f10913g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f10912f[i10];
        }
        int length = this.f10915i;
        int i16 = length + 1;
        if (this.f10916j) {
            int[] iArr2 = this.f10911e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f10911e;
        if (length >= iArr3.length && this.f10907a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f10911e;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f10911e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f10909c * 2;
            this.f10909c = i18;
            this.f10916j = false;
            this.f10915i = length - 1;
            this.f10913g = Arrays.copyOf(this.f10913g, i18);
            this.f10911e = Arrays.copyOf(this.f10911e, this.f10909c);
            this.f10912f = Arrays.copyOf(this.f10912f, this.f10909c);
        }
        this.f10911e[length] = solverVariable.f10903id;
        this.f10913g[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f10912f;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f10912f[length] = this.f10914h;
            this.f10914h = length;
        }
        solverVariable.usageInRowCount++;
        solverVariable.addToRow(this.f10908b);
        int i19 = this.f10907a + 1;
        this.f10907a = i19;
        if (!this.f10916j) {
            this.f10915i++;
        }
        int[] iArr7 = this.f10911e;
        if (i19 >= iArr7.length) {
            this.f10916j = true;
        }
        if (this.f10915i >= iArr7.length) {
            this.f10916j = true;
            this.f10915i = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float remove(SolverVariable solverVariable, boolean z10) {
        if (this.f10910d == solverVariable) {
            this.f10910d = null;
        }
        int i10 = this.f10914h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f10907a) {
            if (this.f10911e[i10] == solverVariable.f10903id) {
                if (i10 == this.f10914h) {
                    this.f10914h = this.f10912f[i10];
                } else {
                    int[] iArr = this.f10912f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.removeFromRow(this.f10908b);
                }
                solverVariable.usageInRowCount--;
                this.f10907a--;
                this.f10911e[i10] = -1;
                if (this.f10916j) {
                    this.f10915i = i10;
                }
                return this.f10913g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f10912f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int sizeInBytes() {
        return (this.f10911e.length * 12) + 36;
    }

    public String toString() {
        int i10 = this.f10914h;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f10907a; i11++) {
            str = ((str + " -> ") + this.f10913g[i10] + " : ") + this.mCache.f10925d[this.f10911e[i10]];
            i10 = this.f10912f[i10];
        }
        return str;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float use(b bVar, boolean z10) {
        float f10 = get(bVar.f10917a);
        remove(bVar.f10917a, z10);
        b.a aVar = bVar.variables;
        int currentSize = aVar.getCurrentSize();
        for (int i10 = 0; i10 < currentSize; i10++) {
            SolverVariable variable = aVar.getVariable(i10);
            add(variable, aVar.get(variable) * f10, z10);
        }
        return f10;
    }
}
