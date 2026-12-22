package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class SolverVariable implements Comparable {
    public static final int STRENGTH_BARRIER = 6;
    public static final int STRENGTH_CENTERING = 7;
    public static final int STRENGTH_EQUALITY = 5;
    public static final int STRENGTH_FIXED = 8;
    public static final int STRENGTH_HIGH = 3;
    public static final int STRENGTH_HIGHEST = 4;
    public static final int STRENGTH_LOW = 1;
    public static final int STRENGTH_MEDIUM = 2;
    public static final int STRENGTH_NONE = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f10893l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f10896c;
    public float computedValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f10897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Type f10898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f10899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10902i;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f10903id;
    public boolean inGoal;
    public boolean isFinalValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashSet f10905k;
    public int strength;
    public int usageInRowCount;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(String str, Type type) {
        this.f10903id = -1;
        this.f10895b = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.f10896c = new float[9];
        this.f10897d = new float[9];
        this.f10899f = new b[16];
        this.f10900g = 0;
        this.usageInRowCount = 0;
        this.f10901h = false;
        this.f10902i = -1;
        this.f10904j = 0.0f;
        this.f10905k = null;
        this.f10894a = str;
        this.f10898e = type;
    }

    public static void a() {
        f10893l++;
    }

    public final void addToRow(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f10900g;
            if (i10 >= i11) {
                b[] bVarArr = this.f10899f;
                if (i11 >= bVarArr.length) {
                    this.f10899f = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f10899f;
                int i12 = this.f10900g;
                bVarArr2[i12] = bVar;
                this.f10900g = i12 + 1;
                return;
            }
            if (this.f10899f[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public String getName() {
        return this.f10894a;
    }

    public final void removeFromRow(b bVar) {
        int i10 = this.f10900g;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f10899f[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f10899f;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f10900g--;
                return;
            }
            i11++;
        }
    }

    public void reset() {
        this.f10894a = null;
        this.f10898e = Type.UNKNOWN;
        this.strength = 0;
        this.f10903id = -1;
        this.f10895b = -1;
        this.computedValue = 0.0f;
        this.isFinalValue = false;
        this.f10901h = false;
        this.f10902i = -1;
        this.f10904j = 0.0f;
        int i10 = this.f10900g;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f10899f[i11] = null;
        }
        this.f10900g = 0;
        this.usageInRowCount = 0;
        this.inGoal = false;
        Arrays.fill(this.f10897d, 0.0f);
    }

    public void setFinalValue(d dVar, float f10) {
        this.computedValue = f10;
        this.isFinalValue = true;
        this.f10901h = false;
        this.f10902i = -1;
        this.f10904j = 0.0f;
        int i10 = this.f10900g;
        this.f10895b = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f10899f[i11].updateFromFinalVariable(dVar, this, false);
        }
        this.f10900g = 0;
    }

    public void setName(String str) {
        this.f10894a = str;
    }

    public void setSynonym(d dVar, SolverVariable solverVariable, float f10) {
        this.f10901h = true;
        this.f10902i = solverVariable.f10903id;
        this.f10904j = f10;
        int i10 = this.f10900g;
        this.f10895b = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f10899f[i11].updateFromSynonymVariable(dVar, this, false);
        }
        this.f10900g = 0;
        dVar.displayReadableRows();
    }

    public void setType(Type type, String str) {
        this.f10898e = type;
    }

    public String toString() {
        if (this.f10894a != null) {
            return "" + this.f10894a;
        }
        return "" + this.f10903id;
    }

    public final void updateReferencesWithNewDefinition(d dVar, b bVar) {
        int i10 = this.f10900g;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f10899f[i11].updateFromRow(dVar, bVar, false);
        }
        this.f10900g = 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(SolverVariable solverVariable) {
        return this.f10903id - solverVariable.f10903id;
    }

    public SolverVariable(Type type, String str) {
        this.f10903id = -1;
        this.f10895b = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.f10896c = new float[9];
        this.f10897d = new float[9];
        this.f10899f = new b[16];
        this.f10900g = 0;
        this.usageInRowCount = 0;
        this.f10901h = false;
        this.f10902i = -1;
        this.f10904j = 0.0f;
        this.f10905k = null;
        this.f10898e = type;
    }
}
