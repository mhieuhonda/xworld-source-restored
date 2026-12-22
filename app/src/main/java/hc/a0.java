package hc;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 {
    public static final boolean isSuperWildcard(x xVar) {
        c0 c0Var = xVar instanceof c0 ? (c0) xVar : null;
        return (c0Var == null || c0Var.getBound() == null || c0Var.isExtends()) ? false : true;
    }
}
