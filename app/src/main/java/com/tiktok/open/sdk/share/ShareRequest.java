package com.tiktok.open.sdk.share;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.push.notifications.PushMessagingService;
import com.tiktok.open.sdk.core.model.Base$Request;
import com.tiktok.open.sdk.share.model.MediaContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\t\u0010!\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0014HÖ\u0001J\b\u0010'\u001a\u00020(H\u0016J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\b\u0010*\u001a\u00020#H\u0016J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u00020\u0014X\u0096\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/tiktok/open/sdk/share/ShareRequest;", "Lcom/tiktok/open/sdk/core/model/Base$Request;", "clientKey", "", "mediaContent", "Lcom/tiktok/open/sdk/share/model/MediaContent;", "shareFormat", "Lcom/tiktok/open/sdk/share/Format;", "packageName", "resultActivityFullPath", "(Ljava/lang/String;Lcom/tiktok/open/sdk/share/model/MediaContent;Lcom/tiktok/open/sdk/share/Format;Ljava/lang/String;Ljava/lang/String;)V", "getClientKey", "()Ljava/lang/String;", "getMediaContent", "()Lcom/tiktok/open/sdk/share/model/MediaContent;", "getPackageName", "getResultActivityFullPath", "getShareFormat", "()Lcom/tiktok/open/sdk/share/Format;", "type", "", "getType$annotations", "()V", "getType", "()I", "setType", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toBundle", "Landroid/os/Bundle;", "toString", "validate", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", PushMessagingService.KEY_FLAGS, "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ShareRequest extends Base$Request {

    @NotNull
    public static final Parcelable.Creator<ShareRequest> CREATOR = new a();

    @NotNull
    private final String clientKey;

    @NotNull
    private final MediaContent mediaContent;

    @NotNull
    private final String packageName;

    @NotNull
    private final String resultActivityFullPath;

    @NotNull
    private final Format shareFormat;
    private int type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ShareRequest createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareRequest(parcel.readString(), MediaContent.CREATOR.createFromParcel(parcel), Format.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ShareRequest[] newArray(int i10) {
            return new ShareRequest[i10];
        }
    }

    public /* synthetic */ ShareRequest(String str, MediaContent mediaContent, Format format, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mediaContent, (i10 & 4) != 0 ? Format.DEFAULT : format, str2, str3);
    }

    public static /* synthetic */ ShareRequest copy$default(ShareRequest shareRequest, String str, MediaContent mediaContent, Format format, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = shareRequest.clientKey;
        }
        if ((i10 & 2) != 0) {
            mediaContent = shareRequest.mediaContent;
        }
        if ((i10 & 4) != 0) {
            format = shareRequest.shareFormat;
        }
        if ((i10 & 8) != 0) {
            str2 = shareRequest.packageName;
        }
        if ((i10 & 16) != 0) {
            str3 = shareRequest.resultActivityFullPath;
        }
        String str4 = str3;
        Format format2 = format;
        return shareRequest.copy(str, mediaContent, format2, str2, str4);
    }

    public static /* synthetic */ void getType$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaContent getMediaContent() {
        return this.mediaContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Format getShareFormat() {
        return this.shareFormat;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResultActivityFullPath() {
        return this.resultActivityFullPath;
    }

    @NotNull
    public final ShareRequest copy(@NotNull String clientKey, @NotNull MediaContent mediaContent, @NotNull Format shareFormat, @NotNull String packageName, @NotNull String resultActivityFullPath) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
        Intrinsics.checkNotNullParameter(shareFormat, "shareFormat");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resultActivityFullPath, "resultActivityFullPath");
        return new ShareRequest(clientKey, mediaContent, shareFormat, packageName, resultActivityFullPath);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareRequest)) {
            return false;
        }
        ShareRequest shareRequest = (ShareRequest) other;
        return Intrinsics.areEqual(this.clientKey, shareRequest.clientKey) && Intrinsics.areEqual(this.mediaContent, shareRequest.mediaContent) && this.shareFormat == shareRequest.shareFormat && Intrinsics.areEqual(this.packageName, shareRequest.packageName) && Intrinsics.areEqual(this.resultActivityFullPath, shareRequest.resultActivityFullPath);
    }

    @NotNull
    public final String getClientKey() {
        return this.clientKey;
    }

    @NotNull
    public final MediaContent getMediaContent() {
        return this.mediaContent;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final String getResultActivityFullPath() {
        return this.resultActivityFullPath;
    }

    @NotNull
    public final Format getShareFormat() {
        return this.shareFormat;
    }

    @Override // com.tiktok.open.sdk.core.model.Base$Request
    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.clientKey.hashCode() * 31) + this.mediaContent.hashCode()) * 31) + this.shareFormat.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.resultActivityFullPath.hashCode();
    }

    public void setType(int i10) {
        this.type = i10;
    }

    @Override // com.tiktok.open.sdk.core.model.Base$Request
    @NotNull
    public Bundle toBundle() {
        Bundle bundle = super.toBundle("TikTok-Open-Android-SDK-Share", "2.4.0");
        bundle.putString("_aweme_open_sdk_params_client_key", getClientKey());
        bundle.putAll(getMediaContent().toBundle());
        bundle.putInt("_aweme_open_sdk_params_share_format", getShareFormat().getFormat());
        bundle.putString("_aweme_open_sdk_params_caller_package", getPackageName());
        bundle.putString("_aweme_open_sdk_params_caller_local_entry", getResultActivityFullPath());
        return bundle;
    }

    @NotNull
    public String toString() {
        return "ShareRequest(clientKey=" + this.clientKey + ", mediaContent=" + this.mediaContent + ", shareFormat=" + this.shareFormat + ", packageName=" + this.packageName + ", resultActivityFullPath=" + this.resultActivityFullPath + ')';
    }

    @Override // com.tiktok.open.sdk.core.model.Base$Request
    public boolean validate() {
        return this.shareFormat == Format.GREEN_SCREEN ? this.mediaContent.getMediaPaths().size() == 1 : this.mediaContent.validate();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.clientKey);
        this.mediaContent.writeToParcel(parcel, flags);
        parcel.writeString(this.shareFormat.name());
        parcel.writeString(this.packageName);
        parcel.writeString(this.resultActivityFullPath);
    }

    public ShareRequest(@NotNull String clientKey, @NotNull MediaContent mediaContent, @NotNull Format shareFormat, @NotNull String packageName, @NotNull String resultActivityFullPath) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
        Intrinsics.checkNotNullParameter(shareFormat, "shareFormat");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resultActivityFullPath, "resultActivityFullPath");
        this.clientKey = clientKey;
        this.mediaContent = mediaContent;
        this.shareFormat = shareFormat;
        this.packageName = packageName;
        this.resultActivityFullPath = resultActivityFullPath;
        this.type = 3;
    }
}
