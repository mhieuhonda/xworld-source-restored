package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006!"}, d2 = {"Lpro/xworld/app/net/bean/ProductDeeplink;", "", "type", "", "link", "method", "packageName", "gameName", "subMethod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getLink", "setLink", "(Ljava/lang/String;)V", "getMethod", "getPackageName", "getGameName", "getSubMethod", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductDeeplink {

    @SerializedName("game_name")
    private final String gameName;

    @SerializedName("link")
    private String link;

    @SerializedName("method")
    private final String method;

    @SerializedName("package_name")
    private final String packageName;

    @SerializedName("sub_method")
    private final String subMethod;

    @SerializedName("type")
    private final String type;

    public ProductDeeplink(String str, String str2, String str3, String str4, String str5, String str6) {
        this.type = str;
        this.link = str2;
        this.method = str3;
        this.packageName = str4;
        this.gameName = str5;
        this.subMethod = str6;
    }

    public static /* synthetic */ ProductDeeplink copy$default(ProductDeeplink productDeeplink, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productDeeplink.type;
        }
        if ((i10 & 2) != 0) {
            str2 = productDeeplink.link;
        }
        if ((i10 & 4) != 0) {
            str3 = productDeeplink.method;
        }
        if ((i10 & 8) != 0) {
            str4 = productDeeplink.packageName;
        }
        if ((i10 & 16) != 0) {
            str5 = productDeeplink.gameName;
        }
        if ((i10 & 32) != 0) {
            str6 = productDeeplink.subMethod;
        }
        String str7 = str5;
        String str8 = str6;
        return productDeeplink.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGameName() {
        return this.gameName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubMethod() {
        return this.subMethod;
    }

    @NotNull
    public final ProductDeeplink copy(String type, String link, String method, String packageName, String gameName, String subMethod) {
        return new ProductDeeplink(type, link, method, packageName, gameName, subMethod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDeeplink)) {
            return false;
        }
        ProductDeeplink productDeeplink = (ProductDeeplink) other;
        return Intrinsics.areEqual(this.type, productDeeplink.type) && Intrinsics.areEqual(this.link, productDeeplink.link) && Intrinsics.areEqual(this.method, productDeeplink.method) && Intrinsics.areEqual(this.packageName, productDeeplink.packageName) && Intrinsics.areEqual(this.gameName, productDeeplink.gameName) && Intrinsics.areEqual(this.subMethod, productDeeplink.subMethod);
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSubMethod() {
        return this.subMethod;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.link;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.method;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.packageName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gameName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subMethod;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setLink(String str) {
        this.link = str;
    }

    @NotNull
    public String toString() {
        return "ProductDeeplink(type=" + this.type + ", link=" + this.link + ", method=" + this.method + ", packageName=" + this.packageName + ", gameName=" + this.gameName + ", subMethod=" + this.subMethod + ')';
    }
}
