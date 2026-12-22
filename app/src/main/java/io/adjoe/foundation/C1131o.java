package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1131o extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f27058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f27059b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131o(G g10, N n10) {
        super(1);
        this.f27058a = g10;
        this.f27059b = n10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JoeLogger.Log logWarn;
        JoeLogger.Log logWithTag;
        JoeLogger.Log logWithError;
        HttpError it = (HttpError) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JoeLogger joeLogger = this.f27058a.f26917b;
        if (joeLogger != null && (logWarn = joeLogger.warn("Login finish failed")) != null && (logWithTag = logWarn.withTag(AbstractC1106b0.f27003b, AbstractC1106b0.f27004c)) != null && (logWithError = logWithTag.withError(it)) != null) {
            logWithError.log();
        }
        this.f27059b.invoke(it);
        return Unit.INSTANCE;
    }
}
