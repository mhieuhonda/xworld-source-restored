package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lpro/xworld/app/net/bean/WalletSwitcher;", "", "deposite", "", "withdraw", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDeposite", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWithdraw", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/WalletSwitcher;", "equals", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletSwitcher {

    @SerializedName("deposite")
    private final Boolean deposite;

    @SerializedName("withdraw")
    private final Boolean withdraw;

    public WalletSwitcher(Boolean bool, Boolean bool2) {
        this.deposite = bool;
        this.withdraw = bool2;
    }

    public static /* synthetic */ WalletSwitcher copy$default(WalletSwitcher walletSwitcher, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = walletSwitcher.deposite;
        }
        if ((i10 & 2) != 0) {
            bool2 = walletSwitcher.withdraw;
        }
        return walletSwitcher.copy(bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getDeposite() {
        return this.deposite;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWithdraw() {
        return this.withdraw;
    }

    @NotNull
    public final WalletSwitcher copy(Boolean deposite, Boolean withdraw) {
        return new WalletSwitcher(deposite, withdraw);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletSwitcher)) {
            return false;
        }
        WalletSwitcher walletSwitcher = (WalletSwitcher) other;
        return Intrinsics.areEqual(this.deposite, walletSwitcher.deposite) && Intrinsics.areEqual(this.withdraw, walletSwitcher.withdraw);
    }

    public final Boolean getDeposite() {
        return this.deposite;
    }

    public final Boolean getWithdraw() {
        return this.withdraw;
    }

    public int hashCode() {
        Boolean bool = this.deposite;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.withdraw;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WalletSwitcher(deposite=" + this.deposite + ", withdraw=" + this.withdraw + ')';
    }
}
