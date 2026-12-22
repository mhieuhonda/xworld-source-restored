package q9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final app.cash.sqldelight.a f43429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final app.cash.sqldelight.a f43430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final app.cash.sqldelight.a f43431c;

    public b(@NotNull app.cash.sqldelight.a chainsAdapter, @NotNull app.cash.sqldelight.a methodsAdapter, @NotNull app.cash.sqldelight.a eventsAdapter) {
        Intrinsics.checkNotNullParameter(chainsAdapter, "chainsAdapter");
        Intrinsics.checkNotNullParameter(methodsAdapter, "methodsAdapter");
        Intrinsics.checkNotNullParameter(eventsAdapter, "eventsAdapter");
        this.f43429a = chainsAdapter;
        this.f43430b = methodsAdapter;
        this.f43431c = eventsAdapter;
    }

    @NotNull
    public final app.cash.sqldelight.a getChainsAdapter() {
        return this.f43429a;
    }

    @NotNull
    public final app.cash.sqldelight.a getEventsAdapter() {
        return this.f43431c;
    }

    @NotNull
    public final app.cash.sqldelight.a getMethodsAdapter() {
        return this.f43430b;
    }
}
