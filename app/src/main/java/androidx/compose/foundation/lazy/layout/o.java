package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final int findIndexByKey(@NotNull n nVar, Object obj, int i10) {
        int index;
        return (obj == null || nVar.getItemCount() == 0 || (i10 < nVar.getItemCount() && Intrinsics.areEqual(obj, nVar.getKey(i10))) || (index = nVar.getIndex(obj)) == -1) ? i10 : index;
    }
}
