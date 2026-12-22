package androidx.compose.material3;

import androidx.constraintlayout.core.motion.utils.x;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$SnackbarHostKt {

    @NotNull
    public static final ComposableSingletons$SnackbarHostKt INSTANCE = new ComposableSingletons$SnackbarHostKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static ub.n f36lambda1 = androidx.compose.runtime.internal.b.composableLambdaInstance(818736383, false, new ub.n() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarHostKt$lambda-1$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((k3) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull k3 k3Var, androidx.compose.runtime.k kVar, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (kVar.changed(k3Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && kVar.getSkipping()) {
                kVar.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventStart(818736383, i11, -1, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda-1.<anonymous> (SnackbarHost.kt:223)");
            }
            SnackbarKt.m1400SnackbarsDKtq54(k3Var, null, false, null, 0L, 0L, 0L, 0L, 0L, kVar, i11 & 14, x.d.TYPE_POSITION_TYPE);
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
        }
    });

    @NotNull
    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final ub.n m1215getLambda1$material3_release() {
        return f36lambda1;
    }
}
