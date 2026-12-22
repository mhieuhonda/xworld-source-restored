package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.passkey.api.RegistrationFinishRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1135q extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RegistrationFinishRequest f27066a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1135q(RegistrationFinishRequest registrationFinishRequest) {
        super(1);
        this.f27066a = registrationFinishRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.BodyBuilder body = (Request.BodyBuilder) obj;
        Intrinsics.checkNotNullParameter(body, "$this$body");
        body.json(this.f27066a, RegistrationFinishRequest.class);
        return Unit.INSTANCE;
    }
}
