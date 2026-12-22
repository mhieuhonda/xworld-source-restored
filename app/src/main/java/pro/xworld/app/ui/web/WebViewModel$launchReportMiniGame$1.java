package pro.xworld.app.ui.web;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.ReportMiniGame;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.web.WebViewModel$launchReportMiniGame$1", f = "WebViewModel.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class WebViewModel$launchReportMiniGame$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ boolean $init;
    final /* synthetic */ long $productId;
    int label;
    final /* synthetic */ WebViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewModel$launchReportMiniGame$1(WebViewModel webViewModel, long j10, boolean z10, kotlin.coroutines.e<? super WebViewModel$launchReportMiniGame$1> eVar) {
        super(2, eVar);
        this.this$0 = webViewModel;
        this.$productId = j10;
        this.$init = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new WebViewModel$launchReportMiniGame$1(this.this$0, this.$productId, this.$init, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            l.throwOnFailure(obj);
            WebViewModel webViewModel = this.this$0;
            long j10 = this.$productId;
            boolean z10 = this.$init;
            this.label = 1;
            obj = webViewModel.d(j10, z10, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.throwOnFailure(obj);
        }
        this.this$0.f41335c.postValue((ReportMiniGame) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((WebViewModel$launchReportMiniGame$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
