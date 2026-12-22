package com.reown.sign.common.model.vo.clientsync.common;

import bf.a;
import com.facebook.AuthenticationTokenClaims;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0081\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u009e\u0001\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0013R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010+\u001a\u0004\b7\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010+\u001a\u0004\b9\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b;\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\b=\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010+\u001a\u0004\b?\u0010\u0013R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010+\u001a\u0004\bA\u0010\u0013R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bB\u0010.\u001a\u0004\bC\u0010\u0015¨\u0006D"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;", "", "", "type", "", "chains", a.DOMAIN_ATTR, AuthenticationTokenClaims.JSON_KEY_AUD, "nonce", "version", AuthenticationTokenClaims.JSON_KEY_IAT, "nbf", AuthenticationTokenClaims.JSON_KEY_EXP, "statement", "requestId", "resources", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/reown/sign/common/model/vo/clientsync/common/PayloadParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getType", "b", "Ljava/util/List;", "getChains", "c", "getDomain", "d", "getAud", "e", "getNonce", "f", "getVersion", "g", "getIat", "h", "getNbf", "i", "getExp", "j", "getStatement", "k", "getRequestId", "l", "getResources", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PayloadParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final List chains;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String domain;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final String aud;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final String nonce;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    public final String version;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    public final String iat;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public final String nbf;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    public final String exp;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    public final String statement;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    public final String requestId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    public final List resources;

    public PayloadParams(@Json(name = "type") @NotNull String type, @Json(name = "chains") @NotNull List<String> chains, @Json(name = a.DOMAIN_ATTR) @NotNull String domain, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String aud, @Json(name = "nonce") @NotNull String nonce, @Json(name = "version") @NotNull String version, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) @NotNull String iat, @Json(name = "nbf") String str, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) String str2, @Json(name = "statement") String str3, @Json(name = "requestId") String str4, @Json(name = "resources") List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(chains, "chains");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(aud, "aud");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(iat, "iat");
        this.type = type;
        this.chains = chains;
        this.domain = domain;
        this.aud = aud;
        this.nonce = nonce;
        this.version = version;
        this.iat = iat;
        this.nbf = str;
        this.exp = str2;
        this.statement = str3;
        this.requestId = str4;
        this.resources = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayloadParams copy$default(PayloadParams payloadParams, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = payloadParams.type;
        }
        if ((i10 & 2) != 0) {
            list = payloadParams.chains;
        }
        if ((i10 & 4) != 0) {
            str2 = payloadParams.domain;
        }
        if ((i10 & 8) != 0) {
            str3 = payloadParams.aud;
        }
        if ((i10 & 16) != 0) {
            str4 = payloadParams.nonce;
        }
        if ((i10 & 32) != 0) {
            str5 = payloadParams.version;
        }
        if ((i10 & 64) != 0) {
            str6 = payloadParams.iat;
        }
        if ((i10 & 128) != 0) {
            str7 = payloadParams.nbf;
        }
        if ((i10 & 256) != 0) {
            str8 = payloadParams.exp;
        }
        if ((i10 & 512) != 0) {
            str9 = payloadParams.statement;
        }
        if ((i10 & 1024) != 0) {
            str10 = payloadParams.requestId;
        }
        if ((i10 & 2048) != 0) {
            list2 = payloadParams.resources;
        }
        String str11 = str10;
        List list3 = list2;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str4;
        String str17 = str5;
        return payloadParams.copy(str, list, str2, str3, str16, str17, str14, str15, str12, str13, str11, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStatement() {
        return this.statement;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final List<String> component12() {
        return this.resources;
    }

    @NotNull
    public final List<String> component2() {
        return this.chains;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAud() {
        return this.aud;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIat() {
        return this.iat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNbf() {
        return this.nbf;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExp() {
        return this.exp;
    }

    @NotNull
    public final PayloadParams copy(@Json(name = "type") @NotNull String type, @Json(name = "chains") @NotNull List<String> chains, @Json(name = a.DOMAIN_ATTR) @NotNull String domain, @Json(name = AuthenticationTokenClaims.JSON_KEY_AUD) @NotNull String aud, @Json(name = "nonce") @NotNull String nonce, @Json(name = "version") @NotNull String version, @Json(name = AuthenticationTokenClaims.JSON_KEY_IAT) @NotNull String iat, @Json(name = "nbf") String nbf, @Json(name = AuthenticationTokenClaims.JSON_KEY_EXP) String exp, @Json(name = "statement") String statement, @Json(name = "requestId") String requestId, @Json(name = "resources") List<String> resources) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(chains, "chains");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(aud, "aud");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(iat, "iat");
        return new PayloadParams(type, chains, domain, aud, nonce, version, iat, nbf, exp, statement, requestId, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayloadParams)) {
            return false;
        }
        PayloadParams payloadParams = (PayloadParams) other;
        return Intrinsics.areEqual(this.type, payloadParams.type) && Intrinsics.areEqual(this.chains, payloadParams.chains) && Intrinsics.areEqual(this.domain, payloadParams.domain) && Intrinsics.areEqual(this.aud, payloadParams.aud) && Intrinsics.areEqual(this.nonce, payloadParams.nonce) && Intrinsics.areEqual(this.version, payloadParams.version) && Intrinsics.areEqual(this.iat, payloadParams.iat) && Intrinsics.areEqual(this.nbf, payloadParams.nbf) && Intrinsics.areEqual(this.exp, payloadParams.exp) && Intrinsics.areEqual(this.statement, payloadParams.statement) && Intrinsics.areEqual(this.requestId, payloadParams.requestId) && Intrinsics.areEqual(this.resources, payloadParams.resources);
    }

    @NotNull
    public final String getAud() {
        return this.aud;
    }

    @NotNull
    public final List<String> getChains() {
        return this.chains;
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
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.type.hashCode() * 31) + this.chains.hashCode()) * 31) + this.domain.hashCode()) * 31) + this.aud.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.version.hashCode()) * 31) + this.iat.hashCode()) * 31;
        String str = this.nbf;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.exp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statement;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.requestId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.resources;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PayloadParams(type=" + this.type + ", chains=" + this.chains + ", domain=" + this.domain + ", aud=" + this.aud + ", nonce=" + this.nonce + ", version=" + this.version + ", iat=" + this.iat + ", nbf=" + this.nbf + ", exp=" + this.exp + ", statement=" + this.statement + ", requestId=" + this.requestId + ", resources=" + this.resources + ")";
    }
}
