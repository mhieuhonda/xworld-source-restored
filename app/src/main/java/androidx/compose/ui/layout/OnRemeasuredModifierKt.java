package androidx.compose.ui.layout;

import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnRemeasuredModifierKt {
    @NotNull
    public static final androidx.compose.ui.m onSizeChanged(@NotNull androidx.compose.ui.m mVar, @NotNull final Function1<? super o4.u, Unit> function1) {
        return mVar.then(new c1(function1, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.ui.layout.OnRemeasuredModifierKt$onSizeChanged$$inlined$debugInspectorInfo$1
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
                y1Var.setName("onSizeChanged");
                y1Var.getProperties().set("onSizeChanged", function1);
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }
}
