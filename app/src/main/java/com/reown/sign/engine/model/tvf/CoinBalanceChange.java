package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.SignAndExecute$CoinBalanceChange, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r¨\u0006!"}, d2 = {"com/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange", "", "", "owner", "coin_type", "", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Long;", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOwner", "b", "getCoin_type", "c", "Ljava/lang/Long;", "getAmount", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CoinBalanceChange {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String coin_type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long amount;

    public CoinBalanceChange(String str, String str2, Long l10) {
        this.owner = str;
        this.coin_type = str2;
        this.amount = l10;
    }

    public static /* synthetic */ CoinBalanceChange copy$default(CoinBalanceChange coinBalanceChange, String str, String str2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = coinBalanceChange.owner;
        }
        if ((i10 & 2) != 0) {
            str2 = coinBalanceChange.coin_type;
        }
        if ((i10 & 4) != 0) {
            l10 = coinBalanceChange.amount;
        }
        return coinBalanceChange.copy(str, str2, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCoin_type() {
        return this.coin_type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getAmount() {
        return this.amount;
    }

    @NotNull
    public final CoinBalanceChange copy(String owner, String coin_type, Long amount) {
        return new CoinBalanceChange(owner, coin_type, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoinBalanceChange)) {
            return false;
        }
        CoinBalanceChange coinBalanceChange = (CoinBalanceChange) other;
        return Intrinsics.areEqual(this.owner, coinBalanceChange.owner) && Intrinsics.areEqual(this.coin_type, coinBalanceChange.coin_type) && Intrinsics.areEqual(this.amount, coinBalanceChange.amount);
    }

    public final Long getAmount() {
        return this.amount;
    }

    public final String getCoin_type() {
        return this.coin_type;
    }

    public final String getOwner() {
        return this.owner;
    }

    public int hashCode() {
        String str = this.owner;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coin_type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.amount;
        return iHashCode2 + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CoinBalanceChange(owner=" + this.owner + ", coin_type=" + this.coin_type + ", amount=" + this.amount + ")";
    }
}
