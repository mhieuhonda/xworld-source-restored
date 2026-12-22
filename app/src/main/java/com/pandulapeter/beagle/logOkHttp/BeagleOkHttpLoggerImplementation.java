package com.pandulapeter.beagle.logOkHttp;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class BeagleOkHttpLoggerImplementation implements f8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f19712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function0 f19713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f19714c = j.lazy(new Function0<b>() { // from class: com.pandulapeter.beagle.logOkHttp.BeagleOkHttpLoggerImplementation$logger$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final b invoke() {
            return new b();
        }
    });

    @Override // f8.a
    public void clearNetworkLogEntries() {
        Function0 function0 = this.f19713b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // f8.a
    public void logNetwork(boolean z10, @NotNull String url, String str, List<String> list, Long l10, long j10, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id2, "id");
        Function1 function1 = this.f19712a;
        if (function1 != null) {
            if (list == null) {
                list = f0.emptyList();
            }
            function1.invoke(new g8.a(id2, z10, url, str, list, l10, j10));
        }
    }

    @Override // f8.a
    public void register(@NotNull Function1<? super g8.a, Unit> onNewLog, @NotNull Function0<Unit> clearLogs) {
        Intrinsics.checkNotNullParameter(onNewLog, "onNewLog");
        Intrinsics.checkNotNullParameter(clearLogs, "clearLogs");
        this.f19712a = onNewLog;
        this.f19713b = clearLogs;
    }

    @Override // f8.a
    @NotNull
    public Interceptor getLogger() {
        return (Interceptor) this.f19714c.getValue();
    }
}
