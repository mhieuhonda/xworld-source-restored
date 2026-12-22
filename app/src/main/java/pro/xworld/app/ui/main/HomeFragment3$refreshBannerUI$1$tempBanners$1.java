package pro.xworld.app.ui.main;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.StoreBanner;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lpro/xworld/app/net/bean/StoreBanner;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.main.HomeFragment3$refreshBannerUI$1$tempBanners$1", f = "HomeFragment3.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class HomeFragment3$refreshBannerUI$1$tempBanners$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super StoreBanner[]>, Object> {
    int label;

    public HomeFragment3$refreshBannerUI$1$tempBanners$1(kotlin.coroutines.e<? super HomeFragment3$refreshBannerUI$1$tempBanners$1> eVar) {
        super(2, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new HomeFragment3$refreshBannerUI$1$tempBanners$1(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        return pro.xworld.app.utils.v2.INSTANCE.getNormalInstance().getObject(pro.xworld.app.utils.v2.STORE_BANNER, StoreBanner[].class);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super StoreBanner[]> eVar) {
        return ((HomeFragment3$refreshBannerUI$1$tempBanners$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
