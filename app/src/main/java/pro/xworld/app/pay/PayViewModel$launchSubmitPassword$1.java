package pro.xworld.app.pay;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.base.HttpResult;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.pay.PayViewModel$launchSubmitPassword$1", f = "PayViewModel.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class PayViewModel$launchSubmitPassword$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ String $password;
    int label;
    final /* synthetic */ PayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayViewModel$launchSubmitPassword$1(PayViewModel payViewModel, String str, kotlin.coroutines.e<? super PayViewModel$launchSubmitPassword$1> eVar) {
        super(2, eVar);
        this.this$0 = payViewModel;
        this.$password = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new PayViewModel$launchSubmitPassword$1(this.this$0, this.$password, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.l.throwOnFailure(obj);
            PayViewModel payViewModel = this.this$0;
            String str = this.$password;
            this.label = 1;
            obj = payViewModel.k(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
        if (httpResult == null) {
            this.this$0.f38256i.setValue(new HttpResult(null, -1, null));
            return Unit.INSTANCE;
        }
        this.this$0.f38256i.setValue(httpResult);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((PayViewModel$launchSubmitPassword$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
