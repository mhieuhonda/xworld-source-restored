package p9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final app.cash.sqldelight.a f37469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final app.cash.sqldelight.a f37470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final app.cash.sqldelight.a f37471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final app.cash.sqldelight.a f37472d;

    public b(@NotNull app.cash.sqldelight.a chainsAdapter, @NotNull app.cash.sqldelight.a accountsAdapter, @NotNull app.cash.sqldelight.a methodsAdapter, @NotNull app.cash.sqldelight.a eventsAdapter) {
        Intrinsics.checkNotNullParameter(chainsAdapter, "chainsAdapter");
        Intrinsics.checkNotNullParameter(accountsAdapter, "accountsAdapter");
        Intrinsics.checkNotNullParameter(methodsAdapter, "methodsAdapter");
        Intrinsics.checkNotNullParameter(eventsAdapter, "eventsAdapter");
        this.f37469a = chainsAdapter;
        this.f37470b = accountsAdapter;
        this.f37471c = methodsAdapter;
        this.f37472d = eventsAdapter;
    }

    @NotNull
    public final app.cash.sqldelight.a getAccountsAdapter() {
        return this.f37470b;
    }

    @NotNull
    public final app.cash.sqldelight.a getChainsAdapter() {
        return this.f37469a;
    }

    @NotNull
    public final app.cash.sqldelight.a getEventsAdapter() {
        return this.f37472d;
    }

    @NotNull
    public final app.cash.sqldelight.a getMethodsAdapter() {
        return this.f37471c;
    }
}
