package io.adjoe.sdk;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0003\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012¨\u0006'"}, d2 = {"Lio/adjoe/sdk/PlaytimeStatusDetails;", "", "", "isFraud", "campaignsAvailable", "", "Lio/adjoe/sdk/PlaytimeCampaignsState;", "campaignsState", "", "testGroup", "<init>", "(ZZLjava/util/List;Ljava/lang/Integer;)V", "component1", "()Z", "component2", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/Integer;", "copy", "(ZZLjava/util/List;Ljava/lang/Integer;)Lio/adjoe/sdk/PlaytimeStatusDetails;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "getCampaignsAvailable", "c", "Ljava/util/List;", "getCampaignsState", "d", "Ljava/lang/Integer;", "getTestGroup", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeStatusDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final boolean isFraud;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final boolean campaignsAvailable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final List campaignsState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Integer testGroup;

    public PlaytimeStatusDetails(boolean z10, boolean z11, @NotNull List<? extends PlaytimeCampaignsState> campaignsState, Integer num) {
        Intrinsics.checkNotNullParameter(campaignsState, "campaignsState");
        this.isFraud = z10;
        this.campaignsAvailable = z11;
        this.campaignsState = campaignsState;
        this.testGroup = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaytimeStatusDetails copy$default(PlaytimeStatusDetails playtimeStatusDetails, boolean z10, boolean z11, List list, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = playtimeStatusDetails.isFraud;
        }
        if ((i10 & 2) != 0) {
            z11 = playtimeStatusDetails.campaignsAvailable;
        }
        if ((i10 & 4) != 0) {
            list = playtimeStatusDetails.campaignsState;
        }
        if ((i10 & 8) != 0) {
            num = playtimeStatusDetails.testGroup;
        }
        return playtimeStatusDetails.copy(z10, z11, list, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsFraud() {
        return this.isFraud;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCampaignsAvailable() {
        return this.campaignsAvailable;
    }

    @NotNull
    public final List<PlaytimeCampaignsState> component3() {
        return this.campaignsState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTestGroup() {
        return this.testGroup;
    }

    @NotNull
    public final PlaytimeStatusDetails copy(boolean isFraud, boolean campaignsAvailable, @NotNull List<? extends PlaytimeCampaignsState> campaignsState, Integer testGroup) {
        Intrinsics.checkNotNullParameter(campaignsState, "campaignsState");
        return new PlaytimeStatusDetails(isFraud, campaignsAvailable, campaignsState, testGroup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeStatusDetails)) {
            return false;
        }
        PlaytimeStatusDetails playtimeStatusDetails = (PlaytimeStatusDetails) other;
        return this.isFraud == playtimeStatusDetails.isFraud && this.campaignsAvailable == playtimeStatusDetails.campaignsAvailable && Intrinsics.areEqual(this.campaignsState, playtimeStatusDetails.campaignsState) && Intrinsics.areEqual(this.testGroup, playtimeStatusDetails.testGroup);
    }

    public final boolean getCampaignsAvailable() {
        return this.campaignsAvailable;
    }

    @NotNull
    public final List<PlaytimeCampaignsState> getCampaignsState() {
        return this.campaignsState;
    }

    public final Integer getTestGroup() {
        return this.testGroup;
    }

    public int hashCode() {
        int iHashCode = (this.campaignsState.hashCode() + ((androidx.compose.animation.f.a(this.campaignsAvailable) + (androidx.compose.animation.f.a(this.isFraud) * 31)) * 31)) * 31;
        Integer num = this.testGroup;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final boolean isFraud() {
        return this.isFraud;
    }

    @NotNull
    public String toString() {
        return "PlaytimeStatusDetails(isFraud=" + this.isFraud + ", campaignsAvailable=" + this.campaignsAvailable + ", campaignsState=" + this.campaignsState + ", testGroup=" + this.testGroup + ')';
    }
}
