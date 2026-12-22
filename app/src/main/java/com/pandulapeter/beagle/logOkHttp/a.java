package com.pandulapeter.beagle.logOkHttp;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements f8.a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BeagleOkHttpLoggerImplementation f19715a = new BeagleOkHttpLoggerImplementation();

    @Override // f8.a
    public void clearNetworkLogEntries() {
        this.f19715a.clearNetworkLogEntries();
    }

    @Override // f8.a
    public Object getLogger() {
        return this.f19715a.getLogger();
    }

    @Override // f8.a
    public void logNetwork(boolean z10, @NotNull String url, String str, List<String> list, Long l10, long j10, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f19715a.logNetwork(z10, url, str, list, l10, j10, id2);
    }

    @Override // f8.a
    public void register(@NotNull Function1<? super g8.a, Unit> onNewLog, @NotNull Function0<Unit> clearLogs) {
        Intrinsics.checkNotNullParameter(onNewLog, "onNewLog");
        Intrinsics.checkNotNullParameter(clearLogs, "clearLogs");
        this.f19715a.register(onNewLog, clearLogs);
    }
}
