package pro.xworld.usagewindow;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001ABs\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010$J\u0012\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b'\u0010$J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001fJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u0090\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b,\u0010\u001fJ\u0010\u0010-\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b-\u0010\u001bJ\u001a\u00100\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b6\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b7\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b8\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b;\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b<\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b=\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b>\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b?\u0010\u001f¨\u0006B"}, d2 = {"Lpro/xworld/usagewindow/StartData;", "Landroid/os/Parcelable;", "", "hello", "", "packageName", "username", "headUrl", "xworldGameUrl", "", "userId", "mainTaskId", "taskId", "productId", "gid", "clickId", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Ljava/lang/Long;", "component7", "component8", "component9", "component10", "component11", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/usagewindow/StartData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getHello", "Ljava/lang/String;", "getPackageName", "getUsername", "getHeadUrl", "getXworldGameUrl", "Ljava/lang/Long;", "getUserId", "getMainTaskId", "getTaskId", "getProductId", "getGid", "getClickId", "CREATOR", "a", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StartData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String clickId;
    private final String gid;
    private final String headUrl;
    private final boolean hello;
    private final Long mainTaskId;

    @NotNull
    private final String packageName;
    private final Long productId;
    private final Long taskId;
    private final Long userId;
    private final String username;
    private final String xworldGameUrl;

    /* JADX INFO: renamed from: pro.xworld.usagewindow.StartData$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public StartData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StartData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public StartData[] newArray(int i10) {
            return new StartData[i10];
        }
    }

    public StartData(boolean z10, @NotNull String packageName, String str, String str2, String str3, Long l10, Long l11, Long l12, Long l13, String str4, String str5) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.hello = z10;
        this.packageName = packageName;
        this.username = str;
        this.headUrl = str2;
        this.xworldGameUrl = str3;
        this.userId = l10;
        this.mainTaskId = l11;
        this.taskId = l12;
        this.productId = l13;
        this.gid = str4;
        this.clickId = str5;
    }

    public static /* synthetic */ StartData copy$default(StartData startData, boolean z10, String str, String str2, String str3, String str4, Long l10, Long l11, Long l12, Long l13, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = startData.hello;
        }
        if ((i10 & 2) != 0) {
            str = startData.packageName;
        }
        if ((i10 & 4) != 0) {
            str2 = startData.username;
        }
        if ((i10 & 8) != 0) {
            str3 = startData.headUrl;
        }
        if ((i10 & 16) != 0) {
            str4 = startData.xworldGameUrl;
        }
        if ((i10 & 32) != 0) {
            l10 = startData.userId;
        }
        if ((i10 & 64) != 0) {
            l11 = startData.mainTaskId;
        }
        if ((i10 & 128) != 0) {
            l12 = startData.taskId;
        }
        if ((i10 & 256) != 0) {
            l13 = startData.productId;
        }
        if ((i10 & 512) != 0) {
            str5 = startData.gid;
        }
        if ((i10 & 1024) != 0) {
            str6 = startData.clickId;
        }
        String str7 = str5;
        String str8 = str6;
        Long l14 = l12;
        Long l15 = l13;
        Long l16 = l10;
        Long l17 = l11;
        String str9 = str4;
        String str10 = str2;
        return startData.copy(z10, str, str10, str3, str9, l16, l17, l14, l15, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHello() {
        return this.hello;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGid() {
        return this.gid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getClickId() {
        return this.clickId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeadUrl() {
        return this.headUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getXworldGameUrl() {
        return this.xworldGameUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getMainTaskId() {
        return this.mainTaskId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getProductId() {
        return this.productId;
    }

    @NotNull
    public final StartData copy(boolean hello, @NotNull String packageName, String username, String headUrl, String xworldGameUrl, Long userId, Long mainTaskId, Long taskId, Long productId, String gid, String clickId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new StartData(hello, packageName, username, headUrl, xworldGameUrl, userId, mainTaskId, taskId, productId, gid, clickId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartData)) {
            return false;
        }
        StartData startData = (StartData) other;
        return this.hello == startData.hello && Intrinsics.areEqual(this.packageName, startData.packageName) && Intrinsics.areEqual(this.username, startData.username) && Intrinsics.areEqual(this.headUrl, startData.headUrl) && Intrinsics.areEqual(this.xworldGameUrl, startData.xworldGameUrl) && Intrinsics.areEqual(this.userId, startData.userId) && Intrinsics.areEqual(this.mainTaskId, startData.mainTaskId) && Intrinsics.areEqual(this.taskId, startData.taskId) && Intrinsics.areEqual(this.productId, startData.productId) && Intrinsics.areEqual(this.gid, startData.gid) && Intrinsics.areEqual(this.clickId, startData.clickId);
    }

    public final String getClickId() {
        return this.clickId;
    }

    public final String getGid() {
        return this.gid;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final boolean getHello() {
        return this.hello;
    }

    public final Long getMainTaskId() {
        return this.mainTaskId;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final Long getTaskId() {
        return this.taskId;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getXworldGameUrl() {
        return this.xworldGameUrl;
    }

    public int hashCode() {
        int iA = ((androidx.compose.animation.f.a(this.hello) * 31) + this.packageName.hashCode()) * 31;
        String str = this.username;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.headUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.xworldGameUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.userId;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.mainTaskId;
        int iHashCode5 = (iHashCode4 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.taskId;
        int iHashCode6 = (iHashCode5 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.productId;
        int iHashCode7 = (iHashCode6 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str4 = this.gid;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clickId;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StartData(hello=" + this.hello + ", packageName=" + this.packageName + ", username=" + this.username + ", headUrl=" + this.headUrl + ", xworldGameUrl=" + this.xworldGameUrl + ", userId=" + this.userId + ", mainTaskId=" + this.mainTaskId + ", taskId=" + this.taskId + ", productId=" + this.productId + ", gid=" + this.gid + ", clickId=" + this.clickId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.hello ? (byte) 1 : (byte) 0);
        parcel.writeString(this.packageName);
        parcel.writeString(this.username);
        parcel.writeString(this.headUrl);
        parcel.writeString(this.xworldGameUrl);
        parcel.writeValue(this.userId);
        parcel.writeValue(this.mainTaskId);
        parcel.writeValue(this.taskId);
        parcel.writeValue(this.productId);
        parcel.writeString(this.gid);
        parcel.writeString(this.clickId);
    }

    public /* synthetic */ StartData(boolean z10, String str, String str2, String str3, String str4, Long l10, Long l11, Long l12, Long l13, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, str, str2, str3, str4, l10, l11, l12, l13, str5, str6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StartData(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        boolean z10 = parcel.readByte() > 0;
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        Class cls = Long.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Long l10 = value instanceof Long ? (Long) value : null;
        Object value2 = parcel.readValue(cls.getClassLoader());
        Long l11 = value2 instanceof Long ? (Long) value2 : null;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Long l12 = value3 instanceof Long ? (Long) value3 : null;
        Object value4 = parcel.readValue(cls.getClassLoader());
        this(z10, str, string2, string3, string4, l10, l11, l12, value4 instanceof Long ? (Long) value4 : null, parcel.readString(), parcel.readString());
    }
}
