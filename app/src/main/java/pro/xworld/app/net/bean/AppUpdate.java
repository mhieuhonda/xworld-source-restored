package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lpro/xworld/app/net/bean/AppUpdate;", "", "doUpgrade", "", "link", "", "title", "summary", "force", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDoUpgrade", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLink", "()Ljava/lang/String;", "getTitle", "getSummary", "getForce", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/AppUpdate;", "equals", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AppUpdate {

    @SerializedName("do_upgrade")
    private final Boolean doUpgrade;

    @SerializedName("force")
    private final Boolean force;

    @SerializedName("link")
    private final String link;

    @SerializedName("summary")
    private final String summary;

    @SerializedName("title")
    private final String title;

    public AppUpdate(Boolean bool, String str, String str2, String str3, Boolean bool2) {
        this.doUpgrade = bool;
        this.link = str;
        this.title = str2;
        this.summary = str3;
        this.force = bool2;
    }

    public static /* synthetic */ AppUpdate copy$default(AppUpdate appUpdate, Boolean bool, String str, String str2, String str3, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = appUpdate.doUpgrade;
        }
        if ((i10 & 2) != 0) {
            str = appUpdate.link;
        }
        if ((i10 & 4) != 0) {
            str2 = appUpdate.title;
        }
        if ((i10 & 8) != 0) {
            str3 = appUpdate.summary;
        }
        if ((i10 & 16) != 0) {
            bool2 = appUpdate.force;
        }
        Boolean bool3 = bool2;
        String str4 = str2;
        return appUpdate.copy(bool, str, str4, str3, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getDoUpgrade() {
        return this.doUpgrade;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getForce() {
        return this.force;
    }

    @NotNull
    public final AppUpdate copy(Boolean doUpgrade, String link, String title, String summary, Boolean force) {
        return new AppUpdate(doUpgrade, link, title, summary, force);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUpdate)) {
            return false;
        }
        AppUpdate appUpdate = (AppUpdate) other;
        return Intrinsics.areEqual(this.doUpgrade, appUpdate.doUpgrade) && Intrinsics.areEqual(this.link, appUpdate.link) && Intrinsics.areEqual(this.title, appUpdate.title) && Intrinsics.areEqual(this.summary, appUpdate.summary) && Intrinsics.areEqual(this.force, appUpdate.force);
    }

    public final Boolean getDoUpgrade() {
        return this.doUpgrade;
    }

    public final Boolean getForce() {
        return this.force;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Boolean bool = this.doUpgrade;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.link;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.summary;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.force;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppUpdate(doUpgrade=" + this.doUpgrade + ", link=" + this.link + ", title=" + this.title + ", summary=" + this.summary + ", force=" + this.force + ')';
    }
}
