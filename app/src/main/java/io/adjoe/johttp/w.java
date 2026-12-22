package io.adjoe.johttp;

import io.adjoe.utils.TimeKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f27218a = new w();

    public w() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return TimeKt.millis((long) (((Random.INSTANCE.nextDouble() * 0.4d) + 0.8d) * Math.min(250 << (((Number) obj).intValue() - 1), 5000L)));
    }
}
