package org.apache.http.impl.client;

/* JADX INFO: loaded from: classes7.dex */
public class g extends ff.a {
    protected final ff.d applicationParams;
    protected final ff.d clientParams;
    protected final ff.d overrideParams;
    protected final ff.d requestParams;

    public g(ff.d dVar, ff.d dVar2, ff.d dVar3, ff.d dVar4) {
        this.applicationParams = dVar;
        this.clientParams = dVar2;
        this.requestParams = dVar3;
        this.overrideParams = dVar4;
    }

    public final ff.d getApplicationParams() {
        return this.applicationParams;
    }

    public final ff.d getClientParams() {
        return this.clientParams;
    }

    public final ff.d getOverrideParams() {
        return this.overrideParams;
    }

    @Override // ff.a, ff.d
    public Object getParameter(String str) {
        ff.d dVar;
        ff.d dVar2;
        ff.d dVar3;
        jf.a.notNull(str, "Parameter name");
        ff.d dVar4 = this.overrideParams;
        Object parameter = dVar4 != null ? dVar4.getParameter(str) : null;
        if (parameter == null && (dVar3 = this.requestParams) != null) {
            parameter = dVar3.getParameter(str);
        }
        if (parameter == null && (dVar2 = this.clientParams) != null) {
            parameter = dVar2.getParameter(str);
        }
        return (parameter != null || (dVar = this.applicationParams) == null) ? parameter : dVar.getParameter(str);
    }

    public final ff.d getRequestParams() {
        return this.requestParams;
    }

    @Override // ff.a, ff.d
    public boolean removeParameter(String str) {
        throw new UnsupportedOperationException("Removing parameters in a stack is not supported.");
    }

    @Override // ff.a, ff.d
    public ff.d setParameter(String str, Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Setting parameters in a stack is not supported.");
    }

    public g(g gVar) {
        this(gVar.getApplicationParams(), gVar.getClientParams(), gVar.getRequestParams(), gVar.getOverrideParams());
    }

    public g(g gVar, ff.d dVar, ff.d dVar2, ff.d dVar3, ff.d dVar4) {
        this(dVar == null ? gVar.getApplicationParams() : dVar, dVar2 == null ? gVar.getClientParams() : dVar2, dVar3 == null ? gVar.getRequestParams() : dVar3, dVar4 == null ? gVar.getOverrideParams() : dVar4);
    }

    @Override // ff.a, ff.d
    public ff.d copy() {
        return this;
    }
}
