package net.mikaelzero.mojito.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003JS\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\t\u0010,\u001a\u00020\bHÖ\u0001J\u0013\u0010-\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\bHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0019\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\bHÖ\u0001R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00067"}, d2 = {"Lnet/mikaelzero/mojito/bean/FragmentConfig;", "Landroid/os/Parcelable;", "originUrl", "", "targetUrl", "viewParams", "Lnet/mikaelzero/mojito/bean/ViewParams;", "position", "", "autoLoadTarget", "", "showImmediately", "errorDrawableResId", "(Ljava/lang/String;Ljava/lang/String;Lnet/mikaelzero/mojito/bean/ViewParams;IZZI)V", "getAutoLoadTarget", "()Z", "setAutoLoadTarget", "(Z)V", "getErrorDrawableResId", "()I", "setErrorDrawableResId", "(I)V", "getOriginUrl", "()Ljava/lang/String;", "setOriginUrl", "(Ljava/lang/String;)V", "getPosition", "setPosition", "getShowImmediately", "setShowImmediately", "getTargetUrl", "setTargetUrl", "getViewParams", "()Lnet/mikaelzero/mojito/bean/ViewParams;", "setViewParams", "(Lnet/mikaelzero/mojito/bean/ViewParams;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", PushMessagingService.KEY_FLAGS, "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class FragmentConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FragmentConfig> CREATOR = new Creator();
    private boolean autoLoadTarget;
    private int errorDrawableResId;

    @NotNull
    private String originUrl;
    private int position;
    private boolean showImmediately;
    private String targetUrl;
    private ViewParams viewParams;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FragmentConfig> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final FragmentConfig createFromParcel(@NotNull Parcel parcel) {
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ViewParams viewParams = (ViewParams) parcel.readParcelable(FragmentConfig.class.getClassLoader());
            int i10 = parcel.readInt();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
            return new FragmentConfig(string, string2, viewParams, i10, z11, parcel.readInt() == 0 ? z10 : true, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final FragmentConfig[] newArray(int i10) {
            return new FragmentConfig[i10];
        }
    }

    public FragmentConfig(@NotNull String originUrl, String str, ViewParams viewParams, int i10, boolean z10, boolean z11, int i11) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        this.originUrl = originUrl;
        this.targetUrl = str;
        this.viewParams = viewParams;
        this.position = i10;
        this.autoLoadTarget = z10;
        this.showImmediately = z11;
        this.errorDrawableResId = i11;
    }

    public static /* synthetic */ FragmentConfig copy$default(FragmentConfig fragmentConfig, String str, String str2, ViewParams viewParams, int i10, boolean z10, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = fragmentConfig.originUrl;
        }
        if ((i12 & 2) != 0) {
            str2 = fragmentConfig.targetUrl;
        }
        if ((i12 & 4) != 0) {
            viewParams = fragmentConfig.viewParams;
        }
        if ((i12 & 8) != 0) {
            i10 = fragmentConfig.position;
        }
        if ((i12 & 16) != 0) {
            z10 = fragmentConfig.autoLoadTarget;
        }
        if ((i12 & 32) != 0) {
            z11 = fragmentConfig.showImmediately;
        }
        if ((i12 & 64) != 0) {
            i11 = fragmentConfig.errorDrawableResId;
        }
        boolean z12 = z11;
        int i13 = i11;
        boolean z13 = z10;
        ViewParams viewParams2 = viewParams;
        return fragmentConfig.copy(str, str2, viewParams2, i10, z13, z12, i13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginUrl() {
        return this.originUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ViewParams getViewParams() {
        return this.viewParams;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAutoLoadTarget() {
        return this.autoLoadTarget;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowImmediately() {
        return this.showImmediately;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getErrorDrawableResId() {
        return this.errorDrawableResId;
    }

    @NotNull
    public final FragmentConfig copy(@NotNull String originUrl, String targetUrl, ViewParams viewParams, int position, boolean autoLoadTarget, boolean showImmediately, int errorDrawableResId) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        return new FragmentConfig(originUrl, targetUrl, viewParams, position, autoLoadTarget, showImmediately, errorDrawableResId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FragmentConfig)) {
            return false;
        }
        FragmentConfig fragmentConfig = (FragmentConfig) other;
        return Intrinsics.areEqual(this.originUrl, fragmentConfig.originUrl) && Intrinsics.areEqual(this.targetUrl, fragmentConfig.targetUrl) && Intrinsics.areEqual(this.viewParams, fragmentConfig.viewParams) && this.position == fragmentConfig.position && this.autoLoadTarget == fragmentConfig.autoLoadTarget && this.showImmediately == fragmentConfig.showImmediately && this.errorDrawableResId == fragmentConfig.errorDrawableResId;
    }

    public final boolean getAutoLoadTarget() {
        return this.autoLoadTarget;
    }

    public final int getErrorDrawableResId() {
        return this.errorDrawableResId;
    }

    @NotNull
    public final String getOriginUrl() {
        return this.originUrl;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getShowImmediately() {
        return this.showImmediately;
    }

    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public final ViewParams getViewParams() {
        return this.viewParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = this.originUrl.hashCode() * 31;
        String str = this.targetUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ViewParams viewParams = this.viewParams;
        int iHashCode3 = (((iHashCode2 + (viewParams != null ? viewParams.hashCode() : 0)) * 31) + this.position) * 31;
        boolean z10 = this.autoLoadTarget;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int i10 = (iHashCode3 + r12) * 31;
        boolean z11 = this.showImmediately;
        return ((i10 + (z11 ? 1 : z11)) * 31) + this.errorDrawableResId;
    }

    public final void setAutoLoadTarget(boolean z10) {
        this.autoLoadTarget = z10;
    }

    public final void setErrorDrawableResId(int i10) {
        this.errorDrawableResId = i10;
    }

    public final void setOriginUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originUrl = str;
    }

    public final void setPosition(int i10) {
        this.position = i10;
    }

    public final void setShowImmediately(boolean z10) {
        this.showImmediately = z10;
    }

    public final void setTargetUrl(String str) {
        this.targetUrl = str;
    }

    public final void setViewParams(ViewParams viewParams) {
        this.viewParams = viewParams;
    }

    @NotNull
    public String toString() {
        return "FragmentConfig(originUrl=" + this.originUrl + ", targetUrl=" + ((Object) this.targetUrl) + ", viewParams=" + this.viewParams + ", position=" + this.position + ", autoLoadTarget=" + this.autoLoadTarget + ", showImmediately=" + this.showImmediately + ", errorDrawableResId=" + this.errorDrawableResId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.originUrl);
        parcel.writeString(this.targetUrl);
        parcel.writeParcelable(this.viewParams, flags);
        parcel.writeInt(this.position);
        parcel.writeInt(this.autoLoadTarget ? 1 : 0);
        parcel.writeInt(this.showImmediately ? 1 : 0);
        parcel.writeInt(this.errorDrawableResId);
    }

    public /* synthetic */ FragmentConfig(String str, String str2, ViewParams viewParams, int i10, boolean z10, boolean z11, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : viewParams, i10, (i12 & 16) != 0 ? true : z10, z11, (i12 & 64) != 0 ? 0 : i11);
    }
}
