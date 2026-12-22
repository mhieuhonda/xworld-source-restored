package t9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final app.cash.sqldelight.a f45998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final app.cash.sqldelight.a f45999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final app.cash.sqldelight.a f46000c;

    public c(@NotNull app.cash.sqldelight.a propertiesAdapter, @NotNull app.cash.sqldelight.a transport_typeAdapter, @NotNull app.cash.sqldelight.a scoped_propertiesAdapter) {
        Intrinsics.checkNotNullParameter(propertiesAdapter, "propertiesAdapter");
        Intrinsics.checkNotNullParameter(transport_typeAdapter, "transport_typeAdapter");
        Intrinsics.checkNotNullParameter(scoped_propertiesAdapter, "scoped_propertiesAdapter");
        this.f45998a = propertiesAdapter;
        this.f45999b = transport_typeAdapter;
        this.f46000c = scoped_propertiesAdapter;
    }

    @NotNull
    public final app.cash.sqldelight.a getPropertiesAdapter() {
        return this.f45998a;
    }

    @NotNull
    public final app.cash.sqldelight.a getScoped_propertiesAdapter() {
        return this.f46000c;
    }

    @NotNull
    public final app.cash.sqldelight.a getTransport_typeAdapter() {
        return this.f45999b;
    }
}
