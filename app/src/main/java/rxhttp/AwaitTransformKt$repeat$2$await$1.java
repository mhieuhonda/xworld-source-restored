package rxhttp;

import com.google.zxing.pdf417.PDF417Common;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import rxhttp.AwaitTransformKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@pb.d(c = "rxhttp.AwaitTransformKt$repeat$2", f = "AwaitTransform.kt", i = {1}, l = {86, 87, PDF417Common.MAX_ROWS_IN_BARCODE, 92}, m = "await", n = {"t"}, s = {"L$0"})
public final class AwaitTransformKt$repeat$2$await$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AwaitTransformKt.AnonymousClass2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwaitTransformKt$repeat$2$await$1(AwaitTransformKt.AnonymousClass2 anonymousClass2, e<? super AwaitTransformKt$repeat$2$await$1> eVar) {
        super(eVar);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.await(this);
    }
}
