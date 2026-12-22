package pro.xworld.app.ui.main;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.EntryInfo;
import pro.xworld.app.net.bean.PetNft;
import pro.xworld.app.net.bean.PetNftList;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainHomeViewModel.kt\npro/xworld/app/ui/main/MainHomeViewModel$launchPetBuild$1$slot$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n1#2:851\n*E\n"})
@pb.d(c = "pro.xworld.app.ui.main.MainHomeViewModel$launchPetBuild$1$slot$1", f = "MainHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class MainHomeViewModel$launchPetBuild$1$slot$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Integer>, Object> {
    final /* synthetic */ long $petNftId;
    final /* synthetic */ PetNftList $resultP;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainHomeViewModel$launchPetBuild$1$slot$1(PetNftList petNftList, long j10, kotlin.coroutines.e<? super MainHomeViewModel$launchPetBuild$1$slot$1> eVar) {
        super(2, eVar);
        this.$resultP = petNftList;
        this.$petNftId = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new MainHomeViewModel$launchPetBuild$1$slot$1(this.$resultP, this.$petNftId, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PetNft petNft;
        List<EntryInfo> entryInfo;
        Integer level;
        List<PetNft> items;
        Object next;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        int iIntValue = 0;
        try {
            PetNftList petNftList = this.$resultP;
            Object obj2 = null;
            if (petNftList == null || (items = petNftList.getItems()) == null) {
                petNft = null;
            } else {
                long j10 = this.$petNftId;
                Iterator<T> it = items.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Long petNftId = ((PetNft) next).getPetNftId();
                    if (petNftId != null && petNftId.longValue() == j10) {
                        break;
                    }
                }
                petNft = (PetNft) next;
            }
            if (petNft != null && (entryInfo = petNft.getEntryInfo()) != null) {
                Iterator<T> it2 = entryInfo.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    Integer entryId = ((EntryInfo) next2).getEntryId();
                    if (entryId != null && entryId.intValue() == 107) {
                        obj2 = next2;
                        break;
                    }
                }
                EntryInfo entryInfo2 = (EntryInfo) obj2;
                if (entryInfo2 != null && (level = entryInfo2.getLevel()) != null) {
                    iIntValue = level.intValue();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return pb.a.boxInt(iIntValue);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Integer> eVar) {
        return ((MainHomeViewModel$launchPetBuild$1$slot$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
