package pro.xworld.app.ui.tokendetail;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.tokendetail.TokenViewModel$launchQueryHistory$1", f = "TokenViewModel.kt", i = {}, l = {IjkMediaMeta.FF_PROFILE_H264_EXTENDED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class TokenViewModel$launchQueryHistory$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ String $symbol;
    int label;
    final /* synthetic */ TokenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TokenViewModel$launchQueryHistory$1(TokenViewModel tokenViewModel, String str, kotlin.coroutines.e<? super TokenViewModel$launchQueryHistory$1> eVar) {
        super(2, eVar);
        this.this$0 = tokenViewModel;
        this.$symbol = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new TokenViewModel$launchQueryHistory$1(this.this$0, this.$symbol, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.l.throwOnFailure(obj);
            this.this$0.f40901h = 1;
            TokenViewModel tokenViewModel = this.this$0;
            String str = this.$symbol;
            int i11 = tokenViewModel.f40901h;
            this.label = 1;
            obj = tokenViewModel.r(str, i11, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
        }
        this.this$0.f40904k.postValue((List) obj);
        this.this$0.f40905l.postValue(pb.a.boxBoolean(false));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((TokenViewModel$launchQueryHistory$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
