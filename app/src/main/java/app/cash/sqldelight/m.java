package app.cash.sqldelight;

import app.cash.sqldelight.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends BaseTransacterImpl implements k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull v6.d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    public final Object a(boolean z10, Function1 function1) {
        Object objInvoke;
        k.a aVar = (k.a) getDriver().newTransaction().getValue();
        k.a aVarEnclosingTransaction$runtime = aVar.enclosingTransaction$runtime();
        if (aVarEnclosingTransaction$runtime != null && z10) {
            throw new IllegalStateException("Already in a transaction");
        }
        Throwable th2 = null;
        try {
            aVar.setTransacter$runtime(this);
            objInvoke = function1.invoke(new q(aVar));
            try {
                aVar.setSuccessful$runtime(true);
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Throwable th4) {
            objInvoke = null;
            th2 = th4;
        }
        aVar.endTransaction$runtime();
        return postTransactionCleanup(aVar, aVarEnclosingTransaction$runtime, th2, objInvoke);
    }

    @Override // app.cash.sqldelight.k
    public void transaction(boolean z10, @NotNull Function1<? super p, Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        a(z10, body);
    }

    @Override // app.cash.sqldelight.k
    public <R> R transactionWithResult(boolean z10, @NotNull Function1<? super o, ? extends R> bodyWithReturn) {
        Intrinsics.checkNotNullParameter(bodyWithReturn, "bodyWithReturn");
        return (R) a(z10, bodyWithReturn);
    }
}
