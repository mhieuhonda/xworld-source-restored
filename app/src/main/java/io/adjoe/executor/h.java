package io.adjoe.executor;

import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AsyncCall f26876a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AsyncCall asyncCall) {
        super(0);
        this.f26876a = asyncCall;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f26876a.f26854g;
        if (function0 != null) {
            function0.invoke();
        } else {
            Function1 function1 = this.f26876a.f26853f;
            if (function1 != null) {
                function1.invoke(new TimeoutException("Timed out after " + this.f26876a.f26849b.toMillis() + "ms"));
            }
        }
        return Unit.INSTANCE;
    }
}
