package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class BoxScopeInstance implements k {
    public static final int $stable = 0;

    @NotNull
    public static final BoxScopeInstance INSTANCE = new BoxScopeInstance();

    @Override // androidx.compose.foundation.layout.k
    @NotNull
    public androidx.compose.ui.m align(@NotNull androidx.compose.ui.m mVar, @NotNull final androidx.compose.ui.c cVar) {
        return mVar.then(new BoxChildDataElement(cVar, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.BoxScopeInstance$align$$inlined$debugInspectorInfo$1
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
                y1Var.setName("align");
                y1Var.setValue(cVar);
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    @Override // androidx.compose.foundation.layout.k
    @NotNull
    public androidx.compose.ui.m matchParentSize(@NotNull androidx.compose.ui.m mVar) {
        return mVar.then(new BoxChildDataElement(androidx.compose.ui.c.Companion.getCenter(), true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.BoxScopeInstance$matchParentSize$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("matchParentSize");
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }
}
