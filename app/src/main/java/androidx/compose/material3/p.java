package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p {
    public static /* synthetic */ Object a(q qVar, MutatePriority mutatePriority, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i10 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return qVar.show(mutatePriority, eVar);
    }
}
