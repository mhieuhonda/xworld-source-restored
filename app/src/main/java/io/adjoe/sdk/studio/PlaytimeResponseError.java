package io.adjoe.sdk.studio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeResponseError;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "<init>", "(Ljava/lang/Exception;)V", "component1", "()Ljava/lang/Exception;", "copy", "(Ljava/lang/Exception;)Lio/adjoe/sdk/studio/PlaytimeResponseError;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Exception;", "getError", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeResponseError {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Exception error;

    public PlaytimeResponseError(@NotNull Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
    }

    public static /* synthetic */ PlaytimeResponseError copy$default(PlaytimeResponseError playtimeResponseError, Exception exc, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            exc = playtimeResponseError.error;
        }
        return playtimeResponseError.copy(exc);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    @NotNull
    public final PlaytimeResponseError copy(@NotNull Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return new PlaytimeResponseError(error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlaytimeResponseError) && Intrinsics.areEqual(this.error, ((PlaytimeResponseError) other).error);
    }

    @NotNull
    public final Exception getError() {
        return this.error;
    }

    public int hashCode() {
        return this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlaytimeResponseError(error=" + this.error + ')';
    }
}
