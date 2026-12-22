package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/h1$a;", "", "invoke", "(Landroidx/compose/ui/layout/h1$a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DerivedHeightModifier$measure$2 extends Lambda implements Function1<h1.a, Unit> {
    final /* synthetic */ androidx.compose.ui.layout.h1 $placeable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DerivedHeightModifier$measure$2(androidx.compose.ui.layout.h1 h1Var) {
        super(1);
        this.$placeable = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(h1.a aVar) {
        invoke2(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull h1.a aVar) {
        h1.a.placeRelative$default(aVar, this.$placeable, 0, 0, 0.0f, 4, null);
    }
}
