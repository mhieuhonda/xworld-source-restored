package pro.xworld.app.ui.main;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.net.bean.AiBuildList;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainHomeViewModel.kt\npro/xworld/app/ui/main/MainHomeViewModel$getNftStatus$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n774#2:851\n865#2,2:852\n1#3:854\n*S KotlinDebug\n*F\n+ 1 MainHomeViewModel.kt\npro/xworld/app/ui/main/MainHomeViewModel$getNftStatus$2\n*L\n644#1:851\n644#1:852,2\n*E\n"})
@pb.d(c = "pro.xworld.app.ui.main.MainHomeViewModel$getNftStatus$2", f = "MainHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class MainHomeViewModel$getNftStatus$2 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Integer>, Object> {
    final /* synthetic */ AiBuildList $result;
    final /* synthetic */ int $slot;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainHomeViewModel$getNftStatus$2(AiBuildList aiBuildList, int i10, kotlin.coroutines.e<? super MainHomeViewModel$getNftStatus$2> eVar) {
        super(2, eVar);
        this.$result = aiBuildList;
        this.$slot = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new MainHomeViewModel$getNftStatus$2(this.$result, this.$slot, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto La6
            kotlin.l.throwOnFailure(r7)
            r7 = 0
            pro.xworld.app.net.bean.AiBuildList r0 = r6.$result     // Catch: java.lang.Exception -> L44
            java.util.List r0 = r0.getItems()     // Catch: java.lang.Exception -> L44
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L47
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> L44
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L44
            r3.<init>()     // Catch: java.lang.Exception -> L44
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L44
        L20:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Exception -> L44
            if (r4 == 0) goto L48
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Exception -> L44
            r5 = r4
            pro.xworld.app.net.bean.AiBuild r5 = (pro.xworld.app.net.bean.AiBuild) r5     // Catch: java.lang.Exception -> L44
            pro.xworld.app.net.bean.MiningInfo r5 = r5.getMiningInfo()     // Catch: java.lang.Exception -> L44
            if (r5 == 0) goto L20
            java.lang.Integer r5 = r5.getStatus()     // Catch: java.lang.Exception -> L44
            if (r5 != 0) goto L3a
            goto L20
        L3a:
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L44
            if (r5 != r2) goto L20
            r3.add(r4)     // Catch: java.lang.Exception -> L44
            goto L20
        L44:
            r0 = move-exception
            goto L9e
        L47:
            r3 = r1
        L48:
            if (r3 == 0) goto L4f
            int r0 = r3.size()     // Catch: java.lang.Exception -> L44
            goto L50
        L4f:
            r0 = r7
        L50:
            pro.xworld.app.net.bean.AiBuildList r3 = r6.$result     // Catch: java.lang.Exception -> L44
            java.util.List r3 = r3.getItems()     // Catch: java.lang.Exception -> L44
            if (r3 == 0) goto L81
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Exception -> L44
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Exception -> L44
        L5e:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Exception -> L44
            if (r4 == 0) goto L7f
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Exception -> L44
            r5 = r4
            pro.xworld.app.net.bean.AiBuild r5 = (pro.xworld.app.net.bean.AiBuild) r5     // Catch: java.lang.Exception -> L44
            pro.xworld.app.net.bean.MiningInfo r5 = r5.getMiningInfo()     // Catch: java.lang.Exception -> L44
            if (r5 == 0) goto L5e
            java.lang.Integer r5 = r5.getStatus()     // Catch: java.lang.Exception -> L44
            if (r5 != 0) goto L78
            goto L5e
        L78:
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L44
            if (r5 != 0) goto L5e
            r1 = r4
        L7f:
            pro.xworld.app.net.bean.AiBuild r1 = (pro.xworld.app.net.bean.AiBuild) r1     // Catch: java.lang.Exception -> L44
        L81:
            if (r0 <= 0) goto L85
            r3 = r2
            goto L86
        L85:
            r3 = r7
        L86:
            if (r1 == 0) goto L8f
            int r1 = r6.$slot     // Catch: java.lang.Exception -> L44
            int r1 = r1 + r2
            if (r1 <= r0) goto L8f
            r0 = r2
            goto L90
        L8f:
            r0 = r7
        L90:
            if (r3 == 0) goto L96
            if (r0 == 0) goto L96
            r7 = 3
            goto La1
        L96:
            if (r3 == 0) goto L9a
            r7 = 2
            goto La1
        L9a:
            if (r0 == 0) goto La1
            r7 = r2
            goto La1
        L9e:
            r0.printStackTrace()
        La1:
            java.lang.Integer r7 = pb.a.boxInt(r7)
            return r7
        La6:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.ui.main.MainHomeViewModel$getNftStatus$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Integer> eVar) {
        return ((MainHomeViewModel$getNftStatus$2) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
