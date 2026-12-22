package com.vk.id.internal.log;

import com.vk.id.internal.log.LogEngine;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements LogEngine {
    public static final int $stable = 0;

    @Override // com.vk.id.internal.log.LogEngine
    public void log(@NotNull LogEngine.LogLevel logLevel, @NotNull String tag, @NotNull String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
