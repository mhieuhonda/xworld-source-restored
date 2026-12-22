package io.adjoe.foundation;

import io.adjoe.logger.LogConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1132o0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1137r0 f27060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1134p0 f27061b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132o0(C1137r0 c1137r0, C1134p0 c1134p0) {
        super(1);
        this.f27060a = c1137r0;
        this.f27061b = c1134p0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        T0 networkException = (T0) obj;
        Intrinsics.checkNotNullParameter(networkException, "networkException");
        LogConfig logConfig = this.f27060a.f27073a;
        if (logConfig != null && logConfig.getLogger() != null) {
            C1137r0 c1137r0 = this.f27060a;
            c1137r0.f27073a.getLogger().warn("Failed to batch logs for sending.").withTag(c1137r0.f27073a.getLogTag()).withError(networkException).log();
        }
        this.f27061b.invoke();
        return Unit.INSTANCE;
    }
}
