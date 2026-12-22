package io.adjoe.foundation;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.joshi.Joshi;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1143u0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Time f27099g = TimeKt.hours(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Joshi f27100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0 f27101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f27102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JoExecutorScope f27103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SDKLoggingRemoteConfigProvider f27104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Time f27105f;

    public C1143u0(Joshi joshi, A0 logFileRotator, C0 logFileStore, JoExecutorScope executorScope, SDKLoggingRemoteConfigProvider sdkLoggingRemoteConfigProvider) {
        Intrinsics.checkNotNullParameter(joshi, "joshi");
        Intrinsics.checkNotNullParameter(logFileRotator, "logFileRotator");
        Intrinsics.checkNotNullParameter(logFileStore, "logFileStore");
        Intrinsics.checkNotNullParameter(executorScope, "executorScope");
        Intrinsics.checkNotNullParameter(sdkLoggingRemoteConfigProvider, "sdkLoggingRemoteConfigProvider");
        this.f27100a = joshi;
        this.f27101b = logFileRotator;
        this.f27102c = logFileStore;
        this.f27103d = executorScope;
        this.f27104e = sdkLoggingRemoteConfigProvider;
    }

    public final void a() {
        this.f27105f = null;
        for (String fileName : this.f27101b.b()) {
            C0 c02 = this.f27102c;
            synchronized (c02) {
                try {
                    Intrinsics.checkNotNullParameter(fileName, "fileName");
                    String str = (String) c02.f26904f.get(fileName);
                    if (str != null && str.length() > 0) {
                        c02.a();
                    }
                    File file = new File(c02.f26899a.getFilesDir(), fileName);
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
