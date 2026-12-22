package pro.xworld.usagewindow;

import android.content.Intent;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 62\u00020\u0001:\u00017BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J^\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0019J\u0010\u0010%\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b0\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u0017R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010!¨\u00068"}, d2 = {"Lpro/xworld/usagewindow/StartCaptureData;", "Landroid/os/Parcelable;", "", "packageName", "", "userId", "userSecretKey", "arenaId", "userInput", "", "mediaProjectionResultCode", "Landroid/content/Intent;", "mediaProjectionData", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ILandroid/content/Intent;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "component6", "component7", "()Landroid/content/Intent;", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ILandroid/content/Intent;)Lpro/xworld/usagewindow/StartCaptureData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPackageName", "Ljava/lang/Long;", "getUserId", "getUserSecretKey", "getArenaId", "getUserInput", "I", "getMediaProjectionResultCode", "Landroid/content/Intent;", "getMediaProjectionData", "CREATOR", "a", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StartCaptureData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Long arenaId;

    @NotNull
    private final Intent mediaProjectionData;
    private final int mediaProjectionResultCode;

    @NotNull
    private final String packageName;
    private final Long userId;
    private final String userInput;
    private final String userSecretKey;

    /* JADX INFO: renamed from: pro.xworld.usagewindow.StartCaptureData$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public StartCaptureData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StartCaptureData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public StartCaptureData[] newArray(int i10) {
            return new StartCaptureData[i10];
        }
    }

    public StartCaptureData(@NotNull String packageName, Long l10, String str, Long l11, String str2, int i10, @NotNull Intent mediaProjectionData) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mediaProjectionData, "mediaProjectionData");
        this.packageName = packageName;
        this.userId = l10;
        this.userSecretKey = str;
        this.arenaId = l11;
        this.userInput = str2;
        this.mediaProjectionResultCode = i10;
        this.mediaProjectionData = mediaProjectionData;
    }

    public static /* synthetic */ StartCaptureData copy$default(StartCaptureData startCaptureData, String str, Long l10, String str2, Long l11, String str3, int i10, Intent intent, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = startCaptureData.packageName;
        }
        if ((i11 & 2) != 0) {
            l10 = startCaptureData.userId;
        }
        if ((i11 & 4) != 0) {
            str2 = startCaptureData.userSecretKey;
        }
        if ((i11 & 8) != 0) {
            l11 = startCaptureData.arenaId;
        }
        if ((i11 & 16) != 0) {
            str3 = startCaptureData.userInput;
        }
        if ((i11 & 32) != 0) {
            i10 = startCaptureData.mediaProjectionResultCode;
        }
        if ((i11 & 64) != 0) {
            intent = startCaptureData.mediaProjectionData;
        }
        int i12 = i10;
        Intent intent2 = intent;
        String str4 = str3;
        String str5 = str2;
        return startCaptureData.copy(str, l10, str5, l11, str4, i12, intent2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserSecretKey() {
        return this.userSecretKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getArenaId() {
        return this.arenaId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUserInput() {
        return this.userInput;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMediaProjectionResultCode() {
        return this.mediaProjectionResultCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Intent getMediaProjectionData() {
        return this.mediaProjectionData;
    }

    @NotNull
    public final StartCaptureData copy(@NotNull String packageName, Long userId, String userSecretKey, Long arenaId, String userInput, int mediaProjectionResultCode, @NotNull Intent mediaProjectionData) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mediaProjectionData, "mediaProjectionData");
        return new StartCaptureData(packageName, userId, userSecretKey, arenaId, userInput, mediaProjectionResultCode, mediaProjectionData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartCaptureData)) {
            return false;
        }
        StartCaptureData startCaptureData = (StartCaptureData) other;
        return Intrinsics.areEqual(this.packageName, startCaptureData.packageName) && Intrinsics.areEqual(this.userId, startCaptureData.userId) && Intrinsics.areEqual(this.userSecretKey, startCaptureData.userSecretKey) && Intrinsics.areEqual(this.arenaId, startCaptureData.arenaId) && Intrinsics.areEqual(this.userInput, startCaptureData.userInput) && this.mediaProjectionResultCode == startCaptureData.mediaProjectionResultCode && Intrinsics.areEqual(this.mediaProjectionData, startCaptureData.mediaProjectionData);
    }

    public final Long getArenaId() {
        return this.arenaId;
    }

    @NotNull
    public final Intent getMediaProjectionData() {
        return this.mediaProjectionData;
    }

    public final int getMediaProjectionResultCode() {
        return this.mediaProjectionResultCode;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserInput() {
        return this.userInput;
    }

    public final String getUserSecretKey() {
        return this.userSecretKey;
    }

    public int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        Long l10 = this.userId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.userSecretKey;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l11 = this.arenaId;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str2 = this.userInput;
        return ((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.mediaProjectionResultCode) * 31) + this.mediaProjectionData.hashCode();
    }

    @NotNull
    public String toString() {
        return "StartCaptureData(packageName=" + this.packageName + ", userId=" + this.userId + ", userSecretKey=" + this.userSecretKey + ", arenaId=" + this.arenaId + ", userInput=" + this.userInput + ", mediaProjectionResultCode=" + this.mediaProjectionResultCode + ", mediaProjectionData=" + this.mediaProjectionData + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.packageName);
        parcel.writeValue(this.userId);
        parcel.writeString(this.userSecretKey);
        parcel.writeValue(this.arenaId);
        parcel.writeString(this.userInput);
        parcel.writeInt(this.mediaProjectionResultCode);
        parcel.writeParcelable(this.mediaProjectionData, flags);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StartCaptureData(@NotNull Parcel parcel) {
        Long l10;
        Long l11;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        Class cls = Long.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        if (value instanceof Long) {
            l11 = (Long) value;
            l10 = null;
        } else {
            l10 = null;
            l11 = null;
        }
        String string2 = parcel.readString();
        Object value2 = parcel.readValue(cls.getClassLoader());
        Long l12 = value2 instanceof Long ? (Long) value2 : l10;
        String string3 = parcel.readString();
        int i10 = parcel.readInt();
        Intent intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this(str, l11, string2, l12, string3, i10, intent == null ? new Intent() : intent);
    }
}
