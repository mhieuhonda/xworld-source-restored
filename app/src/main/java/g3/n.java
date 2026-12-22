package g3;

/* JADX INFO: loaded from: classes.dex */
public final class n extends androidx.lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.g0 f25054b;

    public void b(androidx.lifecycle.g0 g0Var) {
        androidx.lifecycle.g0 g0Var2 = this.f25054b;
        if (g0Var2 != null) {
            super.removeSource(g0Var2);
        }
        this.f25054b = g0Var;
        super.addSource(g0Var, new androidx.lifecycle.l0() { // from class: g3.m
            @Override // androidx.lifecycle.l0
            public final void onChanged(Object obj) {
                this.f25051a.setValue(obj);
            }
        });
    }

    @Override // androidx.lifecycle.g0
    public Object getValue() {
        androidx.lifecycle.g0 g0Var = this.f25054b;
        if (g0Var == null) {
            return null;
        }
        return g0Var.getValue();
    }
}
