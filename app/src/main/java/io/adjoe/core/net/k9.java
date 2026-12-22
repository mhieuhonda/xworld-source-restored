package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.InitType;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.internal.DeviceStatusService;
import java.lang.Thread;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f26275a = f7.f26074p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f26276b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile s4 f26277c;

    public static void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                s4 s4Var = f26277c;
                if (s4Var != null) {
                    context.getApplicationContext().unbindService(s4Var);
                }
            } catch (Exception e10) {
                ((JoeLogger) e7.f26033a.getValue()).warn("Failed to unbind DeviceStatusService").withTag(f7.f26082x).withError(e10).log();
            }
            try {
                context.stopService(new Intent(context, (Class<?>) DeviceStatusService.class));
            } catch (Exception e11) {
                o.a(((JoeLogger) e7.f26033a.getValue()).warn("Failed to stop DeviceStatusService"), new LogTag[]{f7.f26082x}, e11);
            }
        } finally {
            f26277c = null;
        }
    }

    public static void a() {
        h9 h9Var = (h9) f26276b.poll();
        if (h9Var != null) {
            a(z3.a(), h9Var.f26177a, h9Var.f26178b, h9Var.f26180d, h9Var.f26179c, h9Var.f26181e);
        }
    }

    public static /* synthetic */ void a(Context context, String str, PlaytimeOptions playtimeOptions, InitType initType, PlaytimeInitialisationListener playtimeInitialisationListener, int i10) {
        if ((i10 & 4) != 0) {
            playtimeOptions = new PlaytimeOptions();
        }
        PlaytimeOptions playtimeOptions2 = playtimeOptions;
        if ((i10 & 16) != 0) {
            playtimeInitialisationListener = null;
        }
        a(context, str, playtimeOptions2, initType, playtimeInitialisationListener, (AsyncTimer) null);
    }

    public static final void a(PlaytimeOptions playtimeOptions, InitType initType, Function0 onSuccess, Function1 onFailure) {
        String sdkHash;
        Intrinsics.checkNotNullParameter(initType, "initType");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Context contextA = z3.a();
        if (playtimeOptions == null || (sdkHash = playtimeOptions.getSdkHash()) == null) {
            sdkHash = (String) ((cf) z3.Z.getValue()).a("h", String.class, null);
        }
        String str = sdkHash;
        String strA = ((r6) z3.f26781f.getValue()).f26524a.a();
        if (playtimeOptions != null) {
            playtimeOptions.setWrapper(strA);
        }
        a(contextA, str, playtimeOptions, initType, new i9(onSuccess, onFailure), 32);
    }

    public static void a(Context context, String str, PlaytimeOptions playtimeOptions, InitType initType, PlaytimeInitialisationListener playtimeInitialisationListener, AsyncTimer asyncTimer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initType, "initType");
        AppStateNotifier appStateNotifier = (AppStateNotifier) z3.J.getValue();
        g0 g0Var = appStateNotifier instanceof g0 ? (g0) appStateNotifier : null;
        if (g0Var != null) {
            g0Var.a();
        }
        if (asyncTimer == null) {
            if (initType == InitType.AUTO) {
                asyncTimer = ((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_AUTO_INIT);
            } else {
                asyncTimer = ((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_INIT);
            }
        }
        AsyncTimer asyncTimer2 = asyncTimer;
        if (!d6.f25987d.compareAndSet(false, true)) {
            ((JoeLogger) e7.f26033a.getValue()).debug("Already initializing. Queueing init request.").withTag(f26275a).log();
            f26276b.add(new h9(str, playtimeOptions, playtimeInitialisationListener, initType, asyncTimer2));
            return;
        }
        z3.a(context);
        String packageName = context.getPackageName();
        LogTag logTag = bd.f25909a;
        try {
            if (!Cif.a(packageName)) {
                bd.f25911c.set(packageName);
            }
            bd.f25910b.set(context.getPackageName());
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Exception while setting up package name"), new LogTag[]{bd.f25909a}, e10);
        }
        if (!bd.a()) {
            ((JoeLogger) e7.f26033a.getValue()).info("Init() Method should only run on the main process").withTag(f7.f26074p).log();
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(PlaytimeException.Errors.INIT_NOT_RUN_IN_MAIN.m4887getThrowable());
            }
            d6.f25987d.set(false);
            d6.f25988e.clear();
            asyncTimer2.cancel();
            a();
            return;
        }
        j9 listener = new j9(playtimeInitialisationListener);
        boolean z10 = d6.f25984a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        d6.f25988e.add(listener);
        cf cfVar = (cf) z3.Z.getValue();
        h6 h6Var = new h6(context, cfVar, initType, asyncTimer2);
        boolean z11 = initType == InitType.AUTO;
        LogTag logTag2 = io.adjoe.sdk.internal.o.f27854a;
        h6Var.f26173e = System.nanoTime();
        if (!d6.f25986c.get()) {
            cfVar.a("aj", UUID.randomUUID().toString());
        }
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (!(defaultUncaughtExceptionHandler instanceof y)) {
                y yVar = new y(defaultUncaughtExceptionHandler);
                Thread.setDefaultUncaughtExceptionHandler(yVar);
                y.f26737b = yVar;
            }
        } catch (Exception e11) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error in setupReporting"), new LogTag[]{f7.f26079u}, e11);
        }
        e6 t10 = e6.f26032a;
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        kotlin.i iVar2 = g9.f26138a;
        ((JoExecutorScope) iVar2.getValue()).cpu(t10);
        g6 t11 = new g6(h6Var);
        Intrinsics.checkNotNullParameter(t11, "t");
        ((JoExecutorScope) iVar2.getValue()).io(t11);
        f6 t12 = new f6(h6Var, z11, playtimeOptions, str);
        Intrinsics.checkNotNullParameter(t12, "t");
        ((JoExecutorScope) iVar2.getValue()).io(t12);
    }
}
