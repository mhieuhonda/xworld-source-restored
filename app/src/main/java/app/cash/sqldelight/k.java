package app.cash.sqldelight;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface k extends l {

    public static abstract class a implements n {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16010f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public l f16012h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f16005a = w6.a.currentThreadId();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f16006b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f16007c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f16008d = new LinkedHashSet();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Set f16009e = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f16011g = true;

        @Override // app.cash.sqldelight.n
        public void afterCommit(@NotNull Function0<Unit> function) {
            Intrinsics.checkNotNullParameter(function, "function");
            checkThreadConfinement$runtime();
            this.f16006b.add(function);
        }

        @Override // app.cash.sqldelight.n
        public void afterRollback(@NotNull Function0<Unit> function) {
            Intrinsics.checkNotNullParameter(function, "function");
            checkThreadConfinement$runtime();
            this.f16007c.add(function);
        }

        public final void checkThreadConfinement$runtime() {
            if (this.f16005a != w6.a.currentThreadId()) {
                throw new IllegalStateException("Transaction objects (`TransactionWithReturn` and `TransactionWithoutReturn`) must be used\nonly within the transaction lambda scope.");
            }
        }

        public final a enclosingTransaction$runtime() {
            return getEnclosingTransaction();
        }

        @NotNull
        public abstract v6.b endTransaction(boolean z10);

        @NotNull
        public final v6.b endTransaction$runtime() {
            checkThreadConfinement$runtime();
            return endTransaction(this.f16010f && this.f16011g);
        }

        public final boolean getChildrenSuccessful$runtime() {
            return this.f16011g;
        }

        public abstract a getEnclosingTransaction();

        @NotNull
        public final Set<String> getPendingTables$runtime() {
            return this.f16009e;
        }

        @NotNull
        public final List<Function0<Unit>> getPostCommitHooks$runtime() {
            return this.f16006b;
        }

        @NotNull
        public final List<Function0<Unit>> getPostRollbackHooks$runtime() {
            return this.f16007c;
        }

        @NotNull
        public final Set<Integer> getRegisteredQueries$runtime() {
            return this.f16008d;
        }

        public final boolean getSuccessful$runtime() {
            return this.f16010f;
        }

        public final l getTransacter$runtime() {
            return this.f16012h;
        }

        public final void setChildrenSuccessful$runtime(boolean z10) {
            this.f16011g = z10;
        }

        public final void setSuccessful$runtime(boolean z10) {
            this.f16010f = z10;
        }

        public final void setTransacter$runtime(l lVar) {
            this.f16012h = lVar;
        }
    }

    void transaction(boolean z10, @NotNull Function1<? super p, Unit> function1);

    <R> R transactionWithResult(boolean z10, @NotNull Function1<? super o, ? extends R> function1);
}
