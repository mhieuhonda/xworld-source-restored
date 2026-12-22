package com.reown.sign.common.model.vo.clientsync.common;

import com.reown.android.internal.common.model.AppMetaData;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/common/Requester;", "", "", "publicKey", "Lcom/reown/android/internal/common/model/AppMetaData;", "metadata", "<init>", "(Ljava/lang/String;Lcom/reown/android/internal/common/model/AppMetaData;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/android/internal/common/model/AppMetaData;", "copy", "(Ljava/lang/String;Lcom/reown/android/internal/common/model/AppMetaData;)Lcom/reown/sign/common/model/vo/clientsync/common/Requester;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPublicKey", "b", "Lcom/reown/android/internal/common/model/AppMetaData;", "getMetadata", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Requester {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String publicKey;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final AppMetaData metadata;

    public Requester(@Json(name = "publicKey") @NotNull String publicKey, @Json(name = "metadata") @NotNull AppMetaData metadata) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.publicKey = publicKey;
        this.metadata = metadata;
    }

    public static /* synthetic */ Requester copy$default(Requester requester, String str, AppMetaData appMetaData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = requester.publicKey;
        }
        if ((i10 & 2) != 0) {
            appMetaData = requester.metadata;
        }
        return requester.copy(str, appMetaData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AppMetaData getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final Requester copy(@Json(name = "publicKey") @NotNull String publicKey, @Json(name = "metadata") @NotNull AppMetaData metadata) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new Requester(publicKey, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Requester)) {
            return false;
        }
        Requester requester = (Requester) other;
        return Intrinsics.areEqual(this.publicKey, requester.publicKey) && Intrinsics.areEqual(this.metadata, requester.metadata);
    }

    @NotNull
    public final AppMetaData getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        return (this.publicKey.hashCode() * 31) + this.metadata.hashCode();
    }

    @NotNull
    public String toString() {
        return "Requester(publicKey=" + this.publicKey + ", metadata=" + this.metadata + ")";
    }
}
