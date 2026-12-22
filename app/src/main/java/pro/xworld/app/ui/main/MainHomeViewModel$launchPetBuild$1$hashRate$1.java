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
import pro.xworld.app.net.bean.SlotInfo;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainHomeViewModel.kt\npro/xworld/app/ui/main/MainHomeViewModel$launchPetBuild$1$hashRate$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n1#2:851\n*E\n"})
@pb.d(c = "pro.xworld.app.ui.main.MainHomeViewModel$launchPetBuild$1$hashRate$1", f = "MainHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class MainHomeViewModel$launchPetBuild$1$hashRate$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Boolean>, Object> {
    final /* synthetic */ AiBuildList $resultA;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainHomeViewModel$launchPetBuild$1$hashRate$1(AiBuildList aiBuildList, kotlin.coroutines.e<? super MainHomeViewModel$launchPetBuild$1$hashRate$1> eVar) {
        super(2, eVar);
        this.$resultA = aiBuildList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new MainHomeViewModel$launchPetBuild$1$hashRate$1(this.$resultA, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        boolean z10 = false;
        try {
            List<AiBuild> items = this.$resultA.getItems();
            Object obj2 = null;
            if (items != null) {
                Iterator<T> it = items.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    SlotInfo slotInfo = ((AiBuild) next).getSlotInfo();
                    if ((slotInfo != null ? slotInfo.getAiagentId() : null) != null) {
                        obj2 = next;
                        break;
                    }
                }
                obj2 = (AiBuild) obj2;
            }
            if (obj2 != null) {
                z10 = true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return pb.a.boxBoolean(z10);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Boolean> eVar) {
        return ((MainHomeViewModel$launchPetBuild$1$hashRate$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
