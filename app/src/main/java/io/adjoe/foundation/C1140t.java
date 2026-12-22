package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1140t extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f27092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U f27093b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1140t(G g10, U u10) {
        super(1);
        this.f27092a = g10;
        this.f27093b = u10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JoeLogger.Log logWarn;
        JoeLogger.Log logWithTag;
        JoeLogger.Log logWithError;
        HttpError it = (HttpError) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JoeLogger joeLogger = this.f27092a.f26917b;
        if (joeLogger != null && (logWarn = joeLogger.warn("Registration finish failed")) != null && (logWithTag = logWarn.withTag(AbstractC1106b0.f27002a, AbstractC1106b0.f27004c)) != null && (logWithError = logWithTag.withError(it)) != null) {
            logWithError.log();
        }
        this.f27093b.invoke(it);
        return Unit.INSTANCE;
    }
}
