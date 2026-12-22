package com.reown.android.verify.model;

import androidx.compose.animation.f;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, d2 = {"Lcom/reown/android/verify/model/JWK;", "", "crv", "", "ext", "", "keyOps", "", "kty", "x", "y", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCrv", "()Ljava/lang/String;", "getExt", "()Z", "getKeyOps", "()Ljava/util/List;", "getKty", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JWK {

    @NotNull
    private final String crv;
    private final boolean ext;

    @NotNull
    private final List<String> keyOps;

    @NotNull
    private final String kty;

    @NotNull
    private final String x;

    @NotNull
    private final String y;

    public JWK(@Json(name = "crv") @NotNull String crv, @Json(name = "ext") boolean z10, @Json(name = "key_ops") @NotNull List<String> keyOps, @Json(name = "kty") @NotNull String kty, @Json(name = "x") @NotNull String x10, @Json(name = "y") @NotNull String y10) {
        Intrinsics.checkNotNullParameter(crv, "crv");
        Intrinsics.checkNotNullParameter(keyOps, "keyOps");
        Intrinsics.checkNotNullParameter(kty, "kty");
        Intrinsics.checkNotNullParameter(x10, "x");
        Intrinsics.checkNotNullParameter(y10, "y");
        this.crv = crv;
        this.ext = z10;
        this.keyOps = keyOps;
        this.kty = kty;
        this.x = x10;
        this.y = y10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JWK copy$default(JWK jwk, String str, boolean z10, List list, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jwk.crv;
        }
        if ((i10 & 2) != 0) {
            z10 = jwk.ext;
        }
        if ((i10 & 4) != 0) {
            list = jwk.keyOps;
        }
        if ((i10 & 8) != 0) {
            str2 = jwk.kty;
        }
        if ((i10 & 16) != 0) {
            str3 = jwk.x;
        }
        if ((i10 & 32) != 0) {
            str4 = jwk.y;
        }
        String str5 = str3;
        String str6 = str4;
        return jwk.copy(str, z10, list, str2, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCrv() {
        return this.crv;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getExt() {
        return this.ext;
    }

    @NotNull
    public final List<String> component3() {
        return this.keyOps;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getKty() {
        return this.kty;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getX() {
        return this.x;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getY() {
        return this.y;
    }

    @NotNull
    public final JWK copy(@Json(name = "crv") @NotNull String crv, @Json(name = "ext") boolean ext, @Json(name = "key_ops") @NotNull List<String> keyOps, @Json(name = "kty") @NotNull String kty, @Json(name = "x") @NotNull String x10, @Json(name = "y") @NotNull String y10) {
        Intrinsics.checkNotNullParameter(crv, "crv");
        Intrinsics.checkNotNullParameter(keyOps, "keyOps");
        Intrinsics.checkNotNullParameter(kty, "kty");
        Intrinsics.checkNotNullParameter(x10, "x");
        Intrinsics.checkNotNullParameter(y10, "y");
        return new JWK(crv, ext, keyOps, kty, x10, y10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JWK)) {
            return false;
        }
        JWK jwk = (JWK) other;
        return Intrinsics.areEqual(this.crv, jwk.crv) && this.ext == jwk.ext && Intrinsics.areEqual(this.keyOps, jwk.keyOps) && Intrinsics.areEqual(this.kty, jwk.kty) && Intrinsics.areEqual(this.x, jwk.x) && Intrinsics.areEqual(this.y, jwk.y);
    }

    @NotNull
    public final String getCrv() {
        return this.crv;
    }

    public final boolean getExt() {
        return this.ext;
    }

    @NotNull
    public final List<String> getKeyOps() {
        return this.keyOps;
    }

    @NotNull
    public final String getKty() {
        return this.kty;
    }

    @NotNull
    public final String getX() {
        return this.x;
    }

    @NotNull
    public final String getY() {
        return this.y;
    }

    public int hashCode() {
        return (((((((((this.crv.hashCode() * 31) + f.a(this.ext)) * 31) + this.keyOps.hashCode()) * 31) + this.kty.hashCode()) * 31) + this.x.hashCode()) * 31) + this.y.hashCode();
    }

    @NotNull
    public String toString() {
        return "JWK(crv=" + this.crv + ", ext=" + this.ext + ", keyOps=" + this.keyOps + ", kty=" + this.kty + ", x=" + this.x + ", y=" + this.y + ")";
    }
}
