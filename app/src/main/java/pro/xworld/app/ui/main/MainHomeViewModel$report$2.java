package pro.xworld.app.ui.main;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.ProductData;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.main.MainHomeViewModel$report$2", f = "MainHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class MainHomeViewModel$report$2 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super String>, Object> {
    final /* synthetic */ List<ProductData> $apps;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainHomeViewModel$report$2(List<ProductData> list, kotlin.coroutines.e<? super MainHomeViewModel$report$2> eVar) {
        super(2, eVar);
        this.$apps = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new MainHomeViewModel$report$2(this.$apps, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        Iterator<ProductData> it = this.$apps.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + it.next().getPackageName() + kotlinx.serialization.json.internal.b.COMMA;
        }
        return str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super String> eVar) {
        return ((MainHomeViewModel$report$2) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
