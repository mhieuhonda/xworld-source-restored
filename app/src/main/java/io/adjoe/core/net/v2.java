package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.imageloader.DefaultImageLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class v2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v2 f26639a = new v2();

    public v2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new DefaultImageLoader((JoExecutorScope) g9.f26138a.getValue());
    }
}
