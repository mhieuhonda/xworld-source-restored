package com.vk.id.test;

import androidx.compose.foundation.layout.s0;
import androidx.compose.runtime.k;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ub.n;

/* JADX INFO: loaded from: classes6.dex */
public final class ComposableSingletons$TestAuthProviderActivityKt {

    @NotNull
    public static final ComposableSingletons$TestAuthProviderActivityKt INSTANCE = new ComposableSingletons$TestAuthProviderActivityKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static n f66lambda1 = androidx.compose.runtime.internal.b.composableLambdaInstance(2064323353, false, new n() { // from class: com.vk.id.test.ComposableSingletons$TestAuthProviderActivityKt$lambda-1$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((s0) obj, (k) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull s0 Button, k kVar, int i10) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i10 & 81) == 16 && kVar.getSkipping()) {
                kVar.skipToGroupEnd();
                return;
            }
            if (m.isTraceInProgress()) {
                m.traceEventStart(2064323353, i10, -1, "com.vk.id.test.ComposableSingletons$TestAuthProviderActivityKt.lambda-1.<anonymous> (TestAuthProviderActivity.kt:24)");
            }
            if (m.isTraceInProgress()) {
                m.traceEventEnd();
            }
        }
    });

    @NotNull
    /* JADX INFO: renamed from: getLambda-1$vkid_release, reason: not valid java name */
    public final n m4372getLambda1$vkid_release() {
        return f66lambda1;
    }
}
