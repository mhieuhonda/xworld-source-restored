package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.passkey.api.LoginFinishRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1125l extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoginFinishRequest f27040a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1125l(LoginFinishRequest loginFinishRequest) {
        super(1);
        this.f27040a = loginFinishRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.BodyBuilder body = (Request.BodyBuilder) obj;
        Intrinsics.checkNotNullParameter(body, "$this$body");
        body.json(this.f27040a, LoginFinishRequest.class);
        return Unit.INSTANCE;
    }
}
