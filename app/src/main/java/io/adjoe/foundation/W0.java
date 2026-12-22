package io.adjoe.foundation;

import io.adjoe.internal.lifecycle.AppState;
import io.adjoe.logging.SDKLoggingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class W0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SDKLoggingService f26981a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(SDKLoggingService sDKLoggingService) {
        super(1);
        this.f26981a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppState it = (AppState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = V0.f26977a[it.ordinal()];
        if (i10 == 1) {
            SDKLoggingService sDKLoggingService = this.f26981a;
            sDKLoggingService.f27233d.io(new j1(sDKLoggingService));
        } else if (i10 == 2) {
            SDKLoggingService sDKLoggingService2 = this.f26981a;
            sDKLoggingService2.f27233d.io(new k1(sDKLoggingService2));
        }
        return Unit.INSTANCE;
    }
}
