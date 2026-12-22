package io.adjoe.sdk.studio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimePermissionsResponse;", "", "Lio/adjoe/sdk/studio/PlaytimePermissions;", "permissions", "<init>", "(Lio/adjoe/sdk/studio/PlaytimePermissions;)V", "component1", "()Lio/adjoe/sdk/studio/PlaytimePermissions;", "copy", "(Lio/adjoe/sdk/studio/PlaytimePermissions;)Lio/adjoe/sdk/studio/PlaytimePermissionsResponse;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/adjoe/sdk/studio/PlaytimePermissions;", "getPermissions", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimePermissionsResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final PlaytimePermissions permissions;

    public PlaytimePermissionsResponse(@NotNull PlaytimePermissions permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.permissions = permissions;
    }

    public static /* synthetic */ PlaytimePermissionsResponse copy$default(PlaytimePermissionsResponse playtimePermissionsResponse, PlaytimePermissions playtimePermissions, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            playtimePermissions = playtimePermissionsResponse.permissions;
        }
        return playtimePermissionsResponse.copy(playtimePermissions);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlaytimePermissions getPermissions() {
        return this.permissions;
    }

    @NotNull
    public final PlaytimePermissionsResponse copy(@NotNull PlaytimePermissions permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return new PlaytimePermissionsResponse(permissions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlaytimePermissionsResponse) && Intrinsics.areEqual(this.permissions, ((PlaytimePermissionsResponse) other).permissions);
    }

    @NotNull
    public final PlaytimePermissions getPermissions() {
        return this.permissions;
    }

    public int hashCode() {
        return this.permissions.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlaytimePermissionsResponse(permissions=" + this.permissions + ')';
    }
}
