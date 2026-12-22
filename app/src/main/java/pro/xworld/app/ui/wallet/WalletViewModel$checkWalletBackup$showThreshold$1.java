package pro.xworld.app.ui.wallet;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "pro.xworld.app.ui.wallet.WalletViewModel$checkWalletBackup$showThreshold$1", f = "WalletViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class WalletViewModel$checkWalletBackup$showThreshold$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Boolean>, Object> {
    int label;

    public WalletViewModel$checkWalletBackup$showThreshold$1(kotlin.coroutines.e<? super WalletViewModel$checkWalletBackup$showThreshold$1> eVar) {
        super(2, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new WalletViewModel$checkWalletBackup$showThreshold$1(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        return pb.a.boxBoolean(v2.INSTANCE.getNormalInstance().getInt(v2.SHOW_BACKUP_DAY) == Calendar.getInstance().get(6));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Boolean> eVar) {
        return ((WalletViewModel$checkWalletBackup$showThreshold$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
