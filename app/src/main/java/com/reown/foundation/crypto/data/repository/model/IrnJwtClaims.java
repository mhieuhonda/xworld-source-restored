package com.reown.foundation.crypto.data.repository.model;

import a2.k;
import com.facebook.AuthenticationTokenClaims;
import com.reown.foundation.util.jwt.JwtClaims;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010JB\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0010¨\u0006)"}, d2 = {"Lcom/reown/foundation/crypto/data/repository/model/IrnJwtClaims;", "Lcom/reown/foundation/util/jwt/JwtClaims;", "", "issuer", "subject", "audience", "", "issuedAt", "expiration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)Lcom/reown/foundation/crypto/data/repository/model/IrnJwtClaims;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getIssuer", "b", "getSubject", "c", "getAudience", "d", "J", "getIssuedAt", "e", "getExpiration", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IrnJwtClaims implements JwtClaims {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String issuer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String subject;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String audience;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final long issuedAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final long expiration;

    public IrnJwtClaims(@Json(name = AuthenticationTokenClaims.JSON_KEY_ISS) @NotNull String issuer, @Json(name = AuthenticationTokenClaims.JSON_KEY_SUB) @NotNull String subject, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String audience, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) long j10, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) long j11) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(audience, "audience");
        this.issuer = issuer;
        this.subject = subject;
        this.audience = audience;
        this.issuedAt = j10;
        this.expiration = j11;
    }

    public static /* synthetic */ IrnJwtClaims copy$default(IrnJwtClaims irnJwtClaims, String str, String str2, String str3, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = irnJwtClaims.issuer;
        }
        if ((i10 & 2) != 0) {
            str2 = irnJwtClaims.subject;
        }
        if ((i10 & 4) != 0) {
            str3 = irnJwtClaims.audience;
        }
        if ((i10 & 8) != 0) {
            j10 = irnJwtClaims.issuedAt;
        }
        if ((i10 & 16) != 0) {
            j11 = irnJwtClaims.expiration;
        }
        long j12 = j11;
        String str4 = str3;
        return irnJwtClaims.copy(str, str2, str4, j10, j12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAudience() {
        return this.audience;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getIssuedAt() {
        return this.issuedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    @NotNull
    public final IrnJwtClaims copy(@Json(name = AuthenticationTokenClaims.JSON_KEY_ISS) @NotNull String issuer, @Json(name = AuthenticationTokenClaims.JSON_KEY_SUB) @NotNull String subject, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String audience, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) long issuedAt, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) long expiration) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(audience, "audience");
        return new IrnJwtClaims(issuer, subject, audience, issuedAt, expiration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IrnJwtClaims)) {
            return false;
        }
        IrnJwtClaims irnJwtClaims = (IrnJwtClaims) other;
        return Intrinsics.areEqual(this.issuer, irnJwtClaims.issuer) && Intrinsics.areEqual(this.subject, irnJwtClaims.subject) && Intrinsics.areEqual(this.audience, irnJwtClaims.audience) && this.issuedAt == irnJwtClaims.issuedAt && this.expiration == irnJwtClaims.expiration;
    }

    @NotNull
    public final String getAudience() {
        return this.audience;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final long getIssuedAt() {
        return this.issuedAt;
    }

    @Override // com.reown.foundation.util.jwt.JwtClaims
    @NotNull
    public String getIssuer() {
        return this.issuer;
    }

    @NotNull
    public final String getSubject() {
        return this.subject;
    }

    public int hashCode() {
        return (((((((this.issuer.hashCode() * 31) + this.subject.hashCode()) * 31) + this.audience.hashCode()) * 31) + k.a(this.issuedAt)) * 31) + k.a(this.expiration);
    }

    @NotNull
    public String toString() {
        return "IrnJwtClaims(issuer=" + this.issuer + ", subject=" + this.subject + ", audience=" + this.audience + ", issuedAt=" + this.issuedAt + ", expiration=" + this.expiration + ")";
    }
}
