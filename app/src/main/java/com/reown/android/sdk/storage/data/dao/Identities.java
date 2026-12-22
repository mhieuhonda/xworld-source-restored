package com.reown.android.sdk.storage.data.dao;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012¨\u0006 "}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/Identities;", "", "id", "", org.apache.http.protocol.e.IDENTITY_CODING, "", "accountId", "cacao_payload", "is_owner", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()J", "getIdentity", "()Ljava/lang/String;", "getAccountId", "getCacao_payload", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/sdk/storage/data/dao/Identities;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Identities {

    @NotNull
    private final String accountId;
    private final String cacao_payload;
    private final long id;

    @NotNull
    private final String identity;
    private final Boolean is_owner;

    public Identities(long j10, @NotNull String identity, @NotNull String accountId, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        this.id = j10;
        this.identity = identity;
        this.accountId = accountId;
        this.cacao_payload = str;
        this.is_owner = bool;
    }

    public static /* synthetic */ Identities copy$default(Identities identities, long j10, String str, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = identities.id;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = identities.identity;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            str2 = identities.accountId;
        }
        String str5 = str2;
        if ((i10 & 8) != 0) {
            str3 = identities.cacao_payload;
        }
        String str6 = str3;
        if ((i10 & 16) != 0) {
            bool = identities.is_owner;
        }
        return identities.copy(j11, str4, str5, str6, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdentity() {
        return this.identity;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCacao_payload() {
        return this.cacao_payload;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIs_owner() {
        return this.is_owner;
    }

    @NotNull
    public final Identities copy(long id2, @NotNull String identity, @NotNull String accountId, String cacao_payload, Boolean is_owner) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        return new Identities(id2, identity, accountId, cacao_payload, is_owner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Identities)) {
            return false;
        }
        Identities identities = (Identities) other;
        return this.id == identities.id && Intrinsics.areEqual(this.identity, identities.identity) && Intrinsics.areEqual(this.accountId, identities.accountId) && Intrinsics.areEqual(this.cacao_payload, identities.cacao_payload) && Intrinsics.areEqual(this.is_owner, identities.is_owner);
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    public final String getCacao_payload() {
        return this.cacao_payload;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getIdentity() {
        return this.identity;
    }

    public int hashCode() {
        int iA = ((((a2.k.a(this.id) * 31) + this.identity.hashCode()) * 31) + this.accountId.hashCode()) * 31;
        String str = this.cacao_payload;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.is_owner;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean is_owner() {
        return this.is_owner;
    }

    @NotNull
    public String toString() {
        return "Identities(id=" + this.id + ", identity=" + this.identity + ", accountId=" + this.accountId + ", cacao_payload=" + this.cacao_payload + ", is_owner=" + this.is_owner + ")";
    }
}
