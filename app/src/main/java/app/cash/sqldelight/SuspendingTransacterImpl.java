package app.cash.sqldelight;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SuspendingTransacterImpl extends BaseTransacterImpl implements g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendingTransacterImpl(@NotNull v6.d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    public static /* synthetic */ Object a(SuspendingTransacterImpl suspendingTransacterImpl, boolean z10, Function2 function2, kotlin.coroutines.e eVar) {
        Object objC = suspendingTransacterImpl.c(z10, function2, eVar);
        return objC == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(boolean r11, kotlin.jvm.functions.Function2 r12, kotlin.coroutines.e r13) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.sqldelight.SuspendingTransacterImpl.c(boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // app.cash.sqldelight.g
    public Object transaction(boolean z10, @NotNull Function2<? super i, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        return a(this, z10, function2, eVar);
    }

    @Override // app.cash.sqldelight.g
    public <R> Object transactionWithResult(boolean z10, @NotNull Function2<? super h, ? super kotlin.coroutines.e<? super R>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super R> eVar) {
        return c(z10, function2, eVar);
    }
}
