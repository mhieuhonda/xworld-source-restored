package pro.xworld.app.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.utils.ClickWebPageHandler$checkRouteProductPage$1$3$1$1", f = "ClickWebPageHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class ClickWebPageHandler$checkRouteProductPage$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<pro.xworld.app.ui.g> $dialog;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickWebPageHandler$checkRouteProductPage$1$3$1$1(Ref.ObjectRef<pro.xworld.app.ui.g> objectRef, kotlin.coroutines.e<? super ClickWebPageHandler$checkRouteProductPage$1$3$1$1> eVar) {
        super(2, eVar);
        this.$dialog = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new ClickWebPageHandler$checkRouteProductPage$1$3$1$1(this.$dialog, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        pro.xworld.app.ui.g gVar = this.$dialog.element;
        if (gVar != null) {
            gVar.dismiss();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((ClickWebPageHandler$checkRouteProductPage$1$3$1$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
