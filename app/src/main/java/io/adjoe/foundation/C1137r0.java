package io.adjoe.foundation;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.LogConfig;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.adjoe.foundation.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1137r0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Time f27072m = TimeKt.minutes(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LogConfig f27073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f27074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JoExecutorScope f27075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A0 f27076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1151y0 f27077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1118h0 f27078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SDKLoggingRemoteConfigProvider f27079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I0 f27080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1128m0 f27081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Time f27082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f27083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f27084l;

    public C1137r0(LogConfig logConfig, C0 logFileStore, JoExecutorScope executorScope, A0 logFileRotator, C1151y0 logFileExporter, C1118h0 logBackendEncryptor, SDKLoggingRemoteConfigProvider sdkLoggingRemoteConfigProvider, I0 logRepository, C1128m0 logBackendEntriesMapper) {
        Intrinsics.checkNotNullParameter(logFileStore, "logFileStore");
        Intrinsics.checkNotNullParameter(executorScope, "executorScope");
        Intrinsics.checkNotNullParameter(logFileRotator, "logFileRotator");
        Intrinsics.checkNotNullParameter(logFileExporter, "logFileExporter");
        Intrinsics.checkNotNullParameter(logBackendEncryptor, "logBackendEncryptor");
        Intrinsics.checkNotNullParameter(sdkLoggingRemoteConfigProvider, "sdkLoggingRemoteConfigProvider");
        Intrinsics.checkNotNullParameter(logRepository, "logRepository");
        Intrinsics.checkNotNullParameter(logBackendEntriesMapper, "logBackendEntriesMapper");
        this.f27073a = logConfig;
        this.f27074b = logFileStore;
        this.f27075c = executorScope;
        this.f27076d = logFileRotator;
        this.f27077e = logFileExporter;
        this.f27078f = logBackendEncryptor;
        this.f27079g = sdkLoggingRemoteConfigProvider;
        this.f27080h = logRepository;
        this.f27081i = logBackendEntriesMapper;
        this.f27083k = new AtomicBoolean(false);
        this.f27084l = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r18) {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.foundation.C1137r0.a(boolean):void");
    }

    public final void a(LinkedHashMap linkedHashMap) {
        Unit unit;
        if (this.f27083k.getAndSet(true)) {
            this.f27084l.set(true);
            return;
        }
        C1134p0 c1134p0 = new C1134p0(this);
        C0 c02 = this.f27074b;
        synchronized (c02) {
            c02.f26905g.set(true);
        }
        try {
            C1118h0 c1118h0 = this.f27078f;
            byte[] bytes = this.f27081i.a(linkedHashMap).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            this.f27080h.a(c1118h0.a(bytes), new C1130n0(this, linkedHashMap, c1134p0), new C1132o0(this, c1134p0));
        } catch (Exception e10) {
            c1134p0.invoke();
            LogConfig logConfig = this.f27073a;
            if (logConfig == null || logConfig.getLogger() == null) {
                unit = null;
            } else {
                this.f27073a.getLogger().warn("Failed to encrypt logs for sending.").withTag(this.f27073a.getLogTag()).withError(e10).log();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                e10.printStackTrace();
            }
        }
    }
}
