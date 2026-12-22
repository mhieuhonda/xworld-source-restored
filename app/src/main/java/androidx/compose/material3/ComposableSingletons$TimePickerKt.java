package androidx.compose.material3;

import androidx.compose.material3.n3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$TimePickerKt {

    @NotNull
    public static final ComposableSingletons$TimePickerKt INSTANCE = new ComposableSingletons$TimePickerKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static ub.n f45lambda1 = androidx.compose.runtime.internal.b.composableLambdaInstance(1425358052, false, new ub.n() { // from class: androidx.compose.material3.ComposableSingletons$TimePickerKt$lambda-1$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.foundation.layout.s0) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.k kVar, int i10) {
            if ((i10 & 17) == 16 && kVar.getSkipping()) {
                kVar.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventStart(1425358052, i10, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda-1.<anonymous> (TimePicker.kt:1118)");
            }
            n3.a aVar = n3.Companion;
            TextKt.m1512Text4IGK_g(o3.m1871getStringNWtq28(n3.m1792constructorimpl(R$string.m3c_time_picker_am), kVar, 0), (androidx.compose.ui.m) null, 0L, 0L, (androidx.compose.ui.text.font.x) null, (androidx.compose.ui.text.font.b0) null, (androidx.compose.ui.text.font.m) null, 0L, (androidx.compose.ui.text.style.j) null, (androidx.compose.ui.text.style.i) null, 0L, 0, false, 0, 0, (Function1<? super androidx.compose.ui.text.b0, Unit>) null, (androidx.compose.ui.text.f0) null, kVar, 0, 0, 131070);
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    @NotNull
    public static ub.n f46lambda2 = androidx.compose.runtime.internal.b.composableLambdaInstance(-1179219109, false, new ub.n() { // from class: androidx.compose.material3.ComposableSingletons$TimePickerKt$lambda-2$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.foundation.layout.s0) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.k kVar, int i10) {
            if ((i10 & 17) == 16 && kVar.getSkipping()) {
                kVar.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventStart(-1179219109, i10, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda-2.<anonymous> (TimePicker.kt:1132)");
            }
            n3.a aVar = n3.Companion;
            TextKt.m1512Text4IGK_g(o3.m1871getStringNWtq28(n3.m1792constructorimpl(R$string.m3c_time_picker_pm), kVar, 0), (androidx.compose.ui.m) null, 0L, 0L, (androidx.compose.ui.text.font.x) null, (androidx.compose.ui.text.font.b0) null, (androidx.compose.ui.text.font.m) null, 0L, (androidx.compose.ui.text.style.j) null, (androidx.compose.ui.text.style.i) null, 0L, 0, false, 0, 0, (Function1<? super androidx.compose.ui.text.b0, Unit>) null, (androidx.compose.ui.text.f0) null, kVar, 0, 0, 131070);
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
        }
    });

    @NotNull
    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final ub.n m1224getLambda1$material3_release() {
        return f45lambda1;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda-2$material3_release, reason: not valid java name */
    public final ub.n m1225getLambda2$material3_release() {
        return f46lambda2;
    }
}
