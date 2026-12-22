package io.adjoe.sdk.connect;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/adjoe/sdk/connect/RewardsConnectRegistrationFailureException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "(Ljava/lang/Throwable;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RewardsConnectRegistrationFailureException extends Exception {
    /* JADX WARN: Multi-variable type inference failed */
    public RewardsConnectRegistrationFailureException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public RewardsConnectRegistrationFailureException(Throwable th2) {
        super(th2);
    }

    public /* synthetic */ RewardsConnectRegistrationFailureException(Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : th2);
    }
}
