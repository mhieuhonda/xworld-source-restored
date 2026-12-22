package io.adjoe.sdk.studio;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0003\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0004\u0010\b¨\u0006\u0018"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimePermissions;", "", "", "isTOSAccepted", "isUsagePermissionAccepted", "<init>", "(ZZ)V", "component1", "()Z", "component2", "copy", "(ZZ)Lio/adjoe/sdk/studio/PlaytimePermissions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimePermissions {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final boolean isTOSAccepted;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final boolean isUsagePermissionAccepted;

    public PlaytimePermissions(boolean z10, boolean z11) {
        this.isTOSAccepted = z10;
        this.isUsagePermissionAccepted = z11;
    }

    public static /* synthetic */ PlaytimePermissions copy$default(PlaytimePermissions playtimePermissions, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = playtimePermissions.isTOSAccepted;
        }
        if ((i10 & 2) != 0) {
            z11 = playtimePermissions.isUsagePermissionAccepted;
        }
        return playtimePermissions.copy(z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTOSAccepted() {
        return this.isTOSAccepted;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsUsagePermissionAccepted() {
        return this.isUsagePermissionAccepted;
    }

    @NotNull
    public final PlaytimePermissions copy(boolean isTOSAccepted, boolean isUsagePermissionAccepted) {
        return new PlaytimePermissions(isTOSAccepted, isUsagePermissionAccepted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimePermissions)) {
            return false;
        }
        PlaytimePermissions playtimePermissions = (PlaytimePermissions) other;
        return this.isTOSAccepted == playtimePermissions.isTOSAccepted && this.isUsagePermissionAccepted == playtimePermissions.isUsagePermissionAccepted;
    }

    public int hashCode() {
        return androidx.compose.animation.f.a(this.isUsagePermissionAccepted) + (androidx.compose.animation.f.a(this.isTOSAccepted) * 31);
    }

    public final boolean isTOSAccepted() {
        return this.isTOSAccepted;
    }

    public final boolean isUsagePermissionAccepted() {
        return this.isUsagePermissionAccepted;
    }

    @NotNull
    public String toString() {
        return "PlaytimePermissions(isTOSAccepted=" + this.isTOSAccepted + ", isUsagePermissionAccepted=" + this.isUsagePermissionAccepted + ')';
    }
}
