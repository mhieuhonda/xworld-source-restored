package io.adjoe.logging;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.foundation.A0;
import io.adjoe.foundation.AbstractC1110d0;
import io.adjoe.foundation.C0;
import io.adjoe.foundation.C1137r0;
import io.adjoe.foundation.C1141t0;
import io.adjoe.foundation.C1143u0;
import io.adjoe.foundation.C1147w0;
import io.adjoe.foundation.C1149x0;
import io.adjoe.foundation.C1151y0;
import io.adjoe.foundation.I0;
import io.adjoe.foundation.W0;
import io.adjoe.foundation.X0;
import io.adjoe.foundation.Y0;
import io.adjoe.foundation.Z0;
import io.adjoe.foundation.a1;
import io.adjoe.foundation.b1;
import io.adjoe.foundation.d1;
import io.adjoe.foundation.e1;
import io.adjoe.foundation.h1;
import io.adjoe.foundation.i1;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.joshi.Joshi;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import io.adjoe.utils.ActivityTracker;
import io.adjoe.utils.ShakeDetector;
import kotlin.Metadata;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/adjoe/logging/SDKLoggingService;", "", "Lio/adjoe/joshi/Joshi;", "joshi", "Lio/adjoe/johttp/JoHttp;", "joHttp", "Landroid/content/Context;", "appContext", "Lio/adjoe/executor/JoExecutorScope;", "executorScope", "Lio/adjoe/internal/lifecycle/AppStateNotifier;", "appStateNotifier", "Lio/adjoe/logging/SDKLoggingRemoteConfigProvider;", "sdkLoggingRemoteConfigProvider", "Lio/adjoe/logging/SDKLoggingMetadataProvider;", "sdkLoggingMetadataProvider", "Lio/adjoe/logger/LogConfig;", "logConfig", "Lio/adjoe/utils/ActivityTracker;", "activityTracker", "<init>", "(Lio/adjoe/joshi/Joshi;Lio/adjoe/johttp/JoHttp;Landroid/content/Context;Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/internal/lifecycle/AppStateNotifier;Lio/adjoe/logging/SDKLoggingRemoteConfigProvider;Lio/adjoe/logging/SDKLoggingMetadataProvider;Lio/adjoe/logger/LogConfig;Lio/adjoe/utils/ActivityTracker;)V", "Lio/adjoe/logger/JoeLogger$LogItem;", "logItem", "", "recordLog", "(Lio/adjoe/logger/JoeLogger$LogItem;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSDKLoggingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SDKLoggingService.kt\nio/adjoe/logging/SDKLoggingService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class SDKLoggingService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Joshi f27230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JoHttp f27231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f27232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JoExecutorScope f27233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppStateNotifier f27234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SDKLoggingRemoteConfigProvider f27235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SDKLoggingMetadataProvider f27236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LogConfig f27237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ActivityTracker f27238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f27239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile C1147w0 f27240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f27241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f27242m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f27243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f27244o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f27245p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i f27246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i f27247r;

    public SDKLoggingService(@NotNull Joshi joshi, @NotNull JoHttp joHttp, @NotNull Context appContext, @NotNull JoExecutorScope executorScope, @NotNull AppStateNotifier appStateNotifier, @NotNull SDKLoggingRemoteConfigProvider sdkLoggingRemoteConfigProvider, @NotNull SDKLoggingMetadataProvider sdkLoggingMetadataProvider, LogConfig logConfig, @NotNull ActivityTracker activityTracker) {
        Intrinsics.checkNotNullParameter(joshi, "joshi");
        Intrinsics.checkNotNullParameter(joHttp, "joHttp");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(executorScope, "executorScope");
        Intrinsics.checkNotNullParameter(appStateNotifier, "appStateNotifier");
        Intrinsics.checkNotNullParameter(sdkLoggingRemoteConfigProvider, "sdkLoggingRemoteConfigProvider");
        Intrinsics.checkNotNullParameter(sdkLoggingMetadataProvider, "sdkLoggingMetadataProvider");
        Intrinsics.checkNotNullParameter(activityTracker, "activityTracker");
        this.f27230a = joshi;
        this.f27231b = joHttp;
        this.f27232c = appContext;
        this.f27233d = executorScope;
        this.f27234e = appStateNotifier;
        this.f27235f = sdkLoggingRemoteConfigProvider;
        this.f27236g = sdkLoggingMetadataProvider;
        this.f27237h = logConfig;
        this.f27238i = activityTracker;
        this.f27239j = j.lazy(new b1(this));
        this.f27241l = j.lazy(new d1(this));
        this.f27242m = j.lazy(new Y0(this));
        this.f27243n = j.lazy(new e1(this));
        this.f27244o = j.lazy(new X0(this));
        this.f27245p = j.lazy(new a1(this));
        this.f27246q = j.lazy(new Z0(this));
        this.f27247r = j.lazy(new i1(this));
        appStateNotifier.onStateChange(new W0(this));
    }

    public static final C1137r0 access$getLogBackendSender(SDKLoggingService sDKLoggingService) {
        return (C1137r0) sDKLoggingService.f27244o.getValue();
    }

    public static final C1143u0 access$getLogDiskWriter(SDKLoggingService sDKLoggingService) {
        return (C1143u0) sDKLoggingService.f27242m.getValue();
    }

    public static final C1149x0 access$getLogEscalationWatcher(SDKLoggingService sDKLoggingService) {
        return (C1149x0) sDKLoggingService.f27246q.getValue();
    }

    public static final C1151y0 access$getLogFileExporter(SDKLoggingService sDKLoggingService) {
        return (C1151y0) sDKLoggingService.f27245p.getValue();
    }

    public static final A0 access$getLogFileRotator(SDKLoggingService sDKLoggingService) {
        return (A0) sDKLoggingService.f27239j.getValue();
    }

    public static final C0 access$getLogFileStore(SDKLoggingService sDKLoggingService) {
        return (C0) sDKLoggingService.f27241l.getValue();
    }

    public static final I0 access$getLogRepository(SDKLoggingService sDKLoggingService) {
        return (I0) sDKLoggingService.f27243n.getValue();
    }

    public static final ShakeDetector access$getShakeDetector(SDKLoggingService sDKLoggingService) {
        return (ShakeDetector) sDKLoggingService.f27247r.getValue();
    }

    public static final C1147w0 access$resolveLogEncryptor(SDKLoggingService sDKLoggingService) {
        C1147w0 c1147w0;
        C1147w0 c1147w02 = sDKLoggingService.f27240k;
        if (c1147w02 != null) {
            return c1147w02;
        }
        if (!sDKLoggingService.f27235f.getEnableSoftwareLogging()) {
            return null;
        }
        synchronized (sDKLoggingService) {
            c1147w0 = sDKLoggingService.f27240k;
            if (c1147w0 == null) {
                C1147w0 c1147w03 = new C1147w0(AbstractC1110d0.a(sDKLoggingService.f27232c));
                sDKLoggingService.f27240k = c1147w03;
                c1147w0 = c1147w03;
            }
        }
        return c1147w0;
    }

    public final void recordLog(@NotNull JoeLogger.LogItem logItem) {
        Intrinsics.checkNotNullParameter(logItem, "logItem");
        C1143u0 c1143u0 = (C1143u0) this.f27242m.getValue();
        h1 onFinish = new h1(this);
        c1143u0.getClass();
        Intrinsics.checkNotNullParameter(logItem, "logItem");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        c1143u0.f27103d.io(new C1141t0(c1143u0, logItem, onFinish));
    }

    public /* synthetic */ SDKLoggingService(Joshi joshi, JoHttp joHttp, Context context, JoExecutorScope joExecutorScope, AppStateNotifier appStateNotifier, SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider, SDKLoggingMetadataProvider sDKLoggingMetadataProvider, LogConfig logConfig, ActivityTracker activityTracker, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(joshi, joHttp, context, joExecutorScope, appStateNotifier, sDKLoggingRemoteConfigProvider, sDKLoggingMetadataProvider, (i10 & 128) != 0 ? null : logConfig, activityTracker);
    }
}
