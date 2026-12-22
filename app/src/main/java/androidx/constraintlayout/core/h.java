package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class h extends androidx.constraintlayout.core.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SolverVariable[] f10945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SolverVariable[] f10946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f10948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f10949k;

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f10903id - solverVariable2.f10903id;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SolverVariable f10951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f10952b;

        public b(h hVar) {
            this.f10952b = hVar;
        }

        public void add(SolverVariable solverVariable) {
            for (int i10 = 0; i10 < 9; i10++) {
                float[] fArr = this.f10951a.f10897d;
                float f10 = fArr[i10] + solverVariable.f10897d[i10];
                fArr[i10] = f10;
                if (Math.abs(f10) < 1.0E-4f) {
                    this.f10951a.f10897d[i10] = 0.0f;
                }
            }
        }

        public boolean addToGoal(SolverVariable solverVariable, float f10) {
            boolean z10 = true;
            if (!this.f10951a.inGoal) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = solverVariable.f10897d[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f10951a.f10897d[i10] = f12;
                    } else {
                        this.f10951a.f10897d[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f10951a.f10897d;
                float f13 = fArr[i11] + (solverVariable.f10897d[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f10951a.f10897d[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.q(this.f10951a);
            }
            return false;
        }

        public void init(SolverVariable solverVariable) {
            this.f10951a = solverVariable;
        }

        public final boolean isNegative() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f10951a.f10897d[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isNull() {
            for (int i10 = 0; i10 < 9; i10++) {
                if (this.f10951a.f10897d[i10] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public final boolean isSmallerThan(SolverVariable solverVariable) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = solverVariable.f10897d[i10];
                float f11 = this.f10951a.f10897d[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void reset() {
            Arrays.fill(this.f10951a.f10897d, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f10951a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f10951a.f10897d[i10] + " ";
                }
            }
            return str + "] " + this.f10951a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f10944f = 128;
        this.f10945g = new SolverVariable[128];
        this.f10946h = new SolverVariable[128];
        this.f10947i = 0;
        this.f10948j = new b(this);
        this.f10949k = cVar;
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void addError(SolverVariable solverVariable) {
        this.f10948j.init(solverVariable);
        this.f10948j.reset();
        solverVariable.f10897d[solverVariable.strength] = 1.0f;
        p(solverVariable);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void clear() {
        this.f10947i = 0;
        this.f10918b = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.constraintlayout.core.SolverVariable getPivotCandidate(androidx.constraintlayout.core.d r5, boolean[] r6) {
        /*
            r4 = this;
            r5 = -1
            r0 = 0
            r1 = r5
        L3:
            int r2 = r4.f10947i
            if (r0 >= r2) goto L32
            androidx.constraintlayout.core.SolverVariable[] r2 = r4.f10945g
            r2 = r2[r0]
            int r3 = r2.f10903id
            boolean r3 = r6[r3]
            if (r3 == 0) goto L12
            goto L2f
        L12:
            androidx.constraintlayout.core.h$b r3 = r4.f10948j
            r3.init(r2)
            if (r1 != r5) goto L22
            androidx.constraintlayout.core.h$b r2 = r4.f10948j
            boolean r2 = r2.isNegative()
            if (r2 == 0) goto L2f
            goto L2e
        L22:
            androidx.constraintlayout.core.h$b r2 = r4.f10948j
            androidx.constraintlayout.core.SolverVariable[] r3 = r4.f10945g
            r3 = r3[r1]
            boolean r2 = r2.isSmallerThan(r3)
            if (r2 == 0) goto L2f
        L2e:
            r1 = r0
        L2f:
            int r0 = r0 + 1
            goto L3
        L32:
            if (r1 != r5) goto L36
            r5 = 0
            return r5
        L36:
            androidx.constraintlayout.core.SolverVariable[] r5 = r4.f10945g
            r5 = r5[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.h.getPivotCandidate(androidx.constraintlayout.core.d, boolean[]):androidx.constraintlayout.core.SolverVariable");
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        return this.f10947i == 0;
    }

    public final void p(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f10947i + 1;
        SolverVariable[] solverVariableArr = this.f10945g;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f10945g = solverVariableArr2;
            this.f10946h = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f10945g;
        int i12 = this.f10947i;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f10947i = i13;
        if (i13 > 1 && solverVariableArr3[i12].f10903id > solverVariable.f10903id) {
            int i14 = 0;
            while (true) {
                i10 = this.f10947i;
                if (i14 >= i10) {
                    break;
                }
                this.f10946h[i14] = this.f10945g[i14];
                i14++;
            }
            Arrays.sort(this.f10946h, 0, i10, new a());
            for (int i15 = 0; i15 < this.f10947i; i15++) {
                this.f10945g[i15] = this.f10946h[i15];
            }
        }
        solverVariable.inGoal = true;
        solverVariable.addToRow(this);
    }

    public final void q(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f10947i) {
            if (this.f10945g[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f10947i;
                    if (i10 >= i11 - 1) {
                        this.f10947i = i11 - 1;
                        solverVariable.inGoal = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f10945g;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b
    public String toString() {
        String str = " goal -> (" + this.f10918b + ") : ";
        for (int i10 = 0; i10 < this.f10947i; i10++) {
            this.f10948j.init(this.f10945g[i10]);
            str = str + this.f10948j + " ";
        }
        return str;
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void updateFromRow(d dVar, androidx.constraintlayout.core.b bVar, boolean z10) {
        SolverVariable solverVariable = bVar.f10917a;
        if (solverVariable == null) {
            return;
        }
        b.a aVar = bVar.variables;
        int currentSize = aVar.getCurrentSize();
        for (int i10 = 0; i10 < currentSize; i10++) {
            SolverVariable variable = aVar.getVariable(i10);
            float variableValue = aVar.getVariableValue(i10);
            this.f10948j.init(variable);
            if (this.f10948j.addToGoal(solverVariable, variableValue)) {
                p(variable);
            }
            this.f10918b += bVar.f10918b * variableValue;
        }
        q(solverVariable);
    }
}
