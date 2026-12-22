package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class U extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f26966a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Function1 function1) {
        super(1);
        this.f26966a = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HttpError it = (HttpError) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26966a.invoke(new PasskeyException("Registration finish request failed", it));
        return Unit.INSTANCE;
    }
}
