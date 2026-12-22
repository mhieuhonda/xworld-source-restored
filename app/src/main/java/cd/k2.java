package cd;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k2 {
    public static /* synthetic */ void ensureCapacity$kotlinx_serialization_core$default(k2 k2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
        }
        if ((i11 & 1) != 0) {
            i10 = k2Var.getPosition$kotlinx_serialization_core() + 1;
        }
        k2Var.ensureCapacity$kotlinx_serialization_core(i10);
    }

    public abstract Object build$kotlinx_serialization_core();

    public abstract void ensureCapacity$kotlinx_serialization_core(int i10);

    public abstract int getPosition$kotlinx_serialization_core();
}
