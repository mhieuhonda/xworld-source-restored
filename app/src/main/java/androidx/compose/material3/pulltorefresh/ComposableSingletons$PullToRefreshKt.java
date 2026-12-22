package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.k;
import androidx.compose.runtime.m;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ub.n;

/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$PullToRefreshKt {

    @NotNull
    public static final ComposableSingletons$PullToRefreshKt INSTANCE = new ComposableSingletons$PullToRefreshKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static n f48lambda1 = androidx.compose.runtime.internal.b.composableLambdaInstance(1116780789, false, new n() { // from class: androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt$lambda-1$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((b) obj, (k) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull b bVar, k kVar, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= kVar.changed(bVar) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && kVar.getSkipping()) {
                kVar.skipToGroupEnd();
                return;
            }
            if (m.isTraceInProgress()) {
                m.traceEventStart(1116780789, i10, -1, "androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.lambda-1.<anonymous> (PullToRefresh.kt:110)");
            }
            PullToRefreshDefaults.INSTANCE.m1884IndicatorFNF3uiM(bVar, null, 0L, kVar, (i10 & 14) | 3072, 6);
            if (m.isTraceInProgress()) {
                m.traceEventEnd();
            }
        }
    });

    @NotNull
    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final n m1883getLambda1$material3_release() {
        return f48lambda1;
    }
}
