package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.logging.backend.dto.BatchSDKLogsRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class E0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BatchSDKLogsRequest f26911a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(BatchSDKLogsRequest batchSDKLogsRequest) {
        super(1);
        this.f26911a = batchSDKLogsRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.BodyBuilder body = (Request.BodyBuilder) obj;
        Intrinsics.checkNotNullParameter(body, "$this$body");
        body.json(this.f26911a, BatchSDKLogsRequest.class);
        return Unit.INSTANCE;
    }
}
