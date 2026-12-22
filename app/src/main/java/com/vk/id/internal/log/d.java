package com.vk.id.internal.log;

import com.vk.id.internal.log.LogEngine;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements LogEngine {

    @NotNull
    public static final d INSTANCE = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LogEngine f23762a = new b();
    public static final int $stable = 8;

    @NotNull
    public final ta.a createLoggerForTag$vkid_release(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new c(tag, this);
    }

    @Override // com.vk.id.internal.log.LogEngine
    public void log(@NotNull LogEngine.LogLevel logLevel, @NotNull String tag, @NotNull String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        f23762a.log(logLevel, tag, message, th2);
    }

    public final void setLogEngine$vkid_release(@NotNull LogEngine logEngine) {
        Intrinsics.checkNotNullParameter(logEngine, "logEngine");
        f23762a = logEngine;
    }
}
