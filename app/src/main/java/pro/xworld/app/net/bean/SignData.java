package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lpro/xworld/app/net/bean/SignData;", "", "sign", "", "apps", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSign", "()Ljava/lang/String;", "getApps", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SignData {

    @SerializedName("app_list")
    private final List<String> apps;

    @SerializedName("sign")
    private final String sign;

    public SignData(String str, List<String> list) {
        this.sign = str;
        this.apps = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignData copy$default(SignData signData, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signData.sign;
        }
        if ((i10 & 2) != 0) {
            list = signData.apps;
        }
        return signData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    public final List<String> component2() {
        return this.apps;
    }

    @NotNull
    public final SignData copy(String sign, List<String> apps) {
        return new SignData(sign, apps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignData)) {
            return false;
        }
        SignData signData = (SignData) other;
        return Intrinsics.areEqual(this.sign, signData.sign) && Intrinsics.areEqual(this.apps, signData.apps);
    }

    public final List<String> getApps() {
        return this.apps;
    }

    public final String getSign() {
        return this.sign;
    }

    public int hashCode() {
        String str = this.sign;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.apps;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SignData(sign=" + this.sign + ", apps=" + this.apps + ')';
    }
}
