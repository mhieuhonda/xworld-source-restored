package pro.xworld.app.ui.main;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.AiBuild;
import pro.xworld.app.net.bean.AiBuildList;
import pro.xworld.app.net.bean.MiningInfo;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lpro/xworld/app/net/bean/MiningInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainHomeViewModel.kt\npro/xworld/app/ui/main/MainHomeViewModel$launchPetAiAgent$1$data$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n1#2:851\n*E\n"})
@pb.d(c = "pro.xworld.app.ui.main.MainHomeViewModel$launchPetAiAgent$1$data$1", f = "MainHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class MainHomeViewModel$launchPetAiAgent$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super MiningInfo>, Object> {
    final /* synthetic */ AiBuildList $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainHomeViewModel$launchPetAiAgent$1$data$1(AiBuildList aiBuildList, kotlin.coroutines.e<? super MainHomeViewModel$launchPetAiAgent$1$data$1> eVar) {
        super(2, eVar);
        this.$result = aiBuildList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new MainHomeViewModel$launchPetAiAgent$1$data$1(this.$result, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AiBuild aiBuild;
        List<AiBuild> items;
        Object next;
        Integer status;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        try {
            AiBuildList aiBuildList = this.$result;
            if (aiBuildList == null || (items = aiBuildList.getItems()) == null) {
                aiBuild = null;
            } else {
                Iterator<T> it = items.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    MiningInfo miningInfo = ((AiBuild) next).getMiningInfo();
                    if (miningInfo != null && (status = miningInfo.getStatus()) != null && status.intValue() == 1) {
                        break;
                    }
                }
                aiBuild = (AiBuild) next;
            }
            if (aiBuild != null) {
                return aiBuild.getMiningInfo();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super MiningInfo> eVar) {
        return ((MainHomeViewModel$launchPetAiAgent$1$data$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
