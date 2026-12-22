package androidx.compose.material3;

import androidx.compose.material3.n3;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$SnackbarKt {

    @NotNull
    public static final ComposableSingletons$SnackbarKt INSTANCE = new ComposableSingletons$SnackbarKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<androidx.compose.runtime.k, Integer, Unit> f37lambda1 = androidx.compose.runtime.internal.b.composableLambdaInstance(-505750804, false, new Function2<androidx.compose.runtime.k, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.k kVar, Integer num) {
            invoke(kVar, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.k kVar, int i10) {
            if ((i10 & 3) == 2 && kVar.getSkipping()) {
                kVar.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventStart(-505750804, i10, -1, "androidx.compose.material3.ComposableSingletons$SnackbarKt.lambda-1.<anonymous> (Snackbar.kt:228)");
            }
            androidx.compose.ui.graphics.vector.c close = q3.c.getClose(o3.b.INSTANCE);
            n3.a aVar = n3.Companion;
            IconKt.m1308Iconww6aTOc(close, o3.m1871getStringNWtq28(n3.m1792constructorimpl(R$string.m3c_snackbar_dismiss), kVar, 0), (androidx.compose.ui.m) null, 0L, kVar, 0, 12);
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
        }
    });

    @NotNull
    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final Function2<androidx.compose.runtime.k, Integer, Unit> m1216getLambda1$material3_release() {
        return f37lambda1;
    }
}
