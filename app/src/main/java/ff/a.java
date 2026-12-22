package ff;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements d, e {
    @Override // ff.d
    public abstract /* synthetic */ d copy();

    @Override // ff.d
    public boolean getBooleanParameter(String str, boolean z10) {
        Object parameter = getParameter(str);
        return parameter == null ? z10 : ((Boolean) parameter).booleanValue();
    }

    @Override // ff.d
    public double getDoubleParameter(String str, double d10) {
        Object parameter = getParameter(str);
        return parameter == null ? d10 : ((Double) parameter).doubleValue();
    }

    @Override // ff.d
    public int getIntParameter(String str, int i10) {
        Object parameter = getParameter(str);
        return parameter == null ? i10 : ((Integer) parameter).intValue();
    }

    @Override // ff.d
    public long getLongParameter(String str, long j10) {
        Object parameter = getParameter(str);
        return parameter == null ? j10 : ((Long) parameter).longValue();
    }

    @Override // ff.e
    public Set<String> getNames() {
        throw new UnsupportedOperationException();
    }

    @Override // ff.d
    public abstract /* synthetic */ Object getParameter(String str);

    @Override // ff.d
    public boolean isParameterFalse(String str) {
        return !getBooleanParameter(str, false);
    }

    @Override // ff.d
    public boolean isParameterTrue(String str) {
        return getBooleanParameter(str, false);
    }

    @Override // ff.d
    public abstract /* synthetic */ boolean removeParameter(String str);

    @Override // ff.d
    public d setBooleanParameter(String str, boolean z10) {
        setParameter(str, z10 ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    @Override // ff.d
    public d setDoubleParameter(String str, double d10) {
        setParameter(str, Double.valueOf(d10));
        return this;
    }

    @Override // ff.d
    public d setIntParameter(String str, int i10) {
        setParameter(str, Integer.valueOf(i10));
        return this;
    }

    @Override // ff.d
    public d setLongParameter(String str, long j10) {
        setParameter(str, Long.valueOf(j10));
        return this;
    }

    @Override // ff.d
    public abstract /* synthetic */ d setParameter(String str, Object obj);
}
