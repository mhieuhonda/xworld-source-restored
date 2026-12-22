package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J^\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u0010\u0013¨\u00060"}, d2 = {"Lcom/reown/sign/engine/model/tvf/RawData;", "", "", "expiration", "", "Lcom/reown/sign/engine/model/tvf/Contract;", "contract", "", "ref_block_hash", "fee_limit", TapjoyConstants.TJC_TIMESTAMP, "ref_block_bytes", "<init>", "(Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/RawData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "getExpiration", "b", "Ljava/util/List;", "getContract", "c", "Ljava/lang/String;", "getRef_block_hash", "d", "getFee_limit", "e", "getTimestamp", "f", "getRef_block_bytes", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RawData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long expiration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final List contract;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String ref_block_hash;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long fee_limit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long timestamp;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    public final String ref_block_bytes;

    public RawData(Long l10, List<Contract> list, String str, Long l11, Long l12, String str2) {
        this.expiration = l10;
        this.contract = list;
        this.ref_block_hash = str;
        this.fee_limit = l11;
        this.timestamp = l12;
        this.ref_block_bytes = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RawData copy$default(RawData rawData, Long l10, List list, String str, Long l11, Long l12, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = rawData.expiration;
        }
        if ((i10 & 2) != 0) {
            list = rawData.contract;
        }
        if ((i10 & 4) != 0) {
            str = rawData.ref_block_hash;
        }
        if ((i10 & 8) != 0) {
            l11 = rawData.fee_limit;
        }
        if ((i10 & 16) != 0) {
            l12 = rawData.timestamp;
        }
        if ((i10 & 32) != 0) {
            str2 = rawData.ref_block_bytes;
        }
        Long l13 = l12;
        String str3 = str2;
        return rawData.copy(l10, list, str, l11, l13, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getExpiration() {
        return this.expiration;
    }

    public final List<Contract> component2() {
        return this.contract;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRef_block_hash() {
        return this.ref_block_hash;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getFee_limit() {
        return this.fee_limit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRef_block_bytes() {
        return this.ref_block_bytes;
    }

    @NotNull
    public final RawData copy(Long expiration, List<Contract> contract, String ref_block_hash, Long fee_limit, Long timestamp, String ref_block_bytes) {
        return new RawData(expiration, contract, ref_block_hash, fee_limit, timestamp, ref_block_bytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawData)) {
            return false;
        }
        RawData rawData = (RawData) other;
        return Intrinsics.areEqual(this.expiration, rawData.expiration) && Intrinsics.areEqual(this.contract, rawData.contract) && Intrinsics.areEqual(this.ref_block_hash, rawData.ref_block_hash) && Intrinsics.areEqual(this.fee_limit, rawData.fee_limit) && Intrinsics.areEqual(this.timestamp, rawData.timestamp) && Intrinsics.areEqual(this.ref_block_bytes, rawData.ref_block_bytes);
    }

    public final List<Contract> getContract() {
        return this.contract;
    }

    public final Long getExpiration() {
        return this.expiration;
    }

    public final Long getFee_limit() {
        return this.fee_limit;
    }

    public final String getRef_block_bytes() {
        return this.ref_block_bytes;
    }

    public final String getRef_block_hash() {
        return this.ref_block_hash;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        Long l10 = this.expiration;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        List list = this.contract;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.ref_block_hash;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l11 = this.fee_limit;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.timestamp;
        int iHashCode5 = (iHashCode4 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str2 = this.ref_block_bytes;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RawData(expiration=" + this.expiration + ", contract=" + this.contract + ", ref_block_hash=" + this.ref_block_hash + ", fee_limit=" + this.fee_limit + ", timestamp=" + this.timestamp + ", ref_block_bytes=" + this.ref_block_bytes + ")";
    }
}
