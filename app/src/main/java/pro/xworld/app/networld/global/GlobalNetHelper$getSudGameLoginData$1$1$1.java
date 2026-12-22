package pro.xworld.app.networld.global;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.SudGame;
import pro.xworld.app.net.normal.BaseResponse;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 176)
@pb.d(c = "pro.xworld.app.networld.global.GlobalNetHelper$getSudGameLoginData$1$1$1", f = "GlobalNetHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class GlobalNetHelper$getSudGameLoginData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ BaseResponse<SudGame> $it;
    final /* synthetic */ Function1<BaseResponse<SudGame>, Unit> $onResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GlobalNetHelper$getSudGameLoginData$1$1$1(Function1<? super BaseResponse<SudGame>, Unit> function1, BaseResponse<SudGame> baseResponse, kotlin.coroutines.e<? super GlobalNetHelper$getSudGameLoginData$1$1$1> eVar) {
        super(2, eVar);
        this.$onResult = function1;
        this.$it = baseResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new GlobalNetHelper$getSudGameLoginData$1$1$1(this.$onResult, this.$it, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l.throwOnFailure(obj);
        this.$onResult.invoke(this.$it);
        return Unit.INSTANCE;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        this.$onResult.invoke(this.$it);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((GlobalNetHelper$getSudGameLoginData$1$1$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
