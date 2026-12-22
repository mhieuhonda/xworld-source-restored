package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class A extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f26891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S f26892b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(G g10, S s10) {
        super(1);
        this.f26891a = g10;
        this.f26892b = s10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JoeLogger.Log logWarn;
        JoeLogger.Log logWithTag;
        JoeLogger.Log logWithError;
        HttpError it = (HttpError) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JoeLogger joeLogger = this.f26891a.f26917b;
        if (joeLogger != null && (logWarn = joeLogger.warn("Login start failed")) != null && (logWithTag = logWarn.withTag(AbstractC1106b0.f27003b, AbstractC1106b0.f27004c)) != null && (logWithError = logWithTag.withError(it)) != null) {
            logWithError.log();
        }
        this.f26892b.invoke(it);
        return Unit.INSTANCE;
    }
}
