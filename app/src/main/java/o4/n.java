package o4;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class n {
    public static float a(o oVar, long j10) {
        if (!z.m5811equalsimpl0(x.m5782getTypeUIouoOA(j10), z.Companion.m5816getSpUIouoOA())) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        p4.b bVar = p4.b.INSTANCE;
        if (!bVar.isNonLinearFontScalingActive(oVar.getFontScale()) || p.getDisableNonLinearFontScalingInCompose()) {
            return i.m5602constructorimpl(x.m5783getValueimpl(j10) * oVar.getFontScale());
        }
        p4.a aVarForScale = bVar.forScale(oVar.getFontScale());
        return aVarForScale == null ? i.m5602constructorimpl(x.m5783getValueimpl(j10) * oVar.getFontScale()) : i.m5602constructorimpl(aVarForScale.convertSpToDp(x.m5783getValueimpl(j10)));
    }

    public static long b(o oVar, float f10) {
        p4.b bVar = p4.b.INSTANCE;
        if (!bVar.isNonLinearFontScalingActive(oVar.getFontScale()) || p.getDisableNonLinearFontScalingInCompose()) {
            return y.getSp(f10 / oVar.getFontScale());
        }
        p4.a aVarForScale = bVar.forScale(oVar.getFontScale());
        return y.getSp(aVarForScale != null ? aVarForScale.convertDpToSp(f10) : f10 / oVar.getFontScale());
    }
}
