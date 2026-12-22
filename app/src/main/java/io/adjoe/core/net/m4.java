package io.adjoe.core.net;

import io.adjoe.passkey.LoginFinish;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class m4 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f26318a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(k4 k4Var) {
        super(1);
        this.f26318a = k4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoginFinish it = (LoginFinish) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26318a.invoke();
        return Unit.INSTANCE;
    }
}
