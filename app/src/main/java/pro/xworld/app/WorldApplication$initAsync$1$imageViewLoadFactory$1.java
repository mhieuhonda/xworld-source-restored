package pro.xworld.app;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lmd/e;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lmd/e;"}, k = 3, mv = {2, 2, 0})
@pb.d(c = "pro.xworld.app.WorldApplication$initAsync$1$imageViewLoadFactory$1", f = "WorldApplication.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class WorldApplication$initAsync$1$imageViewLoadFactory$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super md.e>, Object> {
    int label;

    public WorldApplication$initAsync$1$imageViewLoadFactory$1(kotlin.coroutines.e<? super WorldApplication$initAsync$1$imageViewLoadFactory$1> eVar) {
        super(2, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new WorldApplication$initAsync$1$imageViewLoadFactory$1(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l.throwOnFailure(obj);
        return new md.e();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super md.e> eVar) {
        return ((WorldApplication$initAsync$1$imageViewLoadFactory$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
