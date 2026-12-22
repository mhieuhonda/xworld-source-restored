package io.adjoe.foundation;

import android.os.CancellationSignal;
import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class L extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f26932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Lambda f26933b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L(CancellationSignal cancellationSignal, Function1 function1) {
        super(0);
        this.f26932a = cancellationSignal;
        this.f26933b = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f26932a.cancel();
        this.f26933b.invoke(new PasskeyException("User canceled.", null, 2, null));
        return Unit.INSTANCE;
    }
}
