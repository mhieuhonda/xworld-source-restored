package androidx.compose.foundation.gestures;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements w {

    @NotNull
    public static final d INSTANCE = new d();

    @Override // androidx.compose.foundation.gestures.w
    /* JADX INFO: renamed from: calculateMouseWheelScroll-8xgXZGE, reason: not valid java name */
    public long mo462calculateMouseWheelScroll8xgXZGE(@NotNull o4.e eVar, @NotNull androidx.compose.ui.input.pointer.q qVar, long j10) {
        List<androidx.compose.ui.input.pointer.z> changes = qVar.getChanges();
        z3.f fVarM6836boximpl = z3.f.m6836boximpl(z3.f.Companion.m6863getZeroF1C5BW0());
        int size = changes.size();
        for (int i10 = 0; i10 < size; i10++) {
            fVarM6836boximpl = z3.f.m6836boximpl(z3.f.m6852plusMKHz9U(fVarM6836boximpl.m6857unboximpl(), changes.get(i10).m2964getScrollDeltaF1C5BW0()));
        }
        return z3.f.m6854timestuRUvjQ(fVarM6836boximpl.m6857unboximpl(), -eVar.mo29toPx0680j_4(o4.i.m5602constructorimpl(64)));
    }
}
