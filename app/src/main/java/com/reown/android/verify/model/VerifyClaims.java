package com.reown.android.verify.model;

import a2.k;
import androidx.compose.animation.f;
import com.facebook.AuthenticationTokenClaims;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003JB\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013¨\u0006 "}, d2 = {"Lcom/reown/android/verify/model/VerifyClaims;", "", "origin", "", "id", "isScam", "", "expiration", "", "isVerified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;JZ)V", "getOrigin", "()Ljava/lang/String;", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExpiration", "()J", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;JZ)Lcom/reown/android/verify/model/VerifyClaims;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VerifyClaims {
    private final long expiration;

    @NotNull
    private final String id;
    private final Boolean isScam;
    private final boolean isVerified;

    @NotNull
    private final String origin;

    public VerifyClaims(@Json(name = "origin") @NotNull String origin, @Json(name = "id") @NotNull String id2, @Json(name = "isScam") Boolean bool, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) long j10, @Json(name = "isVerified") boolean z10) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.origin = origin;
        this.id = id2;
        this.isScam = bool;
        this.expiration = j10;
        this.isVerified = z10;
    }

    public static /* synthetic */ VerifyClaims copy$default(VerifyClaims verifyClaims, String str, String str2, Boolean bool, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = verifyClaims.origin;
        }
        if ((i10 & 2) != 0) {
            str2 = verifyClaims.id;
        }
        if ((i10 & 4) != 0) {
            bool = verifyClaims.isScam;
        }
        if ((i10 & 8) != 0) {
            j10 = verifyClaims.expiration;
        }
        if ((i10 & 16) != 0) {
            z10 = verifyClaims.isVerified;
        }
        boolean z11 = z10;
        Boolean bool2 = bool;
        return verifyClaims.copy(str, str2, bool2, j10, z11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsScam() {
        return this.isScam;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    @NotNull
    public final VerifyClaims copy(@Json(name = "origin") @NotNull String origin, @Json(name = "id") @NotNull String id2, @Json(name = "isScam") Boolean isScam, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) long expiration, @Json(name = "isVerified") boolean isVerified) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(id2, "id");
        return new VerifyClaims(origin, id2, isScam, expiration, isVerified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyClaims)) {
            return false;
        }
        VerifyClaims verifyClaims = (VerifyClaims) other;
        return Intrinsics.areEqual(this.origin, verifyClaims.origin) && Intrinsics.areEqual(this.id, verifyClaims.id) && Intrinsics.areEqual(this.isScam, verifyClaims.isScam) && this.expiration == verifyClaims.expiration && this.isVerified == verifyClaims.isVerified;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        int iHashCode = ((this.origin.hashCode() * 31) + this.id.hashCode()) * 31;
        Boolean bool = this.isScam;
        return ((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + k.a(this.expiration)) * 31) + f.a(this.isVerified);
    }

    public final Boolean isScam() {
        return this.isScam;
    }

    public final boolean isVerified() {
        return this.isVerified;
    }

    @NotNull
    public String toString() {
        return "VerifyClaims(origin=" + this.origin + ", id=" + this.id + ", isScam=" + this.isScam + ", expiration=" + this.expiration + ", isVerified=" + this.isVerified + ")";
    }
}
