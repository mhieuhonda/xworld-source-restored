package pro.xworld.app.ui.wallet;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.wallet.WalletViewModel$checkCreateLocal$hasAddress$1", f = "WalletViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class WalletViewModel$checkCreateLocal$hasAddress$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Boolean>, Object> {
    int label;

    public WalletViewModel$checkCreateLocal$hasAddress$1(kotlin.coroutines.e<? super WalletViewModel$checkCreateLocal$hasAddress$1> eVar) {
        super(2, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new WalletViewModel$checkCreateLocal$hasAddress$1(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        v2 v2Var = v2.INSTANCE;
        boolean z10 = false;
        if (v2Var.getNormalInstance().contains(v2.WALLET_ADDRESS) && (string = v2Var.getNormalInstance().getString(v2.WALLET_ADDRESS)) != null && string.length() != 0) {
            z10 = true;
        }
        return pb.a.boxBoolean(z10);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Boolean> eVar) {
        return ((WalletViewModel$checkCreateLocal$hasAddress$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
