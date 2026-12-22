package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/h1;", "placeable", "", "invoke", "(Landroidx/compose/ui/layout/h1;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowLayoutKt$breakDownItems$1 extends Lambda implements Function1<androidx.compose.ui.layout.h1, Unit> {
    final /* synthetic */ int $index;
    final /* synthetic */ androidx.compose.ui.layout.h1[] $placeables;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayoutKt$breakDownItems$1(androidx.compose.ui.layout.h1[] h1VarArr, int i10) {
        super(1);
        this.$placeables = h1VarArr;
        this.$index = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.layout.h1 h1Var) {
        invoke2(h1Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(androidx.compose.ui.layout.h1 h1Var) {
        this.$placeables[this.$index + 1] = h1Var;
    }
}
