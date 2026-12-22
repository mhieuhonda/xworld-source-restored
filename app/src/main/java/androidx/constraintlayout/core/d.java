package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static long ARRAY_ROW_CREATION = 0;
    public static final boolean DEBUG = false;
    public static final boolean FULL_DEBUG = false;
    public static final boolean MEASURE = false;
    public static long OPTIMIZED_ARRAY_ROW_CREATION = 0;
    public static boolean OPTIMIZED_ENGINE = false;
    public static boolean SIMPLIFY_SYNONYMS = true;
    public static boolean SKIP_COLUMNS = true;
    public static boolean USE_BASIC_SYNONYMS = true;
    public static boolean USE_DEPENDENCY_ORDERING = false;
    public static boolean USE_SYNONYMS = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f10926o = 1000;
    public static e sMetrics;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f10929c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.constraintlayout.core.b[] f10932f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f10937k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f10940n;
    public boolean hasSimpleDefinition = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10927a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f10928b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10930d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10931e = 32;
    public boolean graphOptimizer = false;
    public boolean newgraphOptimizer = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f10933g = new boolean[32];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10934h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10935i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10936j = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SolverVariable[] f10938l = new SolverVariable[f10926o];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10939m = 0;

    public interface a {
        void addError(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        SolverVariable getPivotCandidate(d dVar, boolean[] zArr);

        void initFromRow(a aVar);

        boolean isEmpty();

        void updateFromFinalVariable(d dVar, SolverVariable solverVariable, boolean z10);

        void updateFromRow(d dVar, androidx.constraintlayout.core.b bVar, boolean z10);

        void updateFromSystem(d dVar);
    }

    public class b extends androidx.constraintlayout.core.b {
        public b(c cVar) {
            this.variables = new i(this, cVar);
        }
    }

    public d() {
        this.f10932f = null;
        this.f10932f = new androidx.constraintlayout.core.b[32];
        j();
        c cVar = new c();
        this.f10937k = cVar;
        this.f10929c = new h(cVar);
        if (OPTIMIZED_ENGINE) {
            this.f10940n = new b(cVar);
        } else {
            this.f10940n = new androidx.constraintlayout.core.b(cVar);
        }
    }

    public static androidx.constraintlayout.core.b createRowDimensionPercent(d dVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        return dVar.createRow().f(solverVariable, solverVariable2, f10);
    }

    public static e getMetrics() {
        return sMetrics;
    }

    public final SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f10937k.f10924c.acquire();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.setType(type, str);
        } else {
            solverVariable.reset();
            solverVariable.setType(type, str);
        }
        int i10 = this.f10939m;
        int i11 = f10926o;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f10926o = i12;
            this.f10938l = (SolverVariable[]) Arrays.copyOf(this.f10938l, i12);
        }
        SolverVariable[] solverVariableArr = this.f10938l;
        int i13 = this.f10939m;
        this.f10939m = i13 + 1;
        solverVariableArr[i13] = solverVariable;
        return solverVariable;
    }

    public void addCenterPoint(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f10, int i10) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable solverVariableCreateObjectVariable = createObjectVariable(constraintWidget.getAnchor(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable solverVariableCreateObjectVariable2 = createObjectVariable(constraintWidget.getAnchor(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable solverVariableCreateObjectVariable3 = createObjectVariable(constraintWidget.getAnchor(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable solverVariableCreateObjectVariable4 = createObjectVariable(constraintWidget.getAnchor(type4));
        SolverVariable solverVariableCreateObjectVariable5 = createObjectVariable(constraintWidget2.getAnchor(type));
        SolverVariable solverVariableCreateObjectVariable6 = createObjectVariable(constraintWidget2.getAnchor(type2));
        SolverVariable solverVariableCreateObjectVariable7 = createObjectVariable(constraintWidget2.getAnchor(type3));
        SolverVariable solverVariableCreateObjectVariable8 = createObjectVariable(constraintWidget2.getAnchor(type4));
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        double d10 = f10;
        double d11 = i10;
        bVarCreateRow.createRowWithAngle(solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable8, (float) (Math.sin(d10) * d11));
        addConstraint(bVarCreateRow);
        androidx.constraintlayout.core.b bVarCreateRow2 = createRow();
        bVarCreateRow2.createRowWithAngle(solverVariableCreateObjectVariable, solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, solverVariableCreateObjectVariable7, (float) (Math.cos(d10) * d11));
        addConstraint(bVarCreateRow2);
    }

    public void addCentering(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        bVarCreateRow.d(solverVariable, solverVariable2, i10, f10, solverVariable3, solverVariable4, i11);
        if (i12 != 8) {
            bVarCreateRow.addError(this, i12);
        }
        addConstraint(bVarCreateRow);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addConstraint(androidx.constraintlayout.core.b r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L4
            goto La8
        L4:
            androidx.constraintlayout.core.e r0 = androidx.constraintlayout.core.d.sMetrics
            r1 = 1
            if (r0 == 0) goto L18
            long r3 = r0.constraints
            long r3 = r3 + r1
            r0.constraints = r3
            boolean r3 = r8.f10921e
            if (r3 == 0) goto L18
            long r3 = r0.simpleconstraints
            long r3 = r3 + r1
            r0.simpleconstraints = r3
        L18:
            int r0 = r7.f10935i
            r3 = 1
            int r0 = r0 + r3
            int r4 = r7.f10936j
            if (r0 >= r4) goto L27
            int r0 = r7.f10934h
            int r0 = r0 + r3
            int r4 = r7.f10931e
            if (r0 < r4) goto L2a
        L27:
            r7.g()
        L2a:
            boolean r0 = r8.f10921e
            r4 = 0
            if (r0 != 0) goto La3
            r8.updateFromSystem(r7)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L3a
            goto La8
        L3a:
            r8.g()
            boolean r0 = r8.b(r7)
            if (r0 == 0) goto L9a
            androidx.constraintlayout.core.SolverVariable r0 = r7.createExtraVariable()
            r8.f10917a = r0
            int r5 = r7.f10935i
            r7.b(r8)
            int r6 = r7.f10935i
            int r5 = r5 + r3
            if (r6 != r5) goto L9a
            androidx.constraintlayout.core.d$a r4 = r7.f10940n
            r4.initFromRow(r8)
            androidx.constraintlayout.core.d$a r4 = r7.f10940n
            r7.i(r4, r3)
            int r4 = r0.f10895b
            r5 = -1
            if (r4 != r5) goto L9b
            androidx.constraintlayout.core.SolverVariable r4 = r8.f10917a
            if (r4 != r0) goto L78
            androidx.constraintlayout.core.SolverVariable r0 = r8.pickPivot(r0)
            if (r0 == 0) goto L78
            androidx.constraintlayout.core.e r4 = androidx.constraintlayout.core.d.sMetrics
            if (r4 == 0) goto L75
            long r5 = r4.pivots
            long r5 = r5 + r1
            r4.pivots = r5
        L75:
            r8.l(r0)
        L78:
            boolean r0 = r8.f10921e
            if (r0 != 0) goto L81
            androidx.constraintlayout.core.SolverVariable r0 = r8.f10917a
            r0.updateReferencesWithNewDefinition(r7, r8)
        L81:
            boolean r0 = androidx.constraintlayout.core.d.OPTIMIZED_ENGINE
            if (r0 == 0) goto L8d
            androidx.constraintlayout.core.c r0 = r7.f10937k
            androidx.constraintlayout.core.f r0 = r0.f10922a
            r0.release(r8)
            goto L94
        L8d:
            androidx.constraintlayout.core.c r0 = r7.f10937k
            androidx.constraintlayout.core.f r0 = r0.f10923b
            r0.release(r8)
        L94:
            int r0 = r7.f10935i
            int r0 = r0 - r3
            r7.f10935i = r0
            goto L9b
        L9a:
            r3 = r4
        L9b:
            boolean r0 = r8.h()
            if (r0 != 0) goto La2
            goto La8
        La2:
            r4 = r3
        La3:
            if (r4 != 0) goto La8
            r7.b(r8)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.d.addConstraint(androidx.constraintlayout.core.b):void");
    }

    public androidx.constraintlayout.core.b addEquality(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        if (USE_BASIC_SYNONYMS && i11 == 8 && solverVariable2.isFinalValue && solverVariable.f10895b == -1) {
            solverVariable.setFinalValue(this, solverVariable2.computedValue + i10);
            return null;
        }
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        bVarCreateRow.createRowEquals(solverVariable, solverVariable2, i10);
        if (i11 != 8) {
            bVarCreateRow.addError(this, i11);
        }
        addConstraint(bVarCreateRow);
        return bVarCreateRow;
    }

    public void addGreaterBarrier(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        SolverVariable solverVariableCreateSlackVariable = createSlackVariable();
        solverVariableCreateSlackVariable.strength = 0;
        bVarCreateRow.createRowGreaterThan(solverVariable, solverVariable2, solverVariableCreateSlackVariable, i10);
        addConstraint(bVarCreateRow);
    }

    public void addGreaterThan(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        SolverVariable solverVariableCreateSlackVariable = createSlackVariable();
        solverVariableCreateSlackVariable.strength = 0;
        bVarCreateRow.createRowGreaterThan(solverVariable, solverVariable2, solverVariableCreateSlackVariable, i10);
        if (i11 != 8) {
            c(bVarCreateRow, (int) (bVarCreateRow.variables.get(solverVariableCreateSlackVariable) * (-1.0f)), i11);
        }
        addConstraint(bVarCreateRow);
    }

    public void addLowerBarrier(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        SolverVariable solverVariableCreateSlackVariable = createSlackVariable();
        solverVariableCreateSlackVariable.strength = 0;
        bVarCreateRow.createRowLowerThan(solverVariable, solverVariable2, solverVariableCreateSlackVariable, i10);
        addConstraint(bVarCreateRow);
    }

    public void addLowerThan(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        SolverVariable solverVariableCreateSlackVariable = createSlackVariable();
        solverVariableCreateSlackVariable.strength = 0;
        bVarCreateRow.createRowLowerThan(solverVariable, solverVariable2, solverVariableCreateSlackVariable, i10);
        if (i11 != 8) {
            c(bVarCreateRow, (int) (bVarCreateRow.variables.get(solverVariableCreateSlackVariable) * (-1.0f)), i11);
        }
        addConstraint(bVarCreateRow);
    }

    public void addRatio(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10, int i10) {
        androidx.constraintlayout.core.b bVarCreateRow = createRow();
        bVarCreateRow.createRowDimensionRatio(solverVariable, solverVariable2, solverVariable3, solverVariable4, f10);
        if (i10 != 8) {
            bVarCreateRow.addError(this, i10);
        }
        addConstraint(bVarCreateRow);
    }

    public void addSynonym(SolverVariable solverVariable, SolverVariable solverVariable2, int i10) {
        if (solverVariable.f10895b != -1 || i10 != 0) {
            addEquality(solverVariable, solverVariable2, i10, 8);
            return;
        }
        if (solverVariable2.f10901h) {
            solverVariable2 = this.f10937k.f10925d[solverVariable2.f10902i];
        }
        if (solverVariable.f10901h) {
            SolverVariable solverVariable3 = this.f10937k.f10925d[solverVariable.f10902i];
        } else {
            solverVariable.setSynonym(this, solverVariable2, 0.0f);
        }
    }

    public final void b(androidx.constraintlayout.core.b bVar) {
        int i10;
        if (SIMPLIFY_SYNONYMS && bVar.f10921e) {
            bVar.f10917a.setFinalValue(this, bVar.f10918b);
        } else {
            androidx.constraintlayout.core.b[] bVarArr = this.f10932f;
            int i11 = this.f10935i;
            bVarArr[i11] = bVar;
            SolverVariable solverVariable = bVar.f10917a;
            solverVariable.f10895b = i11;
            this.f10935i = i11 + 1;
            solverVariable.updateReferencesWithNewDefinition(this, bVar);
        }
        if (SIMPLIFY_SYNONYMS && this.hasSimpleDefinition) {
            int i12 = 0;
            while (i12 < this.f10935i) {
                if (this.f10932f[i12] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.core.b bVar2 = this.f10932f[i12];
                if (bVar2 != null && bVar2.f10921e) {
                    bVar2.f10917a.setFinalValue(this, bVar2.f10918b);
                    if (OPTIMIZED_ENGINE) {
                        this.f10937k.f10922a.release(bVar2);
                    } else {
                        this.f10937k.f10923b.release(bVar2);
                    }
                    this.f10932f[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f10935i;
                        if (i13 >= i10) {
                            break;
                        }
                        androidx.constraintlayout.core.b[] bVarArr2 = this.f10932f;
                        int i15 = i13 - 1;
                        androidx.constraintlayout.core.b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        SolverVariable solverVariable2 = bVar3.f10917a;
                        if (solverVariable2.f10895b == i13) {
                            solverVariable2.f10895b = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f10932f[i14] = null;
                    }
                    this.f10935i = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.hasSimpleDefinition = false;
        }
    }

    public void c(androidx.constraintlayout.core.b bVar, int i10, int i11) {
        bVar.a(createErrorVariable(i11, null), i10);
    }

    public SolverVariable createErrorVariable(int i10, String str) {
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.errors++;
        }
        if (this.f10934h + 1 >= this.f10931e) {
            g();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.ERROR, str);
        int i11 = this.f10927a + 1;
        this.f10927a = i11;
        this.f10934h++;
        solverVariableA.f10903id = i11;
        solverVariableA.strength = i10;
        this.f10937k.f10925d[i11] = solverVariableA;
        this.f10929c.addError(solverVariableA);
        return solverVariableA;
    }

    public SolverVariable createExtraVariable() {
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.extravariables++;
        }
        if (this.f10934h + 1 >= this.f10931e) {
            g();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f10927a + 1;
        this.f10927a = i10;
        this.f10934h++;
        solverVariableA.f10903id = i10;
        this.f10937k.f10925d[i10] = solverVariableA;
        return solverVariableA;
    }

    public SolverVariable createObjectVariable(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f10934h + 1 >= this.f10931e) {
            g();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.getSolverVariable();
            if (solverVariable == null) {
                constraintAnchor.resetSolverVariable(this.f10937k);
                solverVariable = constraintAnchor.getSolverVariable();
            }
            int i10 = solverVariable.f10903id;
            if (i10 != -1 && i10 <= this.f10927a && this.f10937k.f10925d[i10] != null) {
                return solverVariable;
            }
            if (i10 != -1) {
                solverVariable.reset();
            }
            int i11 = this.f10927a + 1;
            this.f10927a = i11;
            this.f10934h++;
            solverVariable.f10903id = i11;
            solverVariable.f10898e = SolverVariable.Type.UNRESTRICTED;
            this.f10937k.f10925d[i11] = solverVariable;
        }
        return solverVariable;
    }

    public androidx.constraintlayout.core.b createRow() {
        androidx.constraintlayout.core.b bVar;
        if (OPTIMIZED_ENGINE) {
            bVar = (androidx.constraintlayout.core.b) this.f10937k.f10922a.acquire();
            if (bVar == null) {
                bVar = new b(this.f10937k);
                OPTIMIZED_ARRAY_ROW_CREATION++;
            } else {
                bVar.reset();
            }
        } else {
            bVar = (androidx.constraintlayout.core.b) this.f10937k.f10923b.acquire();
            if (bVar == null) {
                bVar = new androidx.constraintlayout.core.b(this.f10937k);
                ARRAY_ROW_CREATION++;
            } else {
                bVar.reset();
            }
        }
        SolverVariable.a();
        return bVar;
    }

    public SolverVariable createSlackVariable() {
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.slackvariables++;
        }
        if (this.f10934h + 1 >= this.f10931e) {
            g();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f10927a + 1;
        this.f10927a = i10;
        this.f10934h++;
        solverVariableA.f10903id = i10;
        this.f10937k.f10925d[i10] = solverVariableA;
        return solverVariableA;
    }

    public final void d() {
        for (int i10 = 0; i10 < this.f10935i; i10++) {
            androidx.constraintlayout.core.b bVar = this.f10932f[i10];
            bVar.f10917a.computedValue = bVar.f10918b;
        }
    }

    public void displayReadableRows() {
        e();
        String str = " num vars " + this.f10927a + he.f.LINE_SEPARATOR_UNIX;
        for (int i10 = 0; i10 < this.f10927a + 1; i10++) {
            SolverVariable solverVariable = this.f10937k.f10925d[i10];
            if (solverVariable != null && solverVariable.isFinalValue) {
                str = str + " $[" + i10 + "] => " + solverVariable + " = " + solverVariable.computedValue + he.f.LINE_SEPARATOR_UNIX;
            }
        }
        String str2 = str + he.f.LINE_SEPARATOR_UNIX;
        for (int i11 = 0; i11 < this.f10927a + 1; i11++) {
            SolverVariable[] solverVariableArr = this.f10937k.f10925d;
            SolverVariable solverVariable2 = solverVariableArr[i11];
            if (solverVariable2 != null && solverVariable2.f10901h) {
                str2 = str2 + " ~[" + i11 + "] => " + solverVariable2 + " = " + solverVariableArr[solverVariable2.f10902i] + " + " + solverVariable2.f10904j + he.f.LINE_SEPARATOR_UNIX;
            }
        }
        String str3 = str2 + "\n\n #  ";
        for (int i12 = 0; i12 < this.f10935i; i12++) {
            str3 = (str3 + this.f10932f[i12].n()) + "\n #  ";
        }
        if (this.f10929c != null) {
            str3 = str3 + "Goal: " + this.f10929c + he.f.LINE_SEPARATOR_UNIX;
        }
        System.out.println(str3);
    }

    public void displayVariablesReadableRows() {
        e();
        String str = "";
        for (int i10 = 0; i10 < this.f10935i; i10++) {
            if (this.f10932f[i10].f10917a.f10898e == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.f10932f[i10].n()) + he.f.LINE_SEPARATOR_UNIX;
            }
        }
        System.out.println(str + this.f10929c + he.f.LINE_SEPARATOR_UNIX);
    }

    public final void e() {
        System.out.println("Display Rows (" + this.f10935i + "x" + this.f10934h + ")\n");
    }

    public final int f(a aVar) {
        float f10;
        long j10;
        for (int i10 = 0; i10 < this.f10935i; i10++) {
            androidx.constraintlayout.core.b bVar = this.f10932f[i10];
            if (bVar.f10917a.f10898e != SolverVariable.Type.UNRESTRICTED) {
                float f11 = 0.0f;
                if (bVar.f10918b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        e eVar = sMetrics;
                        long j11 = 1;
                        if (eVar != null) {
                            eVar.bfs++;
                        }
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f10935i) {
                                break;
                            }
                            androidx.constraintlayout.core.b bVar2 = this.f10932f[i12];
                            if (bVar2.f10917a.f10898e == SolverVariable.Type.UNRESTRICTED || bVar2.f10921e || bVar2.f10918b >= f11) {
                                f10 = f11;
                                j10 = j11;
                            } else if (SKIP_COLUMNS) {
                                int currentSize = bVar2.variables.getCurrentSize();
                                int i16 = 0;
                                while (i16 < currentSize) {
                                    float f13 = f11;
                                    SolverVariable variable = bVar2.variables.getVariable(i16);
                                    long j12 = j11;
                                    float f14 = bVar2.variables.get(variable);
                                    if (f14 > f13) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f15 = variable.f10896c[i17] / f14;
                                            if ((f15 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = variable.f10903id;
                                                i13 = i12;
                                                f12 = f15;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f13;
                                    j11 = j12;
                                }
                                f10 = f11;
                                j10 = j11;
                            } else {
                                f10 = f11;
                                j10 = j11;
                                for (int i18 = 1; i18 < this.f10934h; i18++) {
                                    SolverVariable solverVariable = this.f10937k.f10925d[i18];
                                    float f16 = bVar2.variables.get(solverVariable);
                                    if (f16 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f17 = solverVariable.f10896c[i19] / f16;
                                            if ((f17 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                f12 = f17;
                                                i13 = i12;
                                                i14 = i18;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                            j11 = j10;
                        }
                        float f18 = f11;
                        long j13 = j11;
                        if (i13 != -1) {
                            androidx.constraintlayout.core.b bVar3 = this.f10932f[i13];
                            bVar3.f10917a.f10895b = -1;
                            e eVar2 = sMetrics;
                            if (eVar2 != null) {
                                eVar2.pivots += j13;
                            }
                            bVar3.l(this.f10937k.f10925d[i14]);
                            SolverVariable solverVariable2 = bVar3.f10917a;
                            solverVariable2.f10895b = i13;
                            solverVariable2.updateReferencesWithNewDefinition(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f10934h / 2) {
                            z10 = true;
                        }
                        f11 = f18;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    public void fillMetrics(e eVar) {
        sMetrics = eVar;
    }

    public final void g() {
        int i10 = this.f10930d * 2;
        this.f10930d = i10;
        this.f10932f = (androidx.constraintlayout.core.b[]) Arrays.copyOf(this.f10932f, i10);
        c cVar = this.f10937k;
        cVar.f10925d = (SolverVariable[]) Arrays.copyOf(cVar.f10925d, this.f10930d);
        int i11 = this.f10930d;
        this.f10933g = new boolean[i11];
        this.f10931e = i11;
        this.f10936j = i11;
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.tableSizeIncrease++;
            eVar.maxTableSize = Math.max(eVar.maxTableSize, i11);
            e eVar2 = sMetrics;
            eVar2.lastTableSize = eVar2.maxTableSize;
        }
    }

    public c getCache() {
        return this.f10937k;
    }

    public int getMemoryUsed() {
        int iM = 0;
        for (int i10 = 0; i10 < this.f10935i; i10++) {
            androidx.constraintlayout.core.b bVar = this.f10932f[i10];
            if (bVar != null) {
                iM += bVar.m();
            }
        }
        return iM;
    }

    public int getNumEquations() {
        return this.f10935i;
    }

    public int getNumVariables() {
        return this.f10927a;
    }

    public int getObjectVariableValue(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).getSolverVariable();
        if (solverVariable != null) {
            return (int) (solverVariable.computedValue + 0.5f);
        }
        return 0;
    }

    public void h(a aVar) {
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.minimizeGoal++;
            eVar.maxVariables = Math.max(eVar.maxVariables, this.f10934h);
            e eVar2 = sMetrics;
            eVar2.maxRows = Math.max(eVar2.maxRows, this.f10935i);
        }
        f(aVar);
        i(aVar, false);
        d();
    }

    public final int i(a aVar, boolean z10) {
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.optimize++;
        }
        for (int i10 = 0; i10 < this.f10934h; i10++) {
            this.f10933g[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            e eVar2 = sMetrics;
            if (eVar2 != null) {
                eVar2.iterations++;
            }
            i11++;
            if (i11 < this.f10934h * 2) {
                if (aVar.getKey() != null) {
                    this.f10933g[aVar.getKey().f10903id] = true;
                }
                SolverVariable pivotCandidate = aVar.getPivotCandidate(this, this.f10933g);
                if (pivotCandidate != null) {
                    boolean[] zArr = this.f10933g;
                    int i12 = pivotCandidate.f10903id;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (pivotCandidate != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f10935i; i14++) {
                        androidx.constraintlayout.core.b bVar = this.f10932f[i14];
                        if (bVar.f10917a.f10898e != SolverVariable.Type.UNRESTRICTED && !bVar.f10921e && bVar.i(pivotCandidate)) {
                            float f11 = bVar.variables.get(pivotCandidate);
                            if (f11 < 0.0f) {
                                float f12 = (-bVar.f10918b) / f11;
                                if (f12 < f10) {
                                    i13 = i14;
                                    f10 = f12;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        androidx.constraintlayout.core.b bVar2 = this.f10932f[i13];
                        bVar2.f10917a.f10895b = -1;
                        e eVar3 = sMetrics;
                        if (eVar3 != null) {
                            eVar3.pivots++;
                        }
                        bVar2.l(pivotCandidate);
                        SolverVariable solverVariable = bVar2.f10917a;
                        solverVariable.f10895b = i13;
                        solverVariable.updateReferencesWithNewDefinition(this, bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    public final void j() {
        int i10 = 0;
        if (OPTIMIZED_ENGINE) {
            while (i10 < this.f10935i) {
                androidx.constraintlayout.core.b bVar = this.f10932f[i10];
                if (bVar != null) {
                    this.f10937k.f10922a.release(bVar);
                }
                this.f10932f[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f10935i) {
            androidx.constraintlayout.core.b bVar2 = this.f10932f[i10];
            if (bVar2 != null) {
                this.f10937k.f10923b.release(bVar2);
            }
            this.f10932f[i10] = null;
            i10++;
        }
    }

    public void minimize() throws Exception {
        e eVar = sMetrics;
        if (eVar != null) {
            eVar.minimize++;
        }
        if (this.f10929c.isEmpty()) {
            d();
            return;
        }
        if (!this.graphOptimizer && !this.newgraphOptimizer) {
            h(this.f10929c);
            return;
        }
        e eVar2 = sMetrics;
        if (eVar2 != null) {
            eVar2.graphOptimizer++;
        }
        for (int i10 = 0; i10 < this.f10935i; i10++) {
            if (!this.f10932f[i10].f10921e) {
                h(this.f10929c);
                return;
            }
        }
        e eVar3 = sMetrics;
        if (eVar3 != null) {
            eVar3.fullySolved++;
        }
        d();
    }

    public void removeRow(androidx.constraintlayout.core.b bVar) {
        SolverVariable solverVariable;
        int i10;
        if (!bVar.f10921e || (solverVariable = bVar.f10917a) == null) {
            return;
        }
        int i11 = solverVariable.f10895b;
        if (i11 != -1) {
            while (true) {
                i10 = this.f10935i;
                if (i11 >= i10 - 1) {
                    break;
                }
                androidx.constraintlayout.core.b[] bVarArr = this.f10932f;
                int i12 = i11 + 1;
                androidx.constraintlayout.core.b bVar2 = bVarArr[i12];
                SolverVariable solverVariable2 = bVar2.f10917a;
                if (solverVariable2.f10895b == i12) {
                    solverVariable2.f10895b = i11;
                }
                bVarArr[i11] = bVar2;
                i11 = i12;
            }
            this.f10935i = i10 - 1;
        }
        SolverVariable solverVariable3 = bVar.f10917a;
        if (!solverVariable3.isFinalValue) {
            solverVariable3.setFinalValue(this, bVar.f10918b);
        }
        if (OPTIMIZED_ENGINE) {
            this.f10937k.f10922a.release(bVar);
        } else {
            this.f10937k.f10923b.release(bVar);
        }
    }

    public void reset() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f10937k;
            SolverVariable[] solverVariableArr = cVar.f10925d;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.reset();
            }
            i10++;
        }
        cVar.f10924c.releaseAll(this.f10938l, this.f10939m);
        this.f10939m = 0;
        Arrays.fill(this.f10937k.f10925d, (Object) null);
        HashMap map = this.f10928b;
        if (map != null) {
            map.clear();
        }
        this.f10927a = 0;
        this.f10929c.clear();
        this.f10934h = 1;
        for (int i11 = 0; i11 < this.f10935i; i11++) {
            androidx.constraintlayout.core.b bVar = this.f10932f[i11];
            if (bVar != null) {
                bVar.f10919c = false;
            }
        }
        j();
        this.f10935i = 0;
        if (OPTIMIZED_ENGINE) {
            this.f10940n = new b(this.f10937k);
        } else {
            this.f10940n = new androidx.constraintlayout.core.b(this.f10937k);
        }
    }

    public void addEquality(SolverVariable solverVariable, int i10) {
        if (USE_BASIC_SYNONYMS && solverVariable.f10895b == -1) {
            float f10 = i10;
            solverVariable.setFinalValue(this, f10);
            for (int i11 = 0; i11 < this.f10927a + 1; i11++) {
                SolverVariable solverVariable2 = this.f10937k.f10925d[i11];
                if (solverVariable2 != null && solverVariable2.f10901h && solverVariable2.f10902i == solverVariable.f10903id) {
                    solverVariable2.setFinalValue(this, solverVariable2.f10904j + f10);
                }
            }
            return;
        }
        int i12 = solverVariable.f10895b;
        if (i12 != -1) {
            androidx.constraintlayout.core.b bVar = this.f10932f[i12];
            if (bVar.f10921e) {
                bVar.f10918b = i10;
                return;
            }
            if (bVar.variables.getCurrentSize() == 0) {
                bVar.f10921e = true;
                bVar.f10918b = i10;
                return;
            } else {
                androidx.constraintlayout.core.b bVarCreateRow = createRow();
                bVarCreateRow.createRowEquals(solverVariable, i10);
                addConstraint(bVarCreateRow);
                return;
            }
        }
        androidx.constraintlayout.core.b bVarCreateRow2 = createRow();
        bVarCreateRow2.e(solverVariable, i10);
        addConstraint(bVarCreateRow2);
    }
}
