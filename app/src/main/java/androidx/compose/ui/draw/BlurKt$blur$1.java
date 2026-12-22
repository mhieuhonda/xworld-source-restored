package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.m4;
import androidx.compose.ui.graphics.m5;
import androidx.compose.ui.graphics.o5;
import androidx.compose.ui.graphics.z5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/m4;", "", "invoke", "(Landroidx/compose/ui/graphics/m4;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BlurKt$blur$1 extends Lambda implements Function1<m4, Unit> {
    final /* synthetic */ boolean $clip;
    final /* synthetic */ z5 $edgeTreatment;
    final /* synthetic */ float $radiusX;
    final /* synthetic */ float $radiusY;
    final /* synthetic */ int $tileMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurKt$blur$1(float f10, float f11, int i10, z5 z5Var, boolean z10) {
        super(1);
        this.$radiusX = f10;
        this.$radiusY = f11;
        this.$tileMode = i10;
        this.$edgeTreatment = z5Var;
        this.$clip = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(m4 m4Var) {
        invoke2(m4Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull m4 m4Var) {
        float fMo29toPx0680j_4 = m4Var.mo29toPx0680j_4(this.$radiusX);
        float fMo29toPx0680j_42 = m4Var.mo29toPx0680j_4(this.$radiusY);
        m4Var.setRenderEffect((fMo29toPx0680j_4 <= 0.0f || fMo29toPx0680j_42 <= 0.0f) ? null : o5.m2662BlurEffect3YTHUZs(fMo29toPx0680j_4, fMo29toPx0680j_42, this.$tileMode));
        z5 rectangleShape = this.$edgeTreatment;
        if (rectangleShape == null) {
            rectangleShape = m5.getRectangleShape();
        }
        m4Var.setShape(rectangleShape);
        m4Var.setClip(this.$clip);
    }
}
