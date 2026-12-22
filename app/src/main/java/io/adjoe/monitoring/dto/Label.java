package io.adjoe.monitoring.dto;

import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJB\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/adjoe/monitoring/dto/Label;", "", "", "sdkHash", "wrapper", "sdkVersion", "osVersion", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/monitoring/dto/Label;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Label {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27306e;

    public Label(@Json(name = "SDKHash") @NotNull String sdkHash, @Json(name = "Wrapper") @NotNull String wrapper, @Json(name = "SDKVersion") @NotNull String sdkVersion, @Json(name = "OSVersion") @NotNull String osVersion, @Json(name = "Platform") @NotNull String platform) {
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.f27302a = sdkHash;
        this.f27303b = wrapper;
        this.f27304c = sdkVersion;
        this.f27305d = osVersion;
        this.f27306e = platform;
    }

    @NotNull
    public final Label copy(@Json(name = "SDKHash") @NotNull String sdkHash, @Json(name = "Wrapper") @NotNull String wrapper, @Json(name = "SDKVersion") @NotNull String sdkVersion, @Json(name = "OSVersion") @NotNull String osVersion, @Json(name = "Platform") @NotNull String platform) {
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new Label(sdkHash, wrapper, sdkVersion, osVersion, platform);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Label)) {
            return false;
        }
        Label label = (Label) obj;
        return Intrinsics.areEqual(this.f27302a, label.f27302a) && Intrinsics.areEqual(this.f27303b, label.f27303b) && Intrinsics.areEqual(this.f27304c, label.f27304c) && Intrinsics.areEqual(this.f27305d, label.f27305d) && Intrinsics.areEqual(this.f27306e, label.f27306e);
    }

    public final int hashCode() {
        return this.f27306e.hashCode() + AbstractC1104a0.a(this.f27305d, AbstractC1104a0.a(this.f27304c, AbstractC1104a0.a(this.f27303b, this.f27302a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Label(sdkHash=" + this.f27302a + ", wrapper=" + this.f27303b + ", sdkVersion=" + this.f27304c + ", osVersion=" + this.f27305d + ", platform=" + this.f27306e + ')';
    }
}
