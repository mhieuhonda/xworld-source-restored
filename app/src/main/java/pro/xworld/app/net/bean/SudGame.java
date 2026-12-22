package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\t\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lpro/xworld/app/net/bean/SudGame;", "", "userCode", "", "openUid", "roomId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserCode", "()Ljava/lang/String;", "getOpenUid", "setOpenUid", "(Ljava/lang/String;)V", "getRoomId", "setRoomId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SudGame {

    @SerializedName("open_uid")
    private String openUid;

    @SerializedName("room_id")
    private String roomId;

    @SerializedName("user_code")
    private final String userCode;

    public SudGame() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SudGame copy$default(SudGame sudGame, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sudGame.userCode;
        }
        if ((i10 & 2) != 0) {
            str2 = sudGame.openUid;
        }
        if ((i10 & 4) != 0) {
            str3 = sudGame.roomId;
        }
        return sudGame.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserCode() {
        return this.userCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOpenUid() {
        return this.openUid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final SudGame copy(String userCode, String openUid, String roomId) {
        return new SudGame(userCode, openUid, roomId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SudGame)) {
            return false;
        }
        SudGame sudGame = (SudGame) other;
        return Intrinsics.areEqual(this.userCode, sudGame.userCode) && Intrinsics.areEqual(this.openUid, sudGame.openUid) && Intrinsics.areEqual(this.roomId, sudGame.roomId);
    }

    public final String getOpenUid() {
        return this.openUid;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getUserCode() {
        return this.userCode;
    }

    public int hashCode() {
        String str = this.userCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.openUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.roomId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setOpenUid(String str) {
        this.openUid = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    @NotNull
    public String toString() {
        return "SudGame(userCode=" + this.userCode + ", openUid=" + this.openUid + ", roomId=" + this.roomId + ')';
    }

    public SudGame(String str, String str2, String str3) {
        this.userCode = str;
        this.openUid = str2;
        this.roomId = str3;
    }

    public /* synthetic */ SudGame(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
