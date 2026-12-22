package rxhttp;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import rxhttp.AwaitTransformKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@pb.d(c = "rxhttp.AwaitTransformKt$retry$2", f = "AwaitTransform.kt", i = {1, 1}, l = {45, ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF, ConstraintLayout.b.a.LAYOUT_MARGIN_BASELINE, ConstraintLayout.b.a.LAYOUT_GONE_MARGIN_BASELINE}, m = "await", n = {"e", "remaining"}, s = {"L$0", "J$0"})
public final class AwaitTransformKt$retry$2$await$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AwaitTransformKt.C16822 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwaitTransformKt$retry$2$await$1(AwaitTransformKt.C16822 c16822, e<? super AwaitTransformKt$retry$2$await$1> eVar) {
        super(eVar);
        this.this$0 = c16822;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.await(this);
    }
}
