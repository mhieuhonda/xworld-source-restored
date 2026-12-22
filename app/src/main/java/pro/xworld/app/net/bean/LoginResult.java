package pro.xworld.app.net.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 =2\u00020\u0001:\u0001=Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010)\u001a\u00020*2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u000bH\u0016J\b\u0010,\u001a\u00020\u000bH\u0016J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020\u000bHÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0002\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010$R \u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010$¨\u0006>"}, d2 = {"Lpro/xworld/app/net/bean/LoginResult;", "Landroid/os/Parcelable;", "isNewAccount", "", "secretKey", "", "userId", "", "userLogin", "username", "userCnt", "", "phone", "url", "newbieGuideStep1", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSecretKey", "()Ljava/lang/String;", "getUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUserLogin", "getUsername", "getUserCnt", "()Ljava/lang/Integer;", "setUserCnt", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPhone", "setPhone", "(Ljava/lang/String;)V", "getUrl", "setUrl", "getNewbieGuideStep1", "setNewbieGuideStep1", "writeToParcel", "", PushMessagingService.KEY_FLAGS, "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/LoginResult;", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoginResult implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("is_new_account")
    private final Boolean isNewAccount;

    @SerializedName("newbie_guide_step1")
    private String newbieGuideStep1;

    @SerializedName("phone")
    private String phone;

    @SerializedName("select_key")
    private final String secretKey;

    @SerializedName("url")
    private String url;

    @SerializedName("login_user_cnt_by_did")
    private Integer userCnt;

    @SerializedName("user_id")
    private final Long userId;

    @SerializedName(v2.USER_LOGIN)
    private final String userLogin;

    @SerializedName("username")
    private final String username;

    /* JADX INFO: renamed from: pro.xworld.app.net.bean.LoginResult$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lpro/xworld/app/net/bean/LoginResult$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lpro/xworld/app/net/bean/LoginResult;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lpro/xworld/app/net/bean/LoginResult;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<LoginResult> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public LoginResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LoginResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public LoginResult[] newArray(int size) {
            return new LoginResult[size];
        }
    }

    public LoginResult(Boolean bool, String str, Long l10, String str2, String str3, Integer num, String str4, String str5, String str6) {
        this.isNewAccount = bool;
        this.secretKey = str;
        this.userId = l10;
        this.userLogin = str2;
        this.username = str3;
        this.userCnt = num;
        this.phone = str4;
        this.url = str5;
        this.newbieGuideStep1 = str6;
    }

    public static /* synthetic */ LoginResult copy$default(LoginResult loginResult, Boolean bool, String str, Long l10, String str2, String str3, Integer num, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = loginResult.isNewAccount;
        }
        if ((i10 & 2) != 0) {
            str = loginResult.secretKey;
        }
        if ((i10 & 4) != 0) {
            l10 = loginResult.userId;
        }
        if ((i10 & 8) != 0) {
            str2 = loginResult.userLogin;
        }
        if ((i10 & 16) != 0) {
            str3 = loginResult.username;
        }
        if ((i10 & 32) != 0) {
            num = loginResult.userCnt;
        }
        if ((i10 & 64) != 0) {
            str4 = loginResult.phone;
        }
        if ((i10 & 128) != 0) {
            str5 = loginResult.url;
        }
        if ((i10 & 256) != 0) {
            str6 = loginResult.newbieGuideStep1;
        }
        String str7 = str5;
        String str8 = str6;
        Integer num2 = num;
        String str9 = str4;
        String str10 = str3;
        Long l11 = l10;
        return loginResult.copy(bool, str, l11, str2, str10, num2, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsNewAccount() {
        return this.isNewAccount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserLogin() {
        return this.userLogin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getUserCnt() {
        return this.userCnt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNewbieGuideStep1() {
        return this.newbieGuideStep1;
    }

    @NotNull
    public final LoginResult copy(Boolean isNewAccount, String secretKey, Long userId, String userLogin, String username, Integer userCnt, String phone, String url, String newbieGuideStep1) {
        return new LoginResult(isNewAccount, secretKey, userId, userLogin, username, userCnt, phone, url, newbieGuideStep1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult) other;
        return Intrinsics.areEqual(this.isNewAccount, loginResult.isNewAccount) && Intrinsics.areEqual(this.secretKey, loginResult.secretKey) && Intrinsics.areEqual(this.userId, loginResult.userId) && Intrinsics.areEqual(this.userLogin, loginResult.userLogin) && Intrinsics.areEqual(this.username, loginResult.username) && Intrinsics.areEqual(this.userCnt, loginResult.userCnt) && Intrinsics.areEqual(this.phone, loginResult.phone) && Intrinsics.areEqual(this.url, loginResult.url) && Intrinsics.areEqual(this.newbieGuideStep1, loginResult.newbieGuideStep1);
    }

    public final String getNewbieGuideStep1() {
        return this.newbieGuideStep1;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getUserCnt() {
        return this.userCnt;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserLogin() {
        return this.userLogin;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        Boolean bool = this.isNewAccount;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.secretKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.userId;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.userLogin;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.userCnt;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.phone;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.newbieGuideStep1;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public final Boolean isNewAccount() {
        return this.isNewAccount;
    }

    public final void setNewbieGuideStep1(String str) {
        this.newbieGuideStep1 = str;
    }

    public final void setPhone(String str) {
        this.phone = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUserCnt(Integer num) {
        this.userCnt = num;
    }

    @NotNull
    public String toString() {
        return "LoginResult(isNewAccount=" + this.isNewAccount + ", secretKey=" + this.secretKey + ", userId=" + this.userId + ", userLogin=" + this.userLogin + ", username=" + this.username + ", userCnt=" + this.userCnt + ", phone=" + this.phone + ", url=" + this.url + ", newbieGuideStep1=" + this.newbieGuideStep1 + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeValue(this.isNewAccount);
        parcel.writeString(this.secretKey);
        parcel.writeValue(this.userId);
        parcel.writeString(this.userLogin);
        parcel.writeString(this.username);
        parcel.writeValue(this.userCnt);
        parcel.writeString(this.phone);
        parcel.writeString(this.url);
        parcel.writeString(this.newbieGuideStep1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoginResult(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        String string = parcel.readString();
        Object value2 = parcel.readValue(Long.TYPE.getClassLoader());
        this(bool, string, value2 instanceof Long ? (Long) value2 : null, parcel.readString(), parcel.readString(), Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
    }
}
