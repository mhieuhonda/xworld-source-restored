package io.adjoe.core.net;

import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class mg extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ng f26346a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg(ng ngVar) {
        super(1);
        this.f26346a = ngVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Time time = (Time) obj;
        this.f26346a.getClass();
        return Boolean.valueOf((time != null ? TimeKt.now().toMinutes() - time.toMinutes() : -1L) < 30);
    }
}
