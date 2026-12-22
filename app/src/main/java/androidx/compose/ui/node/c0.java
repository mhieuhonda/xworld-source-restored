package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {
    public static final int a(m0 m0Var, androidx.compose.ui.layout.a aVar) {
        m0 child = m0Var.getChild();
        if (child == null) {
            throw new IllegalStateException(("Child of " + m0Var + " cannot be null when calculating alignment line").toString());
        }
        if (m0Var.getMeasureResult$ui_release().getAlignmentLines().containsKey(aVar)) {
            Integer num = m0Var.getMeasureResult$ui_release().getAlignmentLines().get(aVar);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int i10 = child.get(aVar);
        if (i10 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        child.setShallowPlacing$ui_release(true);
        m0Var.setPlacingForAlignment$ui_release(true);
        m0Var.replace$ui_release();
        child.setShallowPlacing$ui_release(false);
        m0Var.setPlacingForAlignment$ui_release(false);
        return i10 + (aVar instanceof androidx.compose.ui.layout.k ? o4.q.m5721getYimpl(child.mo3081getPositionnOccac()) : o4.q.m5720getXimpl(child.mo3081getPositionnOccac()));
    }
}
