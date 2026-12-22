package com.reown.android.internal.common.signing.cacao;

import androidx.annotation.Keep;
import com.facebook.AuthenticationTokenClaims;
import com.reown.android.cacao.SignatureInterface;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/reown/android/internal/common/signing/cacao/Cacao;", "", "header", "Lcom/reown/android/internal/common/signing/cacao/Cacao$Header;", "payload", "Lcom/reown/android/internal/common/signing/cacao/Cacao$Payload;", "signature", "Lcom/reown/android/internal/common/signing/cacao/Cacao$Signature;", "<init>", "(Lcom/reown/android/internal/common/signing/cacao/Cacao$Header;Lcom/reown/android/internal/common/signing/cacao/Cacao$Payload;Lcom/reown/android/internal/common/signing/cacao/Cacao$Signature;)V", "getHeader", "()Lcom/reown/android/internal/common/signing/cacao/Cacao$Header;", "getPayload", "()Lcom/reown/android/internal/common/signing/cacao/Cacao$Payload;", "getSignature", "()Lcom/reown/android/internal/common/signing/cacao/Cacao$Signature;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Signature", "Header", "Payload", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Cacao {

    @NotNull
    private final Header header;

    @NotNull
    private final Payload payload;

    @NotNull
    private final Signature signature;

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/reown/android/internal/common/signing/cacao/Cacao$Header;", "", "t", "", "<init>", "(Ljava/lang/String;)V", "getT", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Header {

        @NotNull
        private final String t;

        public Header(@Json(name = "t") @NotNull String t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            this.t = t10;
        }

        public static /* synthetic */ Header copy$default(Header header, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = header.t;
            }
            return header.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getT() {
            return this.t;
        }

        @NotNull
        public final Header copy(@Json(name = "t") @NotNull String t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            return new Header(t10);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.areEqual(this.t, ((Header) other).t);
        }

        @NotNull
        public final String getT() {
            return this.t;
        }

        public int hashCode() {
            return this.t.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(t=" + this.t + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 42\u00020\u0001:\u00014B\u0085\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0087\u0001\u0010-\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u000e8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001d¨\u00065"}, d2 = {"Lcom/reown/android/internal/common/signing/cacao/Cacao$Payload;", "", AuthenticationTokenClaims.JSON_KEY_ISS, "", bf.a.DOMAIN_ATTR, AuthenticationTokenClaims.JSON_KEY_AUD, "version", "nonce", AuthenticationTokenClaims.JSON_KEY_IAT, "nbf", AuthenticationTokenClaims.JSON_KEY_EXP, "statement", "requestId", "resources", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getIss", "()Ljava/lang/String;", "getDomain", "getAud", "getVersion", "getNonce", "getIat", "getNbf", "getExp", "getStatement", "getRequestId", "getResources", "()Ljava/util/List;", "actionsString", "getActionsString", "methods", "getMethods", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Payload {

        @NotNull
        public static final String ATT_KEY = "att";

        @NotNull
        public static final String CURRENT_VERSION = "1";

        @NotNull
        public static final String ISO_8601_PATTERN = "yyyy-MM-dd'T'HH:mm:ssZZZZZ";

        @NotNull
        public static final String RECAPS_PREFIX = "urn:recap:";

        @NotNull
        private final String aud;

        @NotNull
        private final String domain;
        private final String exp;

        @NotNull
        private final String iat;

        @NotNull
        private final String iss;
        private final String nbf;

        @NotNull
        private final String nonce;
        private final String requestId;
        private final List<String> resources;
        private final String statement;

        @NotNull
        private final String version;

        public Payload(@Json(name = AuthenticationTokenClaims.JSON_KEY_ISS) @NotNull String iss, @Json(name = bf.a.DOMAIN_ATTR) @NotNull String domain, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String aud, @Json(name = "version") @NotNull String version, @Json(name = "nonce") @NotNull String nonce, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) @NotNull String iat, @Json(name = "nbf") String str, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) String str2, @Json(name = "statement") String str3, @Json(name = "requestId") String str4, @Json(name = "resources") List<String> list) {
            Intrinsics.checkNotNullParameter(iss, "iss");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(aud, "aud");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(iat, "iat");
            this.iss = iss;
            this.domain = domain;
            this.aud = aud;
            this.version = version;
            this.nonce = nonce;
            this.iat = iat;
            this.nbf = str;
            this.exp = str2;
            this.statement = str3;
            this.requestId = str4;
            this.resources = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Payload copy$default(Payload payload, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = payload.iss;
            }
            if ((i10 & 2) != 0) {
                str2 = payload.domain;
            }
            if ((i10 & 4) != 0) {
                str3 = payload.aud;
            }
            if ((i10 & 8) != 0) {
                str4 = payload.version;
            }
            if ((i10 & 16) != 0) {
                str5 = payload.nonce;
            }
            if ((i10 & 32) != 0) {
                str6 = payload.iat;
            }
            if ((i10 & 64) != 0) {
                str7 = payload.nbf;
            }
            if ((i10 & 128) != 0) {
                str8 = payload.exp;
            }
            if ((i10 & 256) != 0) {
                str9 = payload.statement;
            }
            if ((i10 & 512) != 0) {
                str10 = payload.requestId;
            }
            if ((i10 & 1024) != 0) {
                list = payload.resources;
            }
            String str11 = str10;
            List list2 = list;
            String str12 = str8;
            String str13 = str9;
            String str14 = str6;
            String str15 = str7;
            String str16 = str5;
            String str17 = str3;
            return payload.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIss() {
            return this.iss;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        public final List<String> component11() {
            return this.resources;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAud() {
            return this.aud;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getNonce() {
            return this.nonce;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getIat() {
            return this.iat;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getNbf() {
            return this.nbf;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getExp() {
            return this.exp;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getStatement() {
            return this.statement;
        }

        @NotNull
        public final Payload copy(@Json(name = AuthenticationTokenClaims.JSON_KEY_ISS) @NotNull String iss, @Json(name = bf.a.DOMAIN_ATTR) @NotNull String domain, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String aud, @Json(name = "version") @NotNull String version, @Json(name = "nonce") @NotNull String nonce, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) @NotNull String iat, @Json(name = "nbf") String nbf, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) String exp, @Json(name = "statement") String statement, @Json(name = "requestId") String requestId, @Json(name = "resources") List<String> resources) {
            Intrinsics.checkNotNullParameter(iss, "iss");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(aud, "aud");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(iat, "iat");
            return new Payload(iss, domain, aud, version, nonce, iat, nbf, exp, statement, requestId, resources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.areEqual(this.iss, payload.iss) && Intrinsics.areEqual(this.domain, payload.domain) && Intrinsics.areEqual(this.aud, payload.aud) && Intrinsics.areEqual(this.version, payload.version) && Intrinsics.areEqual(this.nonce, payload.nonce) && Intrinsics.areEqual(this.iat, payload.iat) && Intrinsics.areEqual(this.nbf, payload.nbf) && Intrinsics.areEqual(this.exp, payload.exp) && Intrinsics.areEqual(this.statement, payload.statement) && Intrinsics.areEqual(this.requestId, payload.requestId) && Intrinsics.areEqual(this.resources, payload.resources);
        }

        @NotNull
        public final String getActionsString() throws Exception {
            return CacaoKt.getActionsString(this.resources);
        }

        @NotNull
        public final String getAud() {
            return this.aud;
        }

        @NotNull
        public final String getDomain() {
            return this.domain;
        }

        public final String getExp() {
            return this.exp;
        }

        @NotNull
        public final String getIat() {
            return this.iat;
        }

        @NotNull
        public final String getIss() {
            return this.iss;
        }

        @NotNull
        public final List<String> getMethods() throws Exception {
            return UtilsKt.getMethods(this.resources);
        }

        public final String getNbf() {
            return this.nbf;
        }

        @NotNull
        public final String getNonce() {
            return this.nonce;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final List<String> getResources() {
            return this.resources;
        }

        public final String getStatement() {
            return this.statement;
        }

        @NotNull
        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.iss.hashCode() * 31) + this.domain.hashCode()) * 31) + this.aud.hashCode()) * 31) + this.version.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.iat.hashCode()) * 31;
            String str = this.nbf;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.exp;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.statement;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.requestId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<String> list = this.resources;
            return iHashCode5 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Payload(iss=" + this.iss + ", domain=" + this.domain + ", aud=" + this.aud + ", version=" + this.version + ", nonce=" + this.nonce + ", iat=" + this.iat + ", nbf=" + this.nbf + ", exp=" + this.exp + ", statement=" + this.statement + ", requestId=" + this.requestId + ", resources=" + this.resources + ")";
        }
    }

    public Cacao(@Json(name = "h") @NotNull Header header, @Json(name = "p") @NotNull Payload payload, @Json(name = "s") @NotNull Signature signature) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.header = header;
        this.payload = payload;
        this.signature = signature;
    }

    public static /* synthetic */ Cacao copy$default(Cacao cacao, Header header, Payload payload, Signature signature, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            header = cacao.header;
        }
        if ((i10 & 2) != 0) {
            payload = cacao.payload;
        }
        if ((i10 & 4) != 0) {
            signature = cacao.signature;
        }
        return cacao.copy(header, payload, signature);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Payload getPayload() {
        return this.payload;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Signature getSignature() {
        return this.signature;
    }

    @NotNull
    public final Cacao copy(@Json(name = "h") @NotNull Header header, @Json(name = "p") @NotNull Payload payload, @Json(name = "s") @NotNull Signature signature) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new Cacao(header, payload, signature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cacao)) {
            return false;
        }
        Cacao cacao = (Cacao) other;
        return Intrinsics.areEqual(this.header, cacao.header) && Intrinsics.areEqual(this.payload, cacao.payload) && Intrinsics.areEqual(this.signature, cacao.signature);
    }

    @NotNull
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final Payload getPayload() {
        return this.payload;
    }

    @NotNull
    public final Signature getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return (((this.header.hashCode() * 31) + this.payload.hashCode()) * 31) + this.signature.hashCode();
    }

    @NotNull
    public String toString() {
        return "Cacao(header=" + this.header + ", payload=" + this.payload + ", signature=" + this.signature + ")";
    }

    @Keep
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/reown/android/internal/common/signing/cacao/Cacao$Signature;", "Lcom/reown/android/cacao/SignatureInterface;", "t", "", "s", "m", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getT", "()Ljava/lang/String;", "getS", "getM", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Signature implements SignatureInterface {
        private final String m;

        @NotNull
        private final String s;

        @NotNull
        private final String t;

        public Signature(@Json(name = "t") @NotNull String t10, @Json(name = "s") @NotNull String s10, @Json(name = "m") String str) {
            Intrinsics.checkNotNullParameter(t10, "t");
            Intrinsics.checkNotNullParameter(s10, "s");
            this.t = t10;
            this.s = s10;
            this.m = str;
        }

        public static /* synthetic */ Signature copy$default(Signature signature, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = signature.t;
            }
            if ((i10 & 2) != 0) {
                str2 = signature.s;
            }
            if ((i10 & 4) != 0) {
                str3 = signature.m;
            }
            return signature.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getT() {
            return this.t;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getS() {
            return this.s;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getM() {
            return this.m;
        }

        @NotNull
        public final Signature copy(@Json(name = "t") @NotNull String t10, @Json(name = "s") @NotNull String s10, @Json(name = "m") String m10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            Intrinsics.checkNotNullParameter(s10, "s");
            return new Signature(t10, s10, m10);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signature)) {
                return false;
            }
            Signature signature = (Signature) other;
            return Intrinsics.areEqual(this.t, signature.t) && Intrinsics.areEqual(this.s, signature.s) && Intrinsics.areEqual(this.m, signature.m);
        }

        @Override // com.reown.android.cacao.SignatureInterface
        public String getM() {
            return this.m;
        }

        @Override // com.reown.android.cacao.SignatureInterface
        @NotNull
        public String getS() {
            return this.s;
        }

        @Override // com.reown.android.cacao.SignatureInterface
        @NotNull
        public String getT() {
            return this.t;
        }

        public int hashCode() {
            int iHashCode = ((this.t.hashCode() * 31) + this.s.hashCode()) * 31;
            String str = this.m;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Signature(t=" + this.t + ", s=" + this.s + ", m=" + this.m + ")";
        }

        public /* synthetic */ Signature(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3);
        }
    }
}
