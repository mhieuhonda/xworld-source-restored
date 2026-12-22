package com.reown.android.verify.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/reown/android/verify/model/RegisterAttestationBody;", "", "attestationId", "", "origin", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAttestationId", "()Ljava/lang/String;", "getOrigin", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RegisterAttestationBody {

    @NotNull
    private final String attestationId;

    @NotNull
    private final String origin;

    public RegisterAttestationBody(@NotNull String attestationId, @NotNull String origin) {
        Intrinsics.checkNotNullParameter(attestationId, "attestationId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.attestationId = attestationId;
        this.origin = origin;
    }

    public static /* synthetic */ RegisterAttestationBody copy$default(RegisterAttestationBody registerAttestationBody, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = registerAttestationBody.attestationId;
        }
        if ((i10 & 2) != 0) {
            str2 = registerAttestationBody.origin;
        }
        return registerAttestationBody.copy(str, str2);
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

    @NotNull
    public final RegisterAttestationBody copy(@NotNull String attestationId, @NotNull String origin) {
        Intrinsics.checkNotNullParameter(attestationId, "attestationId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new RegisterAttestationBody(attestationId, origin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterAttestationBody)) {
            return false;
        }
        RegisterAttestationBody registerAttestationBody = (RegisterAttestationBody) other;
        return Intrinsics.areEqual(this.attestationId, registerAttestationBody.attestationId) && Intrinsics.areEqual(this.origin, registerAttestationBody.origin);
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
        return (this.attestationId.hashCode() * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegisterAttestationBody(attestationId=" + this.attestationId + ", origin=" + this.origin + ")";
    }
}
