package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements l0 {
    public static final int $stable = 0;

    @NotNull
    public static final j0 INSTANCE = new j0();

    @Override // androidx.compose.foundation.l0
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    public Object mo315applyToFlingBMRW4eQ(long j10, @NotNull Function2<? super o4.a0, ? super kotlin.coroutines.e<? super o4.a0>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objInvoke = function2.invoke(o4.a0.m5550boximpl(j10), eVar);
        return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.l0
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public long mo316applyToScrollRhakbz0(long j10, int i10, @NotNull Function1<? super z3.f, z3.f> function1) {
        return function1.invoke(z3.f.m6836boximpl(j10)).m6857unboximpl();
    }

    @Override // androidx.compose.foundation.l0
    @NotNull
    public androidx.compose.ui.m getEffectModifier() {
        return androidx.compose.ui.m.Companion;
    }

    @Override // androidx.compose.foundation.l0
    public boolean isInProgress() {
        return false;
    }
}
