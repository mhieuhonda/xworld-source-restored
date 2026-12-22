package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.monitoring.dto.BatchSDKMetricRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class O0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BatchSDKMetricRequest f26946a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(BatchSDKMetricRequest batchSDKMetricRequest) {
        super(1);
        this.f26946a = batchSDKMetricRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.BodyBuilder body = (Request.BodyBuilder) obj;
        Intrinsics.checkNotNullParameter(body, "$this$body");
        body.json(this.f26946a, BatchSDKMetricRequest.class);
        return Unit.INSTANCE;
    }
}
