package com.vk.silentauth;

import a2.k;
import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.push.notifications.PushMessagingService;
import com.vk.dto.common.id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u0000 32\u00020\u0001:\u00014B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJN\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u0016J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b2\u0010\u001a¨\u00065"}, d2 = {"Lcom/vk/silentauth/SilentTokenProviderInfo;", "Landroid/os/Parcelable;", "Lcom/vk/dto/common/id/UserId;", "userId", "", SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_TOKEN, "", "expireTime", "", "weight", "applicationProviderPackage", "<init>", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/vk/dto/common/id/UserId;", "component2", "()Ljava/lang/String;", "component3", "component4", "()J", "component5", "component6", "copy", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;)Lcom/vk/silentauth/SilentTokenProviderInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/vk/dto/common/id/UserId;", "getUserId", "Ljava/lang/String;", "getUuid", "getToken", "J", "getExpireTime", "I", "getWeight", "getApplicationProviderPackage", "Companion", "b", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SilentTokenProviderInfo implements Parcelable {
    private final String applicationProviderPackage;
    private final long expireTime;

    @NotNull
    private final String token;

    @NotNull
    private final UserId userId;

    @NotNull
    private final String uuid;
    private final int weight;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<SilentTokenProviderInfo> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public SilentTokenProviderInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SilentTokenProviderInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public SilentTokenProviderInfo[] newArray(int i10) {
            return new SilentTokenProviderInfo[i10];
        }
    }

    /* JADX INFO: renamed from: com.vk.silentauth.SilentTokenProviderInfo$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SilentTokenProviderInfo fromSilentAuthInfo(@NotNull SilentAuthInfo silentAuthInfo) {
            Intrinsics.checkNotNullParameter(silentAuthInfo, "silentAuthInfo");
            return new SilentTokenProviderInfo(silentAuthInfo.getUserId$vkid_release(), silentAuthInfo.getUuid(), silentAuthInfo.getToken(), silentAuthInfo.getExpireTime(), silentAuthInfo.getWeight(), silentAuthInfo.getApplicationProviderPackage());
        }

        public Companion() {
        }
    }

    public SilentTokenProviderInfo(@NotNull UserId userId, @NotNull String uuid, @NotNull String token, long j10, int i10, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(token, "token");
        this.userId = userId;
        this.uuid = uuid;
        this.token = token;
        this.expireTime = j10;
        this.weight = i10;
        this.applicationProviderPackage = str;
    }

    public static /* synthetic */ SilentTokenProviderInfo copy$default(SilentTokenProviderInfo silentTokenProviderInfo, UserId userId, String str, String str2, long j10, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = silentTokenProviderInfo.userId;
        }
        if ((i11 & 2) != 0) {
            str = silentTokenProviderInfo.uuid;
        }
        if ((i11 & 4) != 0) {
            str2 = silentTokenProviderInfo.token;
        }
        if ((i11 & 8) != 0) {
            j10 = silentTokenProviderInfo.expireTime;
        }
        if ((i11 & 16) != 0) {
            i10 = silentTokenProviderInfo.weight;
        }
        if ((i11 & 32) != 0) {
            str3 = silentTokenProviderInfo.applicationProviderPackage;
        }
        long j11 = j10;
        String str4 = str2;
        return silentTokenProviderInfo.copy(userId, str, str4, j11, i10, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpireTime() {
        return this.expireTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApplicationProviderPackage() {
        return this.applicationProviderPackage;
    }

    @NotNull
    public final SilentTokenProviderInfo copy(@NotNull UserId userId, @NotNull String uuid, @NotNull String token, long expireTime, int weight, String applicationProviderPackage) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(token, "token");
        return new SilentTokenProviderInfo(userId, uuid, token, expireTime, weight, applicationProviderPackage);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SilentTokenProviderInfo)) {
            return false;
        }
        SilentTokenProviderInfo silentTokenProviderInfo = (SilentTokenProviderInfo) other;
        return Intrinsics.areEqual(this.userId, silentTokenProviderInfo.userId) && Intrinsics.areEqual(this.uuid, silentTokenProviderInfo.uuid) && Intrinsics.areEqual(this.token, silentTokenProviderInfo.token) && this.expireTime == silentTokenProviderInfo.expireTime && this.weight == silentTokenProviderInfo.weight && Intrinsics.areEqual(this.applicationProviderPackage, silentTokenProviderInfo.applicationProviderPackage);
    }

    public final String getApplicationProviderPackage() {
        return this.applicationProviderPackage;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.userId.hashCode() * 31) + this.uuid.hashCode()) * 31) + this.token.hashCode()) * 31) + k.a(this.expireTime)) * 31) + this.weight) * 31;
        String str = this.applicationProviderPackage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SilentTokenProviderInfo(userId=" + this.userId + ", uuid=" + this.uuid + ", token=" + this.token + ", expireTime=" + this.expireTime + ", weight=" + this.weight + ", applicationProviderPackage=" + this.applicationProviderPackage + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.userId, 0);
        parcel.writeString(this.uuid);
        parcel.writeString(this.token);
        parcel.writeLong(this.expireTime);
        parcel.writeInt(this.weight);
        parcel.writeString(this.applicationProviderPackage);
    }

    public /* synthetic */ SilentTokenProviderInfo(UserId userId, String str, String str2, long j10, int i10, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, str, str2, j10, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? null : str3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SilentTokenProviderInfo(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(UserId.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        String string2 = parcel.readString();
        Intrinsics.checkNotNull(string2);
        this((UserId) parcelable, string, string2, parcel.readLong(), parcel.readInt(), parcel.readString());
    }
}
