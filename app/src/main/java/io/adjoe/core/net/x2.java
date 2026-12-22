package io.adjoe.core.net;

import io.adjoe.joshi.Joshi;
import io.adjoe.utils.Time;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class x2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x2 f26713a = new x2();

    public x2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new Joshi.Builder().add(Time.JsonAdapter.INSTANCE).build();
    }
}
