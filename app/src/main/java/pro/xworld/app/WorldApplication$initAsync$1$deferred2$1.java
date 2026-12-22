package pro.xworld.app;

import android.app.Application;
import com.xb.library.stats.StatsHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.WorldApplication$initAsync$1$deferred2$1", f = "WorldApplication.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class WorldApplication$initAsync$1$deferred2$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ Application $context;
    final /* synthetic */ StatsHelper.StatsConfig $statsConfig;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorldApplication$initAsync$1$deferred2$1(Application application, StatsHelper.StatsConfig statsConfig, kotlin.coroutines.e<? super WorldApplication$initAsync$1$deferred2$1> eVar) {
        super(2, eVar);
        this.$context = application;
        this.$statsConfig = statsConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new WorldApplication$initAsync$1$deferred2$1(this.$context, this.$statsConfig, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l.throwOnFailure(obj);
        StatsHelper.initialize(this.$context, this.$statsConfig);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((WorldApplication$initAsync$1$deferred2$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
