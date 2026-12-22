package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lpro/xworld/app/net/bean/CWallet;", "", "ctokenKusdt", "", "ctokenKther", "ctokenContribute", "ctokenHappy", "ctokenKtherUsdt", "ctokenContributeUsdt", "ctokenHappyUsdt", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCtokenKusdt", "()Ljava/lang/String;", "getCtokenKther", "getCtokenContribute", "getCtokenHappy", "getCtokenKtherUsdt", "getCtokenContributeUsdt", "getCtokenHappyUsdt", "getAddress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CWallet {

    @SerializedName("address")
    private final String address;

    @SerializedName("ctoken_contribute")
    private final String ctokenContribute;

    @SerializedName("ctoken_contribute_usdt_value")
    private final String ctokenContributeUsdt;

    @SerializedName("ctoken_happy")
    private final String ctokenHappy;

    @SerializedName("ctoken_happy_usdt_value")
    private final String ctokenHappyUsdt;

    @SerializedName("ctoken_kther")
    private final String ctokenKther;

    @SerializedName("ctoken_kther_usdt_value")
    private final String ctokenKtherUsdt;

    @SerializedName("ctoken_kusdt")
    private final String ctokenKusdt;

    public CWallet(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.ctokenKusdt = str;
        this.ctokenKther = str2;
        this.ctokenContribute = str3;
        this.ctokenHappy = str4;
        this.ctokenKtherUsdt = str5;
        this.ctokenContributeUsdt = str6;
        this.ctokenHappyUsdt = str7;
        this.address = str8;
    }

    public static /* synthetic */ CWallet copy$default(CWallet cWallet, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cWallet.ctokenKusdt;
        }
        if ((i10 & 2) != 0) {
            str2 = cWallet.ctokenKther;
        }
        if ((i10 & 4) != 0) {
            str3 = cWallet.ctokenContribute;
        }
        if ((i10 & 8) != 0) {
            str4 = cWallet.ctokenHappy;
        }
        if ((i10 & 16) != 0) {
            str5 = cWallet.ctokenKtherUsdt;
        }
        if ((i10 & 32) != 0) {
            str6 = cWallet.ctokenContributeUsdt;
        }
        if ((i10 & 64) != 0) {
            str7 = cWallet.ctokenHappyUsdt;
        }
        if ((i10 & 128) != 0) {
            str8 = cWallet.address;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return cWallet.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtokenKusdt() {
        return this.ctokenKusdt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtokenKther() {
        return this.ctokenKther;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtokenContribute() {
        return this.ctokenContribute;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtokenHappy() {
        return this.ctokenHappy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtokenKtherUsdt() {
        return this.ctokenKtherUsdt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtokenContributeUsdt() {
        return this.ctokenContributeUsdt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCtokenHappyUsdt() {
        return this.ctokenHappyUsdt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final CWallet copy(String ctokenKusdt, String ctokenKther, String ctokenContribute, String ctokenHappy, String ctokenKtherUsdt, String ctokenContributeUsdt, String ctokenHappyUsdt, String address) {
        return new CWallet(ctokenKusdt, ctokenKther, ctokenContribute, ctokenHappy, ctokenKtherUsdt, ctokenContributeUsdt, ctokenHappyUsdt, address);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CWallet)) {
            return false;
        }
        CWallet cWallet = (CWallet) other;
        return Intrinsics.areEqual(this.ctokenKusdt, cWallet.ctokenKusdt) && Intrinsics.areEqual(this.ctokenKther, cWallet.ctokenKther) && Intrinsics.areEqual(this.ctokenContribute, cWallet.ctokenContribute) && Intrinsics.areEqual(this.ctokenHappy, cWallet.ctokenHappy) && Intrinsics.areEqual(this.ctokenKtherUsdt, cWallet.ctokenKtherUsdt) && Intrinsics.areEqual(this.ctokenContributeUsdt, cWallet.ctokenContributeUsdt) && Intrinsics.areEqual(this.ctokenHappyUsdt, cWallet.ctokenHappyUsdt) && Intrinsics.areEqual(this.address, cWallet.address);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getCtokenContribute() {
        return this.ctokenContribute;
    }

    public final String getCtokenContributeUsdt() {
        return this.ctokenContributeUsdt;
    }

    public final String getCtokenHappy() {
        return this.ctokenHappy;
    }

    public final String getCtokenHappyUsdt() {
        return this.ctokenHappyUsdt;
    }

    public final String getCtokenKther() {
        return this.ctokenKther;
    }

    public final String getCtokenKtherUsdt() {
        return this.ctokenKtherUsdt;
    }

    public final String getCtokenKusdt() {
        return this.ctokenKusdt;
    }

    public int hashCode() {
        String str = this.ctokenKusdt;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctokenKther;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctokenContribute;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctokenHappy;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctokenKtherUsdt;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ctokenContributeUsdt;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ctokenHappyUsdt;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.address;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CWallet(ctokenKusdt=" + this.ctokenKusdt + ", ctokenKther=" + this.ctokenKther + ", ctokenContribute=" + this.ctokenContribute + ", ctokenHappy=" + this.ctokenHappy + ", ctokenKtherUsdt=" + this.ctokenKtherUsdt + ", ctokenContributeUsdt=" + this.ctokenContributeUsdt + ", ctokenHappyUsdt=" + this.ctokenHappyUsdt + ", address=" + this.address + ')';
    }

    public /* synthetic */ CWallet(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8);
    }
}
