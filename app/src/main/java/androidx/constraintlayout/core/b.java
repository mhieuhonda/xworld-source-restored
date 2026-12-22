package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.d;
import com.facebook.appevents.UserDataStore;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SolverVariable f10917a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10918b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10919c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f10920d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10921e = false;
    public a variables;

    public interface a {
        void add(SolverVariable solverVariable, float f10, boolean z10);

        void clear();

        boolean contains(SolverVariable solverVariable);

        void display();

        void divideByAmount(float f10);

        float get(SolverVariable solverVariable);

        int getCurrentSize();

        SolverVariable getVariable(int i10);

        float getVariableValue(int i10);

        int indexOf(SolverVariable solverVariable);

        void invert();

        void put(SolverVariable solverVariable, float f10);

        float remove(SolverVariable solverVariable, boolean z10);

        int sizeInBytes();

        float use(b bVar, boolean z10);
    }

    public b() {
    }

    public b a(SolverVariable solverVariable, int i10) {
        this.variables.put(solverVariable, i10);
        return this;
    }

    public b addError(d dVar, int i10) {
        this.variables.put(dVar.createErrorVariable(i10, "ep"), 1.0f);
        this.variables.put(dVar.createErrorVariable(i10, UserDataStore.EMAIL), -1.0f);
        return this;
    }

    public boolean b(d dVar) {
        boolean z10;
        SolverVariable solverVariableC = c(dVar);
        if (solverVariableC == null) {
            z10 = true;
        } else {
            l(solverVariableC);
            z10 = false;
        }
        if (this.variables.getCurrentSize() == 0) {
            this.f10921e = true;
        }
        return z10;
    }

    public SolverVariable c(d dVar) {
        int currentSize = this.variables.getCurrentSize();
        SolverVariable solverVariable = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        SolverVariable solverVariable2 = null;
        for (int i10 = 0; i10 < currentSize; i10++) {
            float variableValue = this.variables.getVariableValue(i10);
            SolverVariable variable = this.variables.getVariable(i10);
            if (variable.f10898e == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f10 > variableValue) {
                    boolean zJ = j(variable, dVar);
                    z10 = zJ;
                    f10 = variableValue;
                    solverVariable = variable;
                } else if (!z10 && j(variable, dVar)) {
                    f10 = variableValue;
                    solverVariable = variable;
                    z10 = true;
                }
            } else if (solverVariable == null && variableValue < 0.0f) {
                if (solverVariable2 == null || f11 > variableValue) {
                    boolean zJ2 = j(variable, dVar);
                    z11 = zJ2;
                    f11 = variableValue;
                    solverVariable2 = variable;
                } else if (!z11 && j(variable, dVar)) {
                    f11 = variableValue;
                    solverVariable2 = variable;
                    z11 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.core.d.a
    public void clear() {
        this.variables.clear();
        this.f10917a = null;
        this.f10918b = 0.0f;
    }

    public b createRowDimensionRatio(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.variables.put(solverVariable, -1.0f);
        this.variables.put(solverVariable2, 1.0f);
        this.variables.put(solverVariable3, f10);
        this.variables.put(solverVariable4, -f10);
        return this;
    }

    public b createRowEqualDimension(float f10, float f11, float f12, SolverVariable solverVariable, int i10, SolverVariable solverVariable2, int i11, SolverVariable solverVariable3, int i12, SolverVariable solverVariable4, int i13) {
        if (f11 == 0.0f || f10 == f12) {
            this.f10918b = ((-i10) - i11) + i12 + i13;
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable2, -1.0f);
            this.variables.put(solverVariable4, 1.0f);
            this.variables.put(solverVariable3, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f10918b = ((-i10) - i11) + (i12 * f13) + (i13 * f13);
        this.variables.put(solverVariable, 1.0f);
        this.variables.put(solverVariable2, -1.0f);
        this.variables.put(solverVariable4, f13);
        this.variables.put(solverVariable3, -f13);
        return this;
    }

    public b createRowEqualMatchDimensions(float f10, float f11, float f12, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f10918b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable2, -1.0f);
            this.variables.put(solverVariable4, 1.0f);
            this.variables.put(solverVariable3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.variables.put(solverVariable3, 1.0f);
            this.variables.put(solverVariable4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.variables.put(solverVariable, 1.0f);
        this.variables.put(solverVariable2, -1.0f);
        this.variables.put(solverVariable4, f13);
        this.variables.put(solverVariable3, -f13);
        return this;
    }

    public b createRowEquals(SolverVariable solverVariable, int i10) {
        if (i10 < 0) {
            this.f10918b = i10 * (-1);
            this.variables.put(solverVariable, 1.0f);
            return this;
        }
        this.f10918b = i10;
        this.variables.put(solverVariable, -1.0f);
        return this;
    }

    public b createRowGreaterThan(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f10918b = i10;
        }
        if (z10) {
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable2, -1.0f);
            this.variables.put(solverVariable3, -1.0f);
            return this;
        }
        this.variables.put(solverVariable, -1.0f);
        this.variables.put(solverVariable2, 1.0f);
        this.variables.put(solverVariable3, 1.0f);
        return this;
    }

    public b createRowLowerThan(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f10918b = i10;
        }
        if (z10) {
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable2, -1.0f);
            this.variables.put(solverVariable3, 1.0f);
            return this;
        }
        this.variables.put(solverVariable, -1.0f);
        this.variables.put(solverVariable2, 1.0f);
        this.variables.put(solverVariable3, -1.0f);
        return this;
    }

    public b createRowWithAngle(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.variables.put(solverVariable3, 0.5f);
        this.variables.put(solverVariable4, 0.5f);
        this.variables.put(solverVariable, -0.5f);
        this.variables.put(solverVariable2, -0.5f);
        this.f10918b = -f10;
        return this;
    }

    public b d(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11) {
        if (solverVariable2 == solverVariable3) {
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable4, 1.0f);
            this.variables.put(solverVariable2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.variables.put(solverVariable, 1.0f);
            this.variables.put(solverVariable2, -1.0f);
            this.variables.put(solverVariable3, -1.0f);
            this.variables.put(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f10918b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.variables.put(solverVariable, -1.0f);
                this.variables.put(solverVariable2, 1.0f);
                this.f10918b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.variables.put(solverVariable4, -1.0f);
                this.variables.put(solverVariable3, 1.0f);
                this.f10918b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.variables.put(solverVariable, f11 * 1.0f);
            this.variables.put(solverVariable2, f11 * (-1.0f));
            this.variables.put(solverVariable3, (-1.0f) * f10);
            this.variables.put(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f10918b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    public b e(SolverVariable solverVariable, int i10) {
        this.f10917a = solverVariable;
        float f10 = i10;
        solverVariable.computedValue = f10;
        this.f10918b = f10;
        this.f10921e = true;
        return this;
    }

    public b f(SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        this.variables.put(solverVariable, -1.0f);
        this.variables.put(solverVariable2, f10);
        return this;
    }

    public void g() {
        float f10 = this.f10918b;
        if (f10 < 0.0f) {
            this.f10918b = f10 * (-1.0f);
            this.variables.invert();
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable getKey() {
        return this.f10917a;
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable getPivotCandidate(d dVar, boolean[] zArr) {
        return k(zArr, null);
    }

    public boolean h() {
        SolverVariable solverVariable = this.f10917a;
        if (solverVariable != null) {
            return solverVariable.f10898e == SolverVariable.Type.UNRESTRICTED || this.f10918b >= 0.0f;
        }
        return false;
    }

    public boolean i(SolverVariable solverVariable) {
        return this.variables.contains(solverVariable);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void initFromRow(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f10917a = null;
            this.variables.clear();
            for (int i10 = 0; i10 < bVar.variables.getCurrentSize(); i10++) {
                this.variables.add(bVar.variables.getVariable(i10), bVar.variables.getVariableValue(i10), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        return this.f10917a == null && this.f10918b == 0.0f && this.variables.getCurrentSize() == 0;
    }

    public final boolean j(SolverVariable solverVariable, d dVar) {
        return solverVariable.usageInRowCount <= 1;
    }

    public final SolverVariable k(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int currentSize = this.variables.getCurrentSize();
        SolverVariable solverVariable2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < currentSize; i10++) {
            float variableValue = this.variables.getVariableValue(i10);
            if (variableValue < 0.0f) {
                SolverVariable variable = this.variables.getVariable(i10);
                if ((zArr == null || !zArr[variable.f10903id]) && variable != solverVariable && (((type = variable.f10898e) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && variableValue < f10)) {
                    f10 = variableValue;
                    solverVariable2 = variable;
                }
            }
        }
        return solverVariable2;
    }

    public void l(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f10917a;
        if (solverVariable2 != null) {
            this.variables.put(solverVariable2, -1.0f);
            this.f10917a.f10895b = -1;
            this.f10917a = null;
        }
        float fRemove = this.variables.remove(solverVariable, true) * (-1.0f);
        this.f10917a = solverVariable;
        if (fRemove == 1.0f) {
            return;
        }
        this.f10918b /= fRemove;
        this.variables.divideByAmount(fRemove);
    }

    public int m() {
        return (this.f10917a != null ? 4 : 0) + 8 + this.variables.sizeInBytes();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String n() {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.n():java.lang.String");
    }

    public SolverVariable pickPivot(SolverVariable solverVariable) {
        return k(null, solverVariable);
    }

    public void reset() {
        this.f10917a = null;
        this.variables.clear();
        this.f10918b = 0.0f;
        this.f10921e = false;
    }

    public String toString() {
        return n();
    }

    @Override // androidx.constraintlayout.core.d.a
    public void updateFromFinalVariable(d dVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable == null || !solverVariable.isFinalValue) {
            return;
        }
        this.f10918b += solverVariable.computedValue * this.variables.get(solverVariable);
        this.variables.remove(solverVariable, z10);
        if (z10) {
            solverVariable.removeFromRow(this);
        }
        if (d.SIMPLIFY_SYNONYMS && this.variables.getCurrentSize() == 0) {
            this.f10921e = true;
            dVar.hasSimpleDefinition = true;
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public void updateFromRow(d dVar, b bVar, boolean z10) {
        this.f10918b += bVar.f10918b * this.variables.use(bVar, z10);
        if (z10) {
            bVar.f10917a.removeFromRow(this);
        }
        if (d.SIMPLIFY_SYNONYMS && this.f10917a != null && this.variables.getCurrentSize() == 0) {
            this.f10921e = true;
            dVar.hasSimpleDefinition = true;
        }
    }

    public void updateFromSynonymVariable(d dVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable == null || !solverVariable.f10901h) {
            return;
        }
        float f10 = this.variables.get(solverVariable);
        this.f10918b += solverVariable.f10904j * f10;
        this.variables.remove(solverVariable, z10);
        if (z10) {
            solverVariable.removeFromRow(this);
        }
        this.variables.add(dVar.f10937k.f10925d[solverVariable.f10902i], f10, z10);
        if (d.SIMPLIFY_SYNONYMS && this.variables.getCurrentSize() == 0) {
            this.f10921e = true;
            dVar.hasSimpleDefinition = true;
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public void updateFromSystem(d dVar) {
        if (dVar.f10932f.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int currentSize = this.variables.getCurrentSize();
            for (int i10 = 0; i10 < currentSize; i10++) {
                SolverVariable variable = this.variables.getVariable(i10);
                if (variable.f10895b != -1 || variable.isFinalValue || variable.f10901h) {
                    this.f10920d.add(variable);
                }
            }
            int size = this.f10920d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    SolverVariable solverVariable = (SolverVariable) this.f10920d.get(i11);
                    if (solverVariable.isFinalValue) {
                        updateFromFinalVariable(dVar, solverVariable, true);
                    } else if (solverVariable.f10901h) {
                        updateFromSynonymVariable(dVar, solverVariable, true);
                    } else {
                        updateFromRow(dVar, dVar.f10932f[solverVariable.f10895b], true);
                    }
                }
                this.f10920d.clear();
            } else {
                z10 = true;
            }
        }
        if (d.SIMPLIFY_SYNONYMS && this.f10917a != null && this.variables.getCurrentSize() == 0) {
            this.f10921e = true;
            dVar.hasSimpleDefinition = true;
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public void addError(SolverVariable solverVariable) {
        int i10 = solverVariable.strength;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.variables.put(solverVariable, f10);
    }

    public b createRowEquals(SolverVariable solverVariable, SolverVariable solverVariable2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f10918b = i10;
        }
        if (!z10) {
            this.variables.put(solverVariable, -1.0f);
            this.variables.put(solverVariable2, 1.0f);
            return this;
        }
        this.variables.put(solverVariable, 1.0f);
        this.variables.put(solverVariable2, -1.0f);
        return this;
    }

    public b(c cVar) {
        this.variables = new androidx.constraintlayout.core.a(this, cVar);
    }

    public b createRowGreaterThan(SolverVariable solverVariable, int i10, SolverVariable solverVariable2) {
        this.f10918b = i10;
        this.variables.put(solverVariable, -1.0f);
        return this;
    }
}
