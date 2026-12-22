package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB/\u0012\u000e\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0011\u0010\u0013\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\"\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Luniffi/yttrium/PulseMetadata;", "", "url", "", "Luniffi/yttrium/Url;", "bundleId", "sdkVersion", "sdkPlatform", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBundleId", "()Ljava/lang/String;", "setBundleId", "(Ljava/lang/String;)V", "getSdkPlatform", "setSdkPlatform", "getSdkVersion", "setSdkVersion", "getUrl", "setUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PulseMetadata {
    private String bundleId;

    @NotNull
    private String sdkPlatform;

    @NotNull
    private String sdkVersion;
    private String url;

    public PulseMetadata(String str, String str2, @NotNull String sdkVersion, @NotNull String sdkPlatform) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(sdkPlatform, "sdkPlatform");
        this.url = str;
        this.bundleId = str2;
        this.sdkVersion = sdkVersion;
        this.sdkPlatform = sdkPlatform;
    }

    public static /* synthetic */ PulseMetadata copy$default(PulseMetadata pulseMetadata, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pulseMetadata.url;
        }
        if ((i10 & 2) != 0) {
            str2 = pulseMetadata.bundleId;
        }
        if ((i10 & 4) != 0) {
            str3 = pulseMetadata.sdkVersion;
        }
        if ((i10 & 8) != 0) {
            str4 = pulseMetadata.sdkPlatform;
        }
        return pulseMetadata.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBundleId() {
        return this.bundleId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSdkPlatform() {
        return this.sdkPlatform;
    }

    @NotNull
    public final PulseMetadata copy(String url, String bundleId, @NotNull String sdkVersion, @NotNull String sdkPlatform) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(sdkPlatform, "sdkPlatform");
        return new PulseMetadata(url, bundleId, sdkVersion, sdkPlatform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PulseMetadata)) {
            return false;
        }
        PulseMetadata pulseMetadata = (PulseMetadata) other;
        return Intrinsics.areEqual(this.url, pulseMetadata.url) && Intrinsics.areEqual(this.bundleId, pulseMetadata.bundleId) && Intrinsics.areEqual(this.sdkVersion, pulseMetadata.sdkVersion) && Intrinsics.areEqual(this.sdkPlatform, pulseMetadata.sdkPlatform);
    }

    public final String getBundleId() {
        return this.bundleId;
    }

    @NotNull
    public final String getSdkPlatform() {
        return this.sdkPlatform;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bundleId;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.sdkVersion.hashCode()) * 31) + this.sdkPlatform.hashCode();
    }

    public final void setBundleId(String str) {
        this.bundleId = str;
    }

    public final void setSdkPlatform(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkPlatform = str;
    }

    public final void setSdkVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkVersion = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "PulseMetadata(url=" + this.url + ", bundleId=" + this.bundleId + ", sdkVersion=" + this.sdkVersion + ", sdkPlatform=" + this.sdkPlatform + ")";
    }
}
