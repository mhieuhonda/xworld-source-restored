package app.cash.sqldelight;

import app.cash.sqldelight.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements i, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a f16004a;

    public j(@NotNull k.a transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.f16004a = transaction;
    }

    @Override // app.cash.sqldelight.i, app.cash.sqldelight.n
    public void afterCommit(@NotNull Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f16004a.afterCommit(function);
    }

    @Override // app.cash.sqldelight.i, app.cash.sqldelight.n
    public void afterRollback(@NotNull Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f16004a.afterRollback(function);
    }

    @NotNull
    public final k.a getTransaction() {
        return this.f16004a;
    }

    @Override // app.cash.sqldelight.i
    @NotNull
    public Void rollback() throws RollbackException {
        this.f16004a.checkThreadConfinement$runtime();
        throw new RollbackException(null, 1, null);
    }

    @Override // app.cash.sqldelight.h
    public <R> Object transaction(@NotNull Function2<? super h, ? super kotlin.coroutines.e<? super R>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super R> eVar) {
        l transacter$runtime = this.f16004a.getTransacter$runtime();
        Intrinsics.checkNotNull(transacter$runtime, "null cannot be cast to non-null type app.cash.sqldelight.SuspendingTransacter");
        return ((g) transacter$runtime).transactionWithResult(false, function2, eVar);
    }

    @Override // app.cash.sqldelight.i
    public Object transactionWithResult(@NotNull Function2<? super i, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        l transacter$runtime = this.f16004a.getTransacter$runtime();
        Intrinsics.checkNotNull(transacter$runtime, "null cannot be cast to non-null type app.cash.sqldelight.SuspendingTransacter");
        Object objTransaction = ((g) transacter$runtime).transaction(false, function2, eVar);
        return objTransaction == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objTransaction : Unit.INSTANCE;
    }

    @Override // app.cash.sqldelight.h
    @NotNull
    public Void rollback(Object obj) throws RollbackException {
        this.f16004a.checkThreadConfinement$runtime();
        throw new RollbackException(obj);
    }
}
