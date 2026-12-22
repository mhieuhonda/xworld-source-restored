package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class f9 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f9 f26085a = new f9();

    public f9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return JoExecutorScope.Companion.create$default(JoExecutorScope.INSTANCE, "io.adjoe.playtime.EXEC", 0, e9.f26034a, 2, null);
    }
}
