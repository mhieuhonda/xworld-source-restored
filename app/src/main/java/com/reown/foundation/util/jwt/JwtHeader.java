package com.reown.foundation.util.jwt;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v8.a;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR \u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\b\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000e\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/reown/foundation/util/jwt/JwtHeader;", "", "", "algorithm", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getAlgorithm", "()Ljava/lang/String;", "b", "getType", "c", "getEncoded", "getEncoded$annotations", "()V", "encoded", "Companion", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JwtHeader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JwtHeader f20392d = new JwtHeader("EdDSA", "JWT");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String algorithm;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String encoded;

    /* JADX INFO: renamed from: com.reown.foundation.util.jwt.JwtHeader$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final JwtHeader getEdDSA() {
            return JwtHeader.f20392d;
        }

        public Companion() {
        }
    }

    public JwtHeader(@Json(name = "alg") @NotNull String algorithm, @Json(name = ClientData.KEY_TYPE) @NotNull String type) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(type, "type");
        this.algorithm = algorithm;
        this.type = type;
        this.encoded = a.encodeJSON(this);
    }

    @Json(ignore = true)
    public static /* synthetic */ void getEncoded$annotations() {
    }

    @NotNull
    public final String getAlgorithm() {
        return this.algorithm;
    }

    @NotNull
    public final String getEncoded() {
        return this.encoded;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
