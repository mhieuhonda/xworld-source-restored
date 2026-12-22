package p4;

import androidx.collection.m0;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int $stable;

    @NotNull
    public static final b INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile m0 f37446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f37447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f37448c;

    static {
        b bVar = new b();
        INSTANCE = bVar;
        f37446a = new m0();
        Object[] objArr = new Object[0];
        f37447b = objArr;
        f37448c = 1.05f;
        synchronized (objArr) {
            bVar.f(f37446a, 1.15f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            bVar.f(f37446a, 1.3f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            bVar.f(f37446a, 1.5f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            bVar.f(f37446a, 1.8f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            bVar.f(f37446a, 2.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.INSTANCE;
        }
        float fD = bVar.d(f37446a.keyAt(0)) - 0.02f;
        f37448c = fD;
        if (fD <= 1.0f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
        $stable = 8;
    }

    public final a a(a aVar, a aVar2, float f10) {
        float[] fArr = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        float[] fArr2 = new float[9];
        for (int i10 = 0; i10 < 9; i10++) {
            float f11 = fArr[i10];
            fArr2[i10] = d.INSTANCE.lerp(aVar.convertSpToDp(f11), aVar2.convertSpToDp(f11), f10);
        }
        return new c(fArr, fArr2);
    }

    public final a b(float f10) {
        return (a) f37446a.get(c(f10));
    }

    public final int c(float f10) {
        return (int) (f10 * 100.0f);
    }

    public final float d(int i10) {
        return i10 / 100.0f;
    }

    public final void e(float f10, a aVar) {
        synchronized (f37447b) {
            m0 m0VarM179clone = f37446a.m179clone();
            INSTANCE.f(m0VarM179clone, f10, aVar);
            f37446a = m0VarM179clone;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void f(m0 m0Var, float f10, a aVar) {
        m0Var.put(c(f10), aVar);
    }

    public final a forScale(float f10) {
        if (!isNonLinearFontScalingActive(f10)) {
            return null;
        }
        a aVarB = INSTANCE.b(f10);
        if (aVarB != null) {
            return aVarB;
        }
        int iIndexOfKey = f37446a.indexOfKey(c(f10));
        if (iIndexOfKey >= 0) {
            return (a) f37446a.valueAt(iIndexOfKey);
        }
        int i10 = -(iIndexOfKey + 1);
        int i11 = i10 - 1;
        if (i11 < 0 || i10 >= f37446a.size()) {
            c cVar = new c(new float[]{1.0f}, new float[]{f10});
            e(f10, cVar);
            return cVar;
        }
        a aVarA = a((a) f37446a.valueAt(i11), (a) f37446a.valueAt(i10), d.INSTANCE.constrainedMap(0.0f, 1.0f, d(f37446a.keyAt(i11)), d(f37446a.keyAt(i10)), f10));
        e(f10, aVarA);
        return aVarA;
    }

    @NotNull
    public final m0 getSLookupTables() {
        return f37446a;
    }

    public final boolean isNonLinearFontScalingActive(float f10) {
        return f10 >= f37448c;
    }

    public final void setSLookupTables(@NotNull m0 m0Var) {
        f37446a = m0Var;
    }

    public static /* synthetic */ void getSLookupTables$annotations() {
    }
}
