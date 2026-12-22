package io.adjoe.foundation;

import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class H extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K f26920a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k10) {
        super(1);
        this.f26920a = k10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26920a.invoke(new PasskeyException(null, it, 1, null));
        return Unit.INSTANCE;
    }
}
