package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "it", "", "invoke", "(Ljava/lang/Object;Landroidx/compose/runtime/k;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MovableContentKt$movableContentWithReceiverOf$movableContent$1 extends Lambda implements ub.n {
    final /* synthetic */ ub.n $content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovableContentKt$movableContentWithReceiverOf$movableContent$1(ub.n nVar) {
        super(3);
        this.$content = nVar;
    }

    @Override // ub.n
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(obj, (k) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Object obj, k kVar, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? kVar.changed(obj) : kVar.changedInstance(obj) ? 4 : 2;
        }
        if ((i10 & 19) == 18 && kVar.getSkipping()) {
            kVar.skipToGroupEnd();
            return;
        }
        if (m.isTraceInProgress()) {
            m.traceEventStart(250838178, i10, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:170)");
        }
        this.$content.invoke(obj, kVar, Integer.valueOf(i10 & 14));
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
    }
}
