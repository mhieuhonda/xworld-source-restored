package qn;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {
    public static /* synthetic */ void a(f fVar, int i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelect");
        }
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        fVar.setSelect(i10, z10);
    }
}
