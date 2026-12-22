package app.cash.sqldelight;

import app.cash.sqldelight.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements p, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a f16016a;

    public q(@NotNull k.a transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.f16016a = transaction;
    }

    @Override // app.cash.sqldelight.p, app.cash.sqldelight.n
    public void afterCommit(@NotNull Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f16016a.afterCommit(function);
    }

    @Override // app.cash.sqldelight.p, app.cash.sqldelight.n
    public void afterRollback(@NotNull Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f16016a.afterRollback(function);
    }

    @NotNull
    public final k.a getTransaction() {
        return this.f16016a;
    }

    @Override // app.cash.sqldelight.p
    @NotNull
    public Void rollback() throws RollbackException {
        this.f16016a.checkThreadConfinement$runtime();
        throw new RollbackException(null, 1, null);
    }

    @Override // app.cash.sqldelight.p
    /* JADX INFO: renamed from: transaction, reason: collision with other method in class */
    public void mo3816transaction(@NotNull Function1<? super p, Unit> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        l transacter$runtime = this.f16016a.getTransacter$runtime();
        Intrinsics.checkNotNull(transacter$runtime, "null cannot be cast to non-null type app.cash.sqldelight.Transacter");
        ((k) transacter$runtime).transaction(false, body);
    }

    @Override // app.cash.sqldelight.o
    public <R> R transaction(@NotNull Function1<? super o, ? extends R> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        l transacter$runtime = this.f16016a.getTransacter$runtime();
        Intrinsics.checkNotNull(transacter$runtime, "null cannot be cast to non-null type app.cash.sqldelight.Transacter");
        return (R) ((k) transacter$runtime).transactionWithResult(false, body);
    }

    @Override // app.cash.sqldelight.o
    @NotNull
    public Void rollback(Object obj) throws RollbackException {
        this.f16016a.checkThreadConfinement$runtime();
        throw new RollbackException(obj);
    }
}
