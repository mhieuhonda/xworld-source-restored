package u9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final app.cash.sqldelight.a f46684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final app.cash.sqldelight.a f46685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final app.cash.sqldelight.a f46686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final app.cash.sqldelight.a f46687d;

    public b(@NotNull app.cash.sqldelight.a chainsAdapter, @NotNull app.cash.sqldelight.a accountsAdapter, @NotNull app.cash.sqldelight.a methodsAdapter, @NotNull app.cash.sqldelight.a eventsAdapter) {
        Intrinsics.checkNotNullParameter(chainsAdapter, "chainsAdapter");
        Intrinsics.checkNotNullParameter(accountsAdapter, "accountsAdapter");
        Intrinsics.checkNotNullParameter(methodsAdapter, "methodsAdapter");
        Intrinsics.checkNotNullParameter(eventsAdapter, "eventsAdapter");
        this.f46684a = chainsAdapter;
        this.f46685b = accountsAdapter;
        this.f46686c = methodsAdapter;
        this.f46687d = eventsAdapter;
    }

    @NotNull
    public final app.cash.sqldelight.a getAccountsAdapter() {
        return this.f46685b;
    }

    @NotNull
    public final app.cash.sqldelight.a getChainsAdapter() {
        return this.f46684a;
    }

    @NotNull
    public final app.cash.sqldelight.a getEventsAdapter() {
        return this.f46687d;
    }

    @NotNull
    public final app.cash.sqldelight.a getMethodsAdapter() {
        return this.f46686c;
    }
}
