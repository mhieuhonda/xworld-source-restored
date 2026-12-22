package com.reown.android.internal.common.model;

import androidx.compose.animation.f;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/reown/android/internal/common/model/Redirect;", "", "native", "", "universal", "linkMode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getNative", "()Ljava/lang/String;", "getUniversal", "getLinkMode", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Redirect {
    private final boolean linkMode;
    private final String native;
    private final String universal;

    public Redirect() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ Redirect copy$default(Redirect redirect, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = redirect.native;
        }
        if ((i10 & 2) != 0) {
            str2 = redirect.universal;
        }
        if ((i10 & 4) != 0) {
            z10 = redirect.linkMode;
        }
        return redirect.copy(str, str2, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNative() {
        return this.native;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUniversal() {
        return this.universal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLinkMode() {
        return this.linkMode;
    }

    @NotNull
    public final Redirect copy(@Json(name = "native") String str, @Json(name = "universal") String universal, @Json(name = "linkMode") boolean linkMode) {
        return new Redirect(str, universal, linkMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Redirect)) {
            return false;
        }
        Redirect redirect = (Redirect) other;
        return Intrinsics.areEqual(this.native, redirect.native) && Intrinsics.areEqual(this.universal, redirect.universal) && this.linkMode == redirect.linkMode;
    }

    public final boolean getLinkMode() {
        return this.linkMode;
    }

    public final String getNative() {
        return this.native;
    }

    public final String getUniversal() {
        return this.universal;
    }

    public int hashCode() {
        String str = this.native;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.universal;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + f.a(this.linkMode);
    }

    @NotNull
    public String toString() {
        return "Redirect(native=" + this.native + ", universal=" + this.universal + ", linkMode=" + this.linkMode + ")";
    }

    public Redirect(@Json(name = "native") String str, @Json(name = "universal") String str2, @Json(name = "linkMode") boolean z10) {
        this.native = str;
        this.universal = str2;
        this.linkMode = z10;
    }

    public /* synthetic */ Redirect(String str, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? false : z10);
    }
}
