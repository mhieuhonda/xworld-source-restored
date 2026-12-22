package com.reown.android.internal.common.jwt.did;

import a2.k;
import com.reown.foundation.util.jwt.JwtClaims;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.c;
import v8.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\bJ\u0016\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H¦\u0002¢\u0006\u0002\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase;", "R", "Lcom/reown/foundation/util/jwt/JwtClaims;", "", "invoke", "params", "Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase$Params;", "(Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase$Params;)Lcom/reown/foundation/util/jwt/JwtClaims;", "Params", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EncodeDidJwtPayloadUseCase<R extends JwtClaims> {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b!\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0011\u0010*\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b)\u0010\u0011R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010\u0011R\u0011\u0010.\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b-\u0010\r¨\u0006/"}, d2 = {"Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase$Params;", "", "Lq8/c;", "identityPublicKey", "", "keyserverUrl", "", "expirySourceDuration", "Ljava/util/concurrent/TimeUnit;", "expiryTimeUnit", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/concurrent/TimeUnit;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-uN_RPug", "()Ljava/lang/String;", "component1", "component2", "component3", "()J", "component4", "()Ljava/util/concurrent/TimeUnit;", "copy-B2nhYrw", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)Lcom/reown/android/internal/common/jwt/did/EncodeDidJwtPayloadUseCase$Params;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIdentityPublicKey-uN_RPug", "getKeyserverUrl", "J", "getExpirySourceDuration", "Ljava/util/concurrent/TimeUnit;", "getExpiryTimeUnit", "Lkotlin/Pair;", "iatAndExp", "Lkotlin/Pair;", "getIssuedAt", "issuedAt", "getExpiration", "expiration", "getIssuer", "issuer", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Params {
        private final long expirySourceDuration;

        @NotNull
        private final TimeUnit expiryTimeUnit;

        @NotNull
        private final Pair<Long, Long> iatAndExp;

        @NotNull
        private final String identityPublicKey;

        @NotNull
        private final String keyserverUrl;

        public /* synthetic */ Params(String str, String str2, long j10, TimeUnit timeUnit, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, j10, timeUnit);
        }

        /* JADX INFO: renamed from: copy-B2nhYrw$default, reason: not valid java name */
        public static /* synthetic */ Params m4242copyB2nhYrw$default(Params params, String str, String str2, long j10, TimeUnit timeUnit, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = params.identityPublicKey;
            }
            if ((i10 & 2) != 0) {
                str2 = params.keyserverUrl;
            }
            if ((i10 & 4) != 0) {
                j10 = params.expirySourceDuration;
            }
            if ((i10 & 8) != 0) {
                timeUnit = params.expiryTimeUnit;
            }
            TimeUnit timeUnit2 = timeUnit;
            return params.m4244copyB2nhYrw(str, str2, j10, timeUnit2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1-uN_RPug, reason: not valid java name and from getter */
        public final String getIdentityPublicKey() {
            return this.identityPublicKey;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKeyserverUrl() {
            return this.keyserverUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getExpirySourceDuration() {
            return this.expirySourceDuration;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TimeUnit getExpiryTimeUnit() {
            return this.expiryTimeUnit;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-B2nhYrw, reason: not valid java name */
        public final Params m4244copyB2nhYrw(@NotNull String identityPublicKey, @NotNull String keyserverUrl, long expirySourceDuration, @NotNull TimeUnit expiryTimeUnit) {
            Intrinsics.checkNotNullParameter(identityPublicKey, "identityPublicKey");
            Intrinsics.checkNotNullParameter(keyserverUrl, "keyserverUrl");
            Intrinsics.checkNotNullParameter(expiryTimeUnit, "expiryTimeUnit");
            return new Params(identityPublicKey, keyserverUrl, expirySourceDuration, expiryTimeUnit, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return c.m6004equalsimpl0(this.identityPublicKey, params.identityPublicKey) && Intrinsics.areEqual(this.keyserverUrl, params.keyserverUrl) && this.expirySourceDuration == params.expirySourceDuration && this.expiryTimeUnit == params.expiryTimeUnit;
        }

        public final long getExpiration() {
            return this.iatAndExp.getSecond().longValue();
        }

        public final long getExpirySourceDuration() {
            return this.expirySourceDuration;
        }

        @NotNull
        public final TimeUnit getExpiryTimeUnit() {
            return this.expiryTimeUnit;
        }

        @NotNull
        /* JADX INFO: renamed from: getIdentityPublicKey-uN_RPug, reason: not valid java name */
        public final String m4245getIdentityPublicKeyuN_RPug() {
            return this.identityPublicKey;
        }

        public final long getIssuedAt() {
            return this.iatAndExp.getFirst().longValue();
        }

        @NotNull
        public final String getIssuer() {
            return a.encodeEd25519DidKey(c.m6005getKeyAsBytesimpl(this.identityPublicKey));
        }

        @NotNull
        public final String getKeyserverUrl() {
            return this.keyserverUrl;
        }

        public int hashCode() {
            return (((((c.m6006hashCodeimpl(this.identityPublicKey) * 31) + this.keyserverUrl.hashCode()) * 31) + k.a(this.expirySourceDuration)) * 31) + this.expiryTimeUnit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Params(identityPublicKey=" + c.m6007toStringimpl(this.identityPublicKey) + ", keyserverUrl=" + this.keyserverUrl + ", expirySourceDuration=" + this.expirySourceDuration + ", expiryTimeUnit=" + this.expiryTimeUnit + ")";
        }

        private Params(String identityPublicKey, String keyserverUrl, long j10, TimeUnit expiryTimeUnit) {
            Intrinsics.checkNotNullParameter(identityPublicKey, "identityPublicKey");
            Intrinsics.checkNotNullParameter(keyserverUrl, "keyserverUrl");
            Intrinsics.checkNotNullParameter(expiryTimeUnit, "expiryTimeUnit");
            this.identityPublicKey = identityPublicKey;
            this.keyserverUrl = keyserverUrl;
            this.expirySourceDuration = j10;
            this.expiryTimeUnit = expiryTimeUnit;
            this.iatAndExp = a.jwtIatAndExp$default(TimeUnit.SECONDS, j10, expiryTimeUnit, 0L, 8, null);
        }

        public /* synthetic */ Params(String str, String str2, long j10, TimeUnit timeUnit, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? 30L : j10, (i10 & 8) != 0 ? TimeUnit.DAYS : timeUnit, null);
        }
    }

    @NotNull
    R invoke(@NotNull Params params);
}
