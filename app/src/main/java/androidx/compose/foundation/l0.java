package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface l0 {
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    Object mo315applyToFlingBMRW4eQ(long j10, @NotNull Function2<? super o4.a0, ? super kotlin.coroutines.e<? super o4.a0>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    long mo316applyToScrollRhakbz0(long j10, int i10, @NotNull Function1<? super z3.f, z3.f> function1);

    @NotNull
    androidx.compose.ui.m getEffectModifier();

    boolean isInProgress();
}
