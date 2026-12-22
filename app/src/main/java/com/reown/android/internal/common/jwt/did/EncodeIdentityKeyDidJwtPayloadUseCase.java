package com.reown.android.internal.common.jwt.did;

import a2.k;
import com.facebook.AuthenticationTokenClaims;
import com.reown.android.internal.common.jwt.did.EncodeDidJwtPayloadUseCase;
import com.reown.foundation.util.jwt.JwtClaims;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v8.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0096\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/reown/android/internal/common/jwt/did/EncodeIdentityKeyDidJwtPayloadUseCase;", "Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase;", "Lcom/reown/android/internal/common/jwt/did/EncodeIdentityKeyDidJwtPayloadUseCase$IdentityKey;", "accountId", "Lcom/reown/android/internal/common/model/AccountId;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "invoke", "params", "Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase$Params;", "IdentityKey", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EncodeIdentityKeyDidJwtPayloadUseCase implements EncodeDidJwtPayloadUseCase<IdentityKey> {

    @NotNull
    private final String accountId;

    public /* synthetic */ EncodeIdentityKeyDidJwtPayloadUseCase(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private EncodeIdentityKeyDidJwtPayloadUseCase(String accountId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        this.accountId = accountId;
    }

    @Override // com.reown.android.internal.common.jwt.did.EncodeDidJwtPayloadUseCase
    @NotNull
    public IdentityKey invoke(@NotNull EncodeDidJwtPayloadUseCase.Params params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new IdentityKey(params.getIssuer(), params.getKeyserverUrl(), params.getIssuedAt(), params.getExpiration(), a.encodeDidPkh(this.accountId), null, 32, null);
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/reown/android/internal/common/jwt/did/EncodeIdentityKeyDidJwtPayloadUseCase$IdentityKey;", "Lcom/reown/foundation/util/jwt/JwtClaims;", "issuer", "", "audience", "issuedAt", "", "expiration", a.DID_METHOD_PKH, "act", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V", "getIssuer", "()Ljava/lang/String;", "getAudience", "getIssuedAt", "()J", "getExpiration", "getPkh", "getAct", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IdentityKey implements JwtClaims {

        @NotNull
        private final String act;

        @NotNull
        private final String audience;
        private final long expiration;
        private final long issuedAt;

        @NotNull
        private final String issuer;

        @NotNull
        private final String pkh;

        public IdentityKey(@Json(name = AuthenticationTokenClaims.JSON_KEY_ISS) @NotNull String issuer, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String audience, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) long j10, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) long j11, @Json(name = a.DID_METHOD_PKH) @NotNull String pkh, @Json(name = "act") @NotNull String act) {
            Intrinsics.checkNotNullParameter(issuer, "issuer");
            Intrinsics.checkNotNullParameter(audience, "audience");
            Intrinsics.checkNotNullParameter(pkh, "pkh");
            Intrinsics.checkNotNullParameter(act, "act");
            this.issuer = issuer;
            this.audience = audience;
            this.issuedAt = j10;
            this.expiration = j11;
            this.pkh = pkh;
            this.act = act;
        }

        public static /* synthetic */ IdentityKey copy$default(IdentityKey identityKey, String str, String str2, long j10, long j11, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = identityKey.issuer;
            }
            if ((i10 & 2) != 0) {
                str2 = identityKey.audience;
            }
            if ((i10 & 4) != 0) {
                j10 = identityKey.issuedAt;
            }
            if ((i10 & 8) != 0) {
                j11 = identityKey.expiration;
            }
            if ((i10 & 16) != 0) {
                str3 = identityKey.pkh;
            }
            if ((i10 & 32) != 0) {
                str4 = identityKey.act;
            }
            long j12 = j11;
            long j13 = j10;
            return identityKey.copy(str, str2, j13, j12, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIssuer() {
            return this.issuer;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAudience() {
            return this.audience;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getIssuedAt() {
            return this.issuedAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getExpiration() {
            return this.expiration;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPkh() {
            return this.pkh;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAct() {
            return this.act;
        }

        @NotNull
        public final IdentityKey copy(@Json(name = AuthenticationTokenClaims.JSON_KEY_ISS) @NotNull String issuer, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String audience, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) long issuedAt, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) long expiration, @Json(name = a.DID_METHOD_PKH) @NotNull String pkh, @Json(name = "act") @NotNull String act) {
            Intrinsics.checkNotNullParameter(issuer, "issuer");
            Intrinsics.checkNotNullParameter(audience, "audience");
            Intrinsics.checkNotNullParameter(pkh, "pkh");
            Intrinsics.checkNotNullParameter(act, "act");
            return new IdentityKey(issuer, audience, issuedAt, expiration, pkh, act);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityKey)) {
                return false;
            }
            IdentityKey identityKey = (IdentityKey) other;
            return Intrinsics.areEqual(this.issuer, identityKey.issuer) && Intrinsics.areEqual(this.audience, identityKey.audience) && this.issuedAt == identityKey.issuedAt && this.expiration == identityKey.expiration && Intrinsics.areEqual(this.pkh, identityKey.pkh) && Intrinsics.areEqual(this.act, identityKey.act);
        }

        @NotNull
        public final String getAct() {
            return this.act;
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
        public final String getPkh() {
            return this.pkh;
        }

        public int hashCode() {
            return (((((((((this.issuer.hashCode() * 31) + this.audience.hashCode()) * 31) + k.a(this.issuedAt)) * 31) + k.a(this.expiration)) * 31) + this.pkh.hashCode()) * 31) + this.act.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityKey(issuer=" + this.issuer + ", audience=" + this.audience + ", issuedAt=" + this.issuedAt + ", expiration=" + this.expiration + ", pkh=" + this.pkh + ", act=" + this.act + ")";
        }

        public /* synthetic */ IdentityKey(String str, String str2, long j10, long j11, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, j10, j11, str3, (i10 & 32) != 0 ? "unregister_identity" : str4);
        }
    }
}
