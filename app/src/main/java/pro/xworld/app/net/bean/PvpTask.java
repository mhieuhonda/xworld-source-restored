package pro.xworld.app.net.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 :2\u00020\u0001:\u0001:Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0092\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020%HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001c\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006;"}, d2 = {"Lpro/xworld/app/net/bean/PvpTask;", "Landroid/os/Parcelable;", "gameId", "", "game", "", "arenaId", "title", "logoUrl", "maxPeopleNum", "ticketType", "ticketValue", "awardType", "awardValue", "detailLink", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getGameId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getGame", "()Ljava/lang/String;", "getArenaId", "getTitle", "getLogoUrl", "getMaxPeopleNum", "getTicketType", "getTicketValue", "getAwardType", "getAwardValue", "getDetailLink", "writeToParcel", "", PushMessagingService.KEY_FLAGS, "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/PvpTask;", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PvpTask implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("arena_id")
    private final Long arenaId;

    @SerializedName("award_type")
    private final String awardType;

    @SerializedName("award_value")
    private final String awardValue;

    @SerializedName("detail_link")
    private final String detailLink;

    @SerializedName("game")
    private final String game;

    @SerializedName("game_id")
    private final Long gameId;

    @SerializedName("logo_url")
    private final String logoUrl;

    @SerializedName("max_people_num")
    private final Long maxPeopleNum;

    @SerializedName("ticket_type")
    private final String ticketType;

    @SerializedName("ticket_value")
    private final String ticketValue;

    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: pro.xworld.app.net.bean.PvpTask$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lpro/xworld/app/net/bean/PvpTask$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lpro/xworld/app/net/bean/PvpTask;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lpro/xworld/app/net/bean/PvpTask;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<PvpTask> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public PvpTask createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PvpTask(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public PvpTask[] newArray(int size) {
            return new PvpTask[size];
        }
    }

    public PvpTask(Long l10, String str, Long l11, String str2, String str3, Long l12, String str4, String str5, String str6, String str7, String str8) {
        this.gameId = l10;
        this.game = str;
        this.arenaId = l11;
        this.title = str2;
        this.logoUrl = str3;
        this.maxPeopleNum = l12;
        this.ticketType = str4;
        this.ticketValue = str5;
        this.awardType = str6;
        this.awardValue = str7;
        this.detailLink = str8;
    }

    public static /* synthetic */ PvpTask copy$default(PvpTask pvpTask, Long l10, String str, Long l11, String str2, String str3, Long l12, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = pvpTask.gameId;
        }
        if ((i10 & 2) != 0) {
            str = pvpTask.game;
        }
        if ((i10 & 4) != 0) {
            l11 = pvpTask.arenaId;
        }
        if ((i10 & 8) != 0) {
            str2 = pvpTask.title;
        }
        if ((i10 & 16) != 0) {
            str3 = pvpTask.logoUrl;
        }
        if ((i10 & 32) != 0) {
            l12 = pvpTask.maxPeopleNum;
        }
        if ((i10 & 64) != 0) {
            str4 = pvpTask.ticketType;
        }
        if ((i10 & 128) != 0) {
            str5 = pvpTask.ticketValue;
        }
        if ((i10 & 256) != 0) {
            str6 = pvpTask.awardType;
        }
        if ((i10 & 512) != 0) {
            str7 = pvpTask.awardValue;
        }
        if ((i10 & 1024) != 0) {
            str8 = pvpTask.detailLink;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        Long l13 = l12;
        String str13 = str4;
        String str14 = str3;
        Long l14 = l11;
        return pvpTask.copy(l10, str, l14, str2, str14, l13, str13, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getGameId() {
        return this.gameId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAwardValue() {
        return this.awardValue;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDetailLink() {
        return this.detailLink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGame() {
        return this.game;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getArenaId() {
        return this.arenaId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getMaxPeopleNum() {
        return this.maxPeopleNum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTicketType() {
        return this.ticketType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTicketValue() {
        return this.ticketValue;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAwardType() {
        return this.awardType;
    }

    @NotNull
    public final PvpTask copy(Long gameId, String game, Long arenaId, String title, String logoUrl, Long maxPeopleNum, String ticketType, String ticketValue, String awardType, String awardValue, String detailLink) {
        return new PvpTask(gameId, game, arenaId, title, logoUrl, maxPeopleNum, ticketType, ticketValue, awardType, awardValue, detailLink);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PvpTask)) {
            return false;
        }
        PvpTask pvpTask = (PvpTask) other;
        return Intrinsics.areEqual(this.gameId, pvpTask.gameId) && Intrinsics.areEqual(this.game, pvpTask.game) && Intrinsics.areEqual(this.arenaId, pvpTask.arenaId) && Intrinsics.areEqual(this.title, pvpTask.title) && Intrinsics.areEqual(this.logoUrl, pvpTask.logoUrl) && Intrinsics.areEqual(this.maxPeopleNum, pvpTask.maxPeopleNum) && Intrinsics.areEqual(this.ticketType, pvpTask.ticketType) && Intrinsics.areEqual(this.ticketValue, pvpTask.ticketValue) && Intrinsics.areEqual(this.awardType, pvpTask.awardType) && Intrinsics.areEqual(this.awardValue, pvpTask.awardValue) && Intrinsics.areEqual(this.detailLink, pvpTask.detailLink);
    }

    public final Long getArenaId() {
        return this.arenaId;
    }

    public final String getAwardType() {
        return this.awardType;
    }

    public final String getAwardValue() {
        return this.awardValue;
    }

    public final String getDetailLink() {
        return this.detailLink;
    }

    public final String getGame() {
        return this.game;
    }

    public final Long getGameId() {
        return this.gameId;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final Long getMaxPeopleNum() {
        return this.maxPeopleNum;
    }

    public final String getTicketType() {
        return this.ticketType;
    }

    public final String getTicketValue() {
        return this.ticketValue;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Long l10 = this.gameId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.game;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l11 = this.arenaId;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l12 = this.maxPeopleNum;
        int iHashCode6 = (iHashCode5 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str4 = this.ticketType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ticketValue;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.awardType;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.awardValue;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.detailLink;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PvpTask(gameId=" + this.gameId + ", game=" + this.game + ", arenaId=" + this.arenaId + ", title=" + this.title + ", logoUrl=" + this.logoUrl + ", maxPeopleNum=" + this.maxPeopleNum + ", ticketType=" + this.ticketType + ", ticketValue=" + this.ticketValue + ", awardType=" + this.awardType + ", awardValue=" + this.awardValue + ", detailLink=" + this.detailLink + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeValue(this.gameId);
        parcel.writeString(this.game);
        parcel.writeValue(this.arenaId);
        parcel.writeString(this.title);
        parcel.writeString(this.logoUrl);
        parcel.writeValue(this.maxPeopleNum);
        parcel.writeString(this.ticketType);
        parcel.writeString(this.ticketValue);
        parcel.writeString(this.awardType);
        parcel.writeString(this.awardValue);
        parcel.writeString(this.detailLink);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PvpTask(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Class cls = Long.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Long l10 = value instanceof Long ? (Long) value : null;
        String string = parcel.readString();
        Object value2 = parcel.readValue(cls.getClassLoader());
        Long l11 = value2 instanceof Long ? (Long) value2 : null;
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Object value3 = parcel.readValue(cls.getClassLoader());
        this(l10, string, l11, string2, string3, value3 instanceof Long ? (Long) value3 : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
    }
}
