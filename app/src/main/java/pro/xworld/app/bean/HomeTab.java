package pro.xworld.app.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0018\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016J\b\u0010'\u001a\u0004\u0018\u00010\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020%HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013¨\u00067"}, d2 = {"Lpro/xworld/app/bean/HomeTab;", "Landroid/os/Parcelable;", "icon", "", "iconSelected", "title", "identifier", "type", "Lpro/xworld/app/bean/HomeTabType;", "url", "badge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpro/xworld/app/bean/HomeTabType;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getIconSelected", "setIconSelected", "getTitle", "setTitle", "getIdentifier", "setIdentifier", "getType", "()Lpro/xworld/app/bean/HomeTabType;", "setType", "(Lpro/xworld/app/bean/HomeTabType;)V", "getUrl", "setUrl", "getBadge", "setBadge", "writeToParcel", "", PushMessagingService.KEY_FLAGS, "", "describeContents", "uniqueId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HomeTab implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private String badge;
    private String icon;
    private String iconSelected;
    private String identifier;
    private String title;
    private HomeTabType type;
    private String url;

    /* JADX INFO: renamed from: pro.xworld.app.bean.HomeTab$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lpro/xworld/app/bean/HomeTab$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lpro/xworld/app/bean/HomeTab;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lpro/xworld/app/bean/HomeTab;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<HomeTab> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public HomeTab createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HomeTab(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public HomeTab[] newArray(int size) {
            return new HomeTab[size];
        }
    }

    public HomeTab() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ HomeTab copy$default(HomeTab homeTab, String str, String str2, String str3, String str4, HomeTabType homeTabType, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = homeTab.icon;
        }
        if ((i10 & 2) != 0) {
            str2 = homeTab.iconSelected;
        }
        if ((i10 & 4) != 0) {
            str3 = homeTab.title;
        }
        if ((i10 & 8) != 0) {
            str4 = homeTab.identifier;
        }
        if ((i10 & 16) != 0) {
            homeTabType = homeTab.type;
        }
        if ((i10 & 32) != 0) {
            str5 = homeTab.url;
        }
        if ((i10 & 64) != 0) {
            str6 = homeTab.badge;
        }
        String str7 = str5;
        String str8 = str6;
        HomeTabType homeTabType2 = homeTabType;
        String str9 = str3;
        return homeTab.copy(str, str2, str9, str4, homeTabType2, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconSelected() {
        return this.iconSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HomeTabType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBadge() {
        return this.badge;
    }

    @NotNull
    public final HomeTab copy(String icon, String iconSelected, String title, String identifier, HomeTabType type, String url, String badge) {
        return new HomeTab(icon, iconSelected, title, identifier, type, url, badge);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeTab)) {
            return false;
        }
        HomeTab homeTab = (HomeTab) other;
        return Intrinsics.areEqual(this.icon, homeTab.icon) && Intrinsics.areEqual(this.iconSelected, homeTab.iconSelected) && Intrinsics.areEqual(this.title, homeTab.title) && Intrinsics.areEqual(this.identifier, homeTab.identifier) && this.type == homeTab.type && Intrinsics.areEqual(this.url, homeTab.url) && Intrinsics.areEqual(this.badge, homeTab.badge);
    }

    public final String getBadge() {
        return this.badge;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIconSelected() {
        return this.iconSelected;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getTitle() {
        return this.title;
    }

    public final HomeTabType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconSelected;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.identifier;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HomeTabType homeTabType = this.type;
        int iHashCode5 = (iHashCode4 + (homeTabType == null ? 0 : homeTabType.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.badge;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setBadge(String str) {
        this.badge = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setIconSelected(String str) {
        this.iconSelected = str;
    }

    public final void setIdentifier(String str) {
        this.identifier = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(HomeTabType homeTabType) {
        this.type = homeTabType;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "HomeTab(icon=" + this.icon + ", iconSelected=" + this.iconSelected + ", title=" + this.title + ", identifier=" + this.identifier + ", type=" + this.type + ", url=" + this.url + ", badge=" + this.badge + ')';
    }

    public final String uniqueId() {
        StringBuilder sb2 = new StringBuilder();
        HomeTabType homeTabType = this.type;
        Intrinsics.checkNotNull(homeTabType);
        sb2.append(homeTabType.name());
        sb2.append(this.identifier);
        sb2.append(this.url);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        int iOrdinal;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.icon);
        parcel.writeString(this.iconSelected);
        parcel.writeString(this.title);
        parcel.writeString(this.identifier);
        HomeTabType homeTabType = this.type;
        if (homeTabType == null) {
            iOrdinal = -1;
        } else {
            Intrinsics.checkNotNull(homeTabType);
            iOrdinal = homeTabType.ordinal();
        }
        parcel.writeInt(iOrdinal);
        parcel.writeString(this.url);
        parcel.writeString(this.badge);
    }

    public HomeTab(String str, String str2, String str3, String str4, HomeTabType homeTabType, String str5, String str6) {
        this.icon = str;
        this.iconSelected = str2;
        this.title = str3;
        this.identifier = str4;
        this.type = homeTabType;
        this.url = str5;
        this.badge = str6;
    }

    public /* synthetic */ HomeTab(String str, String str2, String str3, String str4, HomeTabType homeTabType, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : homeTabType, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeTab(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), HomeTabType.INSTANCE.fromOrdinal(parcel.readInt()), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
