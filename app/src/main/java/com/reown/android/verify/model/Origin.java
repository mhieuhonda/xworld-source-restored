package com.reown.android.verify.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0005\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/reown/android/verify/model/Origin;", "", "attestationId", "", "origin", "isScam", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAttestationId", "()Ljava/lang/String;", "getOrigin", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/verify/model/Origin;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Origin {

    @NotNull
    private final String attestationId;
    private final Boolean isScam;

    @NotNull
    private final String origin;

    public Origin(@NotNull String attestationId, @NotNull String origin, Boolean bool) {
        Intrinsics.checkNotNullParameter(attestationId, "attestationId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.attestationId = attestationId;
        this.origin = origin;
        this.isScam = bool;
    }

    public static /* synthetic */ Origin copy$default(Origin origin, String str, String str2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = origin.attestationId;
        }
        if ((i10 & 2) != 0) {
            str2 = origin.origin;
        }
        if ((i10 & 4) != 0) {
            bool = origin.isScam;
        }
        return origin.copy(str, str2, bool);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttestationId() {
        return this.attestationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsScam() {
        return this.isScam;
    }

    @NotNull
    public final Origin copy(@NotNull String attestationId, @NotNull String origin, Boolean isScam) {
        Intrinsics.checkNotNullParameter(attestationId, "attestationId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new Origin(attestationId, origin, isScam);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Origin)) {
            return false;
        }
        Origin origin = (Origin) other;
        return Intrinsics.areEqual(this.attestationId, origin.attestationId) && Intrinsics.areEqual(this.origin, origin.origin) && Intrinsics.areEqual(this.isScam, origin.isScam);
    }

    @NotNull
    public final String getAttestationId() {
        return this.attestationId;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        int iHashCode = ((this.attestationId.hashCode() * 31) + this.origin.hashCode()) * 31;
        Boolean bool = this.isScam;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isScam() {
        return this.isScam;
    }

    @NotNull
    public String toString() {
        return "Origin(attestationId=" + this.attestationId + ", origin=" + this.origin + ", isScam=" + this.isScam + ")";
    }
}
