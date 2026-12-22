package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/n;", "", "<anonymous parameter 0>", "w", "invoke", "(Landroidx/compose/ui/layout/n;II)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1 extends Lambda implements ub.n {
    public static final FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1 INSTANCE = new FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1();

    public FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1() {
        super(3);
    }

    @Override // ub.n
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.layout.n) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }

    @NotNull
    public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i10, int i11) {
        return Integer.valueOf(nVar.maxIntrinsicHeight(i11));
    }
}
