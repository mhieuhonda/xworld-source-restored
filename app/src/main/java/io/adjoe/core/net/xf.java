package io.adjoe.core.net;

import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Timer;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f26733a = f7.f26068j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Handler f26734b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mf f26735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Timer f26736d;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f26735c = new mf(new PriorityBlockingQueue(), new lf());
        f26736d = new Timer("adjoe-waiter-" + Thread.currentThread().getName());
    }

    public static void a(String str, FrameLayout frameLayout, String str2, String str3, String str4, String str5, pf pfVar, boolean z10, nf nfVar) {
        if (bd.a()) {
            f26735c.execute(new wf(str, frameLayout, str2, str3, str4, str5, pfVar, z10, nfVar));
        } else {
            ((JoeLogger) e7.f26033a.getValue()).warn("Tracking Link Loader Started on non-main process.").withTag(f26733a).log();
            nfVar.onError(str2);
        }
    }
}
