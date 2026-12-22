package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogLevel;
import io.adjoe.utils.EnvironmentKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class c7 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c7 f25949a = new c7();

    public c7() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JoeLogger.LogItem it = (JoeLogger.LogItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(EnvironmentKt.getDebug() || it.getLevel() == LogLevel.INFO);
    }
}
