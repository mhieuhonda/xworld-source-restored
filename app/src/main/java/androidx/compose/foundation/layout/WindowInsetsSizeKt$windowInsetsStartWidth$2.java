package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/layout/d1;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Lo4/e;", "density", "", "invoke", "(Landroidx/compose/foundation/layout/d1;Landroidx/compose/ui/unit/LayoutDirection;Lo4/e;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsSizeKt$windowInsetsStartWidth$2 extends Lambda implements ub.n {
    public static final WindowInsetsSizeKt$windowInsetsStartWidth$2 INSTANCE = new WindowInsetsSizeKt$windowInsetsStartWidth$2();

    public WindowInsetsSizeKt$windowInsetsStartWidth$2() {
        super(3);
    }

    @Override // ub.n
    @NotNull
    public final Integer invoke(@NotNull d1 d1Var, @NotNull LayoutDirection layoutDirection, @NotNull o4.e eVar) {
        return Integer.valueOf(layoutDirection == LayoutDirection.Ltr ? d1Var.getLeft(eVar, layoutDirection) : d1Var.getRight(eVar, layoutDirection));
    }
}
