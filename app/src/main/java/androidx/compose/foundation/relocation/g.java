package androidx.compose.foundation.relocation;

import androidx.compose.ui.layout.s;
import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final z3.h a(s sVar, s sVar2, z3.h hVar) {
        return hVar.m6884translatek4lQ0M(sVar.localBoundingBoxOf(sVar2, false).m6882getTopLeftF1C5BW0());
    }

    @NotNull
    public static final m bringIntoViewResponder(@NotNull m mVar, @NotNull f fVar) {
        return mVar.then(new BringIntoViewResponderElement(fVar));
    }
}
