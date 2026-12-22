package o4;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d {
    public static int a(e eVar, long j10) {
        return vb.d.roundToInt(eVar.mo28toPxR2X_6o(j10));
    }

    public static int b(e eVar, float f10) {
        float fMo29toPx0680j_4 = eVar.mo29toPx0680j_4(f10);
        if (Float.isInfinite(fMo29toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return vb.d.roundToInt(fMo29toPx0680j_4);
    }

    public static float d(e eVar, float f10) {
        return i.m5602constructorimpl(f10 / eVar.getDensity());
    }

    public static float e(e eVar, int i10) {
        return i.m5602constructorimpl(i10 / eVar.getDensity());
    }

    public static long f(e eVar, long j10) {
        return j10 != z3.l.Companion.m6924getUnspecifiedNHjbRc() ? j.m5624DpSizeYgX7TsA(eVar.mo25toDpu2uoSUM(z3.l.m6916getWidthimpl(j10)), eVar.mo25toDpu2uoSUM(z3.l.m6913getHeightimpl(j10))) : m.Companion.m5709getUnspecifiedMYxV2XQ();
    }

    public static float g(e eVar, long j10) {
        if (z.m5811equalsimpl0(x.m5782getTypeUIouoOA(j10), z.Companion.m5816getSpUIouoOA())) {
            return eVar.mo29toPx0680j_4(eVar.mo24toDpGaN1DYA(j10));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public static float h(e eVar, float f10) {
        return f10 * eVar.getDensity();
    }

    public static z3.h i(e eVar, l lVar) {
        return new z3.h(eVar.mo29toPx0680j_4(lVar.m5685getLeftD9Ej5fM()), eVar.mo29toPx0680j_4(lVar.m5687getTopD9Ej5fM()), eVar.mo29toPx0680j_4(lVar.m5686getRightD9Ej5fM()), eVar.mo29toPx0680j_4(lVar.m5684getBottomD9Ej5fM()));
    }

    public static long j(e eVar, long j10) {
        return j10 != m.Companion.m5709getUnspecifiedMYxV2XQ() ? z3.m.Size(eVar.mo29toPx0680j_4(m.m5700getWidthD9Ej5fM(j10)), eVar.mo29toPx0680j_4(m.m5698getHeightD9Ej5fM(j10))) : z3.l.Companion.m6924getUnspecifiedNHjbRc();
    }

    public static long l(e eVar, float f10) {
        return eVar.mo31toSp0xMU5do(eVar.mo25toDpu2uoSUM(f10));
    }

    public static long m(e eVar, int i10) {
        return eVar.mo31toSp0xMU5do(eVar.mo26toDpu2uoSUM(i10));
    }
}
