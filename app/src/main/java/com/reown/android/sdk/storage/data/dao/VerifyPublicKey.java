package com.reown.android.sdk.storage.data.dao;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/VerifyPublicKey;", "", v8.a.DID_METHOD_KEY, "", "expires_at", "", "<init>", "(Ljava/lang/String;J)V", "getKey", "()Ljava/lang/String;", "getExpires_at", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VerifyPublicKey {
    private final long expires_at;

    @NotNull
    private final String key;

    public VerifyPublicKey(@NotNull String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.expires_at = j10;
    }

    public static /* synthetic */ VerifyPublicKey copy$default(VerifyPublicKey verifyPublicKey, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = verifyPublicKey.key;
        }
        if ((i10 & 2) != 0) {
            j10 = verifyPublicKey.expires_at;
        }
        return verifyPublicKey.copy(str, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpires_at() {
        return this.expires_at;
    }

    @NotNull
    public final VerifyPublicKey copy(@NotNull String key, long expires_at) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new VerifyPublicKey(key, expires_at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyPublicKey)) {
            return false;
        }
        VerifyPublicKey verifyPublicKey = (VerifyPublicKey) other;
        return Intrinsics.areEqual(this.key, verifyPublicKey.key) && this.expires_at == verifyPublicKey.expires_at;
    }

    public final long getExpires_at() {
        return this.expires_at;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + a2.k.a(this.expires_at);
    }

    @NotNull
    public String toString() {
        return "VerifyPublicKey(key=" + this.key + ", expires_at=" + this.expires_at + ")";
    }
}
