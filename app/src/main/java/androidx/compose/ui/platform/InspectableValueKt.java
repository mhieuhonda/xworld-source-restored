package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InspectableValueKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f9887a = new Function1<y1, Unit>() { // from class: androidx.compose.ui.platform.InspectableValueKt$NoInspectorInfo$1
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull y1 y1Var) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
            invoke2(y1Var);
            return Unit.INSTANCE;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f9888b;

    @NotNull
    public static final Function1<y1, Unit> debugInspectorInfo(@NotNull final Function1<? super y1, Unit> function1) {
        return isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.ui.platform.InspectableValueKt.debugInspectorInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                function1.invoke(y1Var);
            }
        } : getNoInspectorInfo();
    }

    @NotNull
    public static final Function1<y1, Unit> getNoInspectorInfo() {
        return f9887a;
    }

    @NotNull
    public static final androidx.compose.ui.m inspectable(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super y1, Unit> function1, @NotNull Function1<? super androidx.compose.ui.m, ? extends androidx.compose.ui.m> function12) {
        return inspectableWrapper(mVar, function1, function12.invoke(androidx.compose.ui.m.Companion));
    }

    @NotNull
    public static final androidx.compose.ui.m inspectableWrapper(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super y1, Unit> function1, @NotNull androidx.compose.ui.m mVar2) {
        v1 v1Var = new v1(function1);
        return mVar.then(v1Var).then(mVar2).then(v1Var.getEnd());
    }

    public static final boolean isDebugInspectorInfoEnabled() {
        return f9888b;
    }

    public static final void setDebugInspectorInfoEnabled(boolean z10) {
        f9888b = z10;
    }
}
