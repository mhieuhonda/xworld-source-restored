package io.adjoe.sdk.custom;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u0004\u0010\tB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u0004\u0010\nR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR4\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimePayoutError;", "", "", "reason", "<init>", "(I)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "(Ljava/lang/Exception;)V", "(ILjava/lang/Exception;)V", "<set-?>", "a", "I", "getReason", "()I", "b", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimePayoutError {
    public static final int NOT_ENOUGH_COINS = 400;
    public static final int TOS_NOT_ACCEPTED = 1;
    public static final int UNKNOWN = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int reason;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Exception exception;

    public PlaytimePayoutError(int i10) {
        this.reason = i10;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final int getReason() {
        return this.reason;
    }

    public PlaytimePayoutError(Exception exc) {
        this.exception = exc;
    }

    public PlaytimePayoutError(int i10, Exception exc) {
        this.reason = i10;
        this.exception = exc;
    }
}
