package androidx.compose.foundation.relocation;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ Object a(d dVar, z3.h hVar, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bringIntoView");
        }
        if ((i10 & 1) != 0) {
            hVar = null;
        }
        return dVar.bringIntoView(hVar, eVar);
    }
}
