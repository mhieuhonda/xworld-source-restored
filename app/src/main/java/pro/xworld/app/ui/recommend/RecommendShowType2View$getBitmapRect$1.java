package pro.xworld.app.ui.recommend;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import net.mikaelzero.mojito.view.sketch.core.zoom.block.DecodeHandler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.recommend.RecommendShowType2View", f = "RecommendView.kt", i = {0, 0, 0}, l = {DecodeHandler.DecodeErrorException.CAUSE_AFTER_KEY_EXPIRED}, m = "getBitmapRect", n = {"context", "img", "imgRec"}, s = {"L$0", "L$1", "L$2"}, v = 1)
public final class RecommendShowType2View$getBitmapRect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommendShowType2View this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendShowType2View$getBitmapRect$1(RecommendShowType2View recommendShowType2View, kotlin.coroutines.e<? super RecommendShowType2View$getBitmapRect$1> eVar) {
        super(eVar);
        this.this$0 = recommendShowType2View;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, this);
    }
}
