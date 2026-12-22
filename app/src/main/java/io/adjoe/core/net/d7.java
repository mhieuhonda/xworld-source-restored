package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogcatLoggerKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class d7 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d7 f25989a = new d7();

    public d7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JoeLogger joeLogger = new JoeLogger(null, null, ((JoExecutorScope) g9.f26138a.getValue()).getCpu(), 3, null);
        LogcatLoggerKt.withLogCatLogging(joeLogger, f7.f26059a.getLabel(), c7.f25949a);
        return joeLogger;
    }
}
