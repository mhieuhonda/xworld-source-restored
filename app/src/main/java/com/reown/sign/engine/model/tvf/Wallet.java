package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/reown/sign/engine/model/tvf/Wallet;", "", "", "id", "Lcom/reown/sign/engine/model/tvf/WalletCapabilities;", "capabilities", "<init>", "(Ljava/lang/String;Lcom/reown/sign/engine/model/tvf/WalletCapabilities;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/sign/engine/model/tvf/WalletCapabilities;", "copy", "(Ljava/lang/String;Lcom/reown/sign/engine/model/tvf/WalletCapabilities;)Lcom/reown/sign/engine/model/tvf/Wallet;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "b", "Lcom/reown/sign/engine/model/tvf/WalletCapabilities;", "getCapabilities", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Wallet {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final WalletCapabilities capabilities;

    public Wallet(@NotNull String id2, WalletCapabilities walletCapabilities) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.id = id2;
        this.capabilities = walletCapabilities;
    }

    public static /* synthetic */ Wallet copy$default(Wallet wallet, String str, WalletCapabilities walletCapabilities, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wallet.id;
        }
        if ((i10 & 2) != 0) {
            walletCapabilities = wallet.capabilities;
        }
        return wallet.copy(str, walletCapabilities);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WalletCapabilities getCapabilities() {
        return this.capabilities;
    }

    @NotNull
    public final Wallet copy(@NotNull String id2, WalletCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new Wallet(id2, capabilities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Wallet)) {
            return false;
        }
        Wallet wallet = (Wallet) other;
        return Intrinsics.areEqual(this.id, wallet.id) && Intrinsics.areEqual(this.capabilities, wallet.capabilities);
    }

    public final WalletCapabilities getCapabilities() {
        return this.capabilities;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        WalletCapabilities walletCapabilities = this.capabilities;
        return iHashCode + (walletCapabilities == null ? 0 : walletCapabilities.hashCode());
    }

    @NotNull
    public String toString() {
        return "Wallet(id=" + this.id + ", capabilities=" + this.capabilities + ")";
    }
}
