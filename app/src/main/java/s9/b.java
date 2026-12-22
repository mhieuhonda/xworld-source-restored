package s9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final app.cash.sqldelight.a f45571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final app.cash.sqldelight.a f45572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final app.cash.sqldelight.a f45573c;

    public b(@NotNull app.cash.sqldelight.a chainsAdapter, @NotNull app.cash.sqldelight.a methodsAdapter, @NotNull app.cash.sqldelight.a eventsAdapter) {
        Intrinsics.checkNotNullParameter(chainsAdapter, "chainsAdapter");
        Intrinsics.checkNotNullParameter(methodsAdapter, "methodsAdapter");
        Intrinsics.checkNotNullParameter(eventsAdapter, "eventsAdapter");
        this.f45571a = chainsAdapter;
        this.f45572b = methodsAdapter;
        this.f45573c = eventsAdapter;
    }

    @NotNull
    public final app.cash.sqldelight.a getChainsAdapter() {
        return this.f45571a;
    }

    @NotNull
    public final app.cash.sqldelight.a getEventsAdapter() {
        return this.f45573c;
    }

    @NotNull
    public final app.cash.sqldelight.a getMethodsAdapter() {
        return this.f45572b;
    }
}
