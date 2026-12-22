package pro.xworld.app.ui.game;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.game.GameViewModel", f = "GameViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {156, 162, 163}, m = "getMultiReportResult", n = {"roomId", "gameRoundId", "mgId", "retryAttempt", "roomId", "gameRoundId", "data", "mgId", "retryAttempt", "isSuccess", "delayMillis", "roomId", "gameRoundId", "data", "mgId", "retryAttempt", "isSuccess", "delayMillis"}, s = {"L$0", "L$1", "J$0", "D$0", "L$0", "L$1", "L$2", "J$0", "D$0", "I$0", "J$1", "L$0", "L$1", "L$2", "J$0", "D$0", "I$0", "J$1"}, v = 1)
public final class GameViewModel$getMultiReportResult$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GameViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameViewModel$getMultiReportResult$1(GameViewModel gameViewModel, kotlin.coroutines.e<? super GameViewModel$getMultiReportResult$1> eVar) {
        super(eVar);
        this.this$0 = gameViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(0L, null, null, this);
    }
}
