package com.reown.android.internal.common.model;

import com.vk.silentauth.SilentAuthInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.f;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ|\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0017R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001bR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b3\u0010\u0019R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b4\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u0010\u001f¨\u00067"}, d2 = {"Lcom/reown/android/internal/common/model/IrnParams;", "", "Lcom/reown/android/internal/common/model/Tags;", "tag", "Lq8/f;", SilentAuthInfo.KEY_TTL, "", "correlationId", "", "", "rpcMethods", "chainId", "txHashes", "contractAddresses", "", "prompt", "<init>", "(Lcom/reown/android/internal/common/model/Tags;Lq8/f;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "component1", "()Lcom/reown/android/internal/common/model/Tags;", "component2", "()Lq8/f;", "component3", "()Ljava/lang/Long;", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "()Z", "copy", "(Lcom/reown/android/internal/common/model/Tags;Lq8/f;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)Lcom/reown/android/internal/common/model/IrnParams;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/reown/android/internal/common/model/Tags;", "getTag", "Lq8/f;", "getTtl", "Ljava/lang/Long;", "getCorrelationId", "Ljava/util/List;", "getRpcMethods", "Ljava/lang/String;", "getChainId", "getTxHashes", "getContractAddresses", "Z", "getPrompt", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IrnParams {
    private final String chainId;
    private final List<String> contractAddresses;
    private final Long correlationId;
    private final boolean prompt;
    private final List<String> rpcMethods;

    @NotNull
    private final Tags tag;

    @NotNull
    private final f ttl;
    private final List<String> txHashes;

    public IrnParams(@NotNull Tags tag, @NotNull f ttl, Long l10, List<String> list, String str, List<String> list2, List<String> list3, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(ttl, "ttl");
        this.tag = tag;
        this.ttl = ttl;
        this.correlationId = l10;
        this.rpcMethods = list;
        this.chainId = str;
        this.txHashes = list2;
        this.contractAddresses = list3;
        this.prompt = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IrnParams copy$default(IrnParams irnParams, Tags tags, f fVar, Long l10, List list, String str, List list2, List list3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tags = irnParams.tag;
        }
        if ((i10 & 2) != 0) {
            fVar = irnParams.ttl;
        }
        if ((i10 & 4) != 0) {
            l10 = irnParams.correlationId;
        }
        if ((i10 & 8) != 0) {
            list = irnParams.rpcMethods;
        }
        if ((i10 & 16) != 0) {
            str = irnParams.chainId;
        }
        if ((i10 & 32) != 0) {
            list2 = irnParams.txHashes;
        }
        if ((i10 & 64) != 0) {
            list3 = irnParams.contractAddresses;
        }
        if ((i10 & 128) != 0) {
            z10 = irnParams.prompt;
        }
        List list4 = list3;
        boolean z11 = z10;
        String str2 = str;
        List list5 = list2;
        return irnParams.copy(tags, fVar, l10, list, str2, list5, list4, z11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Tags getTag() {
        return this.tag;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final f getTtl() {
        return this.ttl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCorrelationId() {
        return this.correlationId;
    }

    public final List<String> component4() {
        return this.rpcMethods;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChainId() {
        return this.chainId;
    }

    public final List<String> component6() {
        return this.txHashes;
    }

    public final List<String> component7() {
        return this.contractAddresses;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPrompt() {
        return this.prompt;
    }

    @NotNull
    public final IrnParams copy(@NotNull Tags tag, @NotNull f ttl, Long correlationId, List<String> rpcMethods, String chainId, List<String> txHashes, List<String> contractAddresses, boolean prompt) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(ttl, "ttl");
        return new IrnParams(tag, ttl, correlationId, rpcMethods, chainId, txHashes, contractAddresses, prompt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IrnParams)) {
            return false;
        }
        IrnParams irnParams = (IrnParams) other;
        return this.tag == irnParams.tag && Intrinsics.areEqual(this.ttl, irnParams.ttl) && Intrinsics.areEqual(this.correlationId, irnParams.correlationId) && Intrinsics.areEqual(this.rpcMethods, irnParams.rpcMethods) && Intrinsics.areEqual(this.chainId, irnParams.chainId) && Intrinsics.areEqual(this.txHashes, irnParams.txHashes) && Intrinsics.areEqual(this.contractAddresses, irnParams.contractAddresses) && this.prompt == irnParams.prompt;
    }

    public final String getChainId() {
        return this.chainId;
    }

    public final List<String> getContractAddresses() {
        return this.contractAddresses;
    }

    public final Long getCorrelationId() {
        return this.correlationId;
    }

    public final boolean getPrompt() {
        return this.prompt;
    }

    public final List<String> getRpcMethods() {
        return this.rpcMethods;
    }

    @NotNull
    public final Tags getTag() {
        return this.tag;
    }

    @NotNull
    public final f getTtl() {
        return this.ttl;
    }

    public final List<String> getTxHashes() {
        return this.txHashes;
    }

    public int hashCode() {
        int iHashCode = ((this.tag.hashCode() * 31) + this.ttl.hashCode()) * 31;
        Long l10 = this.correlationId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        List<String> list = this.rpcMethods;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.chainId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.txHashes;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.contractAddresses;
        return ((iHashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31) + androidx.compose.animation.f.a(this.prompt);
    }

    @NotNull
    public String toString() {
        return "IrnParams(tag=" + this.tag + ", ttl=" + this.ttl + ", correlationId=" + this.correlationId + ", rpcMethods=" + this.rpcMethods + ", chainId=" + this.chainId + ", txHashes=" + this.txHashes + ", contractAddresses=" + this.contractAddresses + ", prompt=" + this.prompt + ")";
    }

    public /* synthetic */ IrnParams(Tags tags, f fVar, Long l10, List list, String str, List list2, List list3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(tags, fVar, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : list2, (i10 & 64) != 0 ? null : list3, (i10 & 128) != 0 ? false : z10);
    }
}
