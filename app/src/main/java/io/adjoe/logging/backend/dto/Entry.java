package io.adjoe.logging.backend.dto;

import com.facebook.share.internal.ShareInternalUtility;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TapjoyConstants;
import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJX\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/logging/backend/dto/Entry;", "", "", TapjoyConstants.TJC_TIMESTAMP, FirebaseAnalytics.Param.LEVEL, "sdkService", "message", ShareInternalUtility.STAGING_PARAM, "line", "stackTrace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/logging/backend/dto/Entry;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27262g;

    public Entry(@Json(name = "Timestamp") @NotNull String timestamp, @Json(name = "Level") @NotNull String level, @Json(name = "SDKService") @NotNull String sdkService, @Json(name = "Message") @NotNull String message, @Json(name = "File") @NotNull String file, @Json(name = "Line") @NotNull String line, @Json(name = "StackTrace") String str) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(sdkService, "sdkService");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(line, "line");
        this.f27256a = timestamp;
        this.f27257b = level;
        this.f27258c = sdkService;
        this.f27259d = message;
        this.f27260e = file;
        this.f27261f = line;
        this.f27262g = str;
    }

    @NotNull
    public final Entry copy(@Json(name = "Timestamp") @NotNull String timestamp, @Json(name = "Level") @NotNull String level, @Json(name = "SDKService") @NotNull String sdkService, @Json(name = "Message") @NotNull String message, @Json(name = "File") @NotNull String file, @Json(name = "Line") @NotNull String line, @Json(name = "StackTrace") String stackTrace) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(sdkService, "sdkService");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(line, "line");
        return new Entry(timestamp, level, sdkService, message, file, line, stackTrace);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entry)) {
            return false;
        }
        Entry entry = (Entry) obj;
        return Intrinsics.areEqual(this.f27256a, entry.f27256a) && Intrinsics.areEqual(this.f27257b, entry.f27257b) && Intrinsics.areEqual(this.f27258c, entry.f27258c) && Intrinsics.areEqual(this.f27259d, entry.f27259d) && Intrinsics.areEqual(this.f27260e, entry.f27260e) && Intrinsics.areEqual(this.f27261f, entry.f27261f) && Intrinsics.areEqual(this.f27262g, entry.f27262g);
    }

    public final int hashCode() {
        int iA = AbstractC1104a0.a(this.f27261f, AbstractC1104a0.a(this.f27260e, AbstractC1104a0.a(this.f27259d, AbstractC1104a0.a(this.f27258c, AbstractC1104a0.a(this.f27257b, this.f27256a.hashCode() * 31, 31), 31), 31), 31), 31);
        String str = this.f27262g;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Entry(timestamp=" + this.f27256a + ", level=" + this.f27257b + ", sdkService=" + this.f27258c + ", message=" + this.f27259d + ", file=" + this.f27260e + ", line=" + this.f27261f + ", stackTrace=" + this.f27262g + ')';
    }
}
