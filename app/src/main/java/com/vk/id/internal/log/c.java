package com.vk.id.internal.log;

import com.vk.id.internal.log.LogEngine;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements ta.a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LogEngine f23761b;

    public c(@NotNull String tag, @NotNull LogEngine logEngine) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(logEngine, "logEngine");
        this.f23760a = tag;
        this.f23761b = logEngine;
    }

    @Override // ta.a
    public void debug(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f23761b.log(LogEngine.LogLevel.DEBUG, this.f23760a, message, null);
    }

    @Override // ta.a
    public void error(@NotNull String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f23761b.log(LogEngine.LogLevel.ERROR, this.f23760a, message, th2);
    }

    @Override // ta.a
    public void info(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f23761b.log(LogEngine.LogLevel.INFO, this.f23760a, message, null);
    }
}
