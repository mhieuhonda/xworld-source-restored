package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lpro/xworld/app/net/bean/LocationConfig;", "", "countryCode", "", "domains", "Lpro/xworld/app/net/bean/Domains;", "<init>", "(Ljava/lang/String;Lpro/xworld/app/net/bean/Domains;)V", "getCountryCode", "()Ljava/lang/String;", "getDomains", "()Lpro/xworld/app/net/bean/Domains;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationConfig {

    @SerializedName("country_code")
    private final String countryCode;

    @SerializedName("domains")
    private final Domains domains;

    public LocationConfig(String str, Domains domains) {
        this.countryCode = str;
        this.domains = domains;
    }

    public static /* synthetic */ LocationConfig copy$default(LocationConfig locationConfig, String str, Domains domains, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = locationConfig.countryCode;
        }
        if ((i10 & 2) != 0) {
            domains = locationConfig.domains;
        }
        return locationConfig.copy(str, domains);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Domains getDomains() {
        return this.domains;
    }

    @NotNull
    public final LocationConfig copy(String countryCode, Domains domains) {
        return new LocationConfig(countryCode, domains);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationConfig)) {
            return false;
        }
        LocationConfig locationConfig = (LocationConfig) other;
        return Intrinsics.areEqual(this.countryCode, locationConfig.countryCode) && Intrinsics.areEqual(this.domains, locationConfig.domains);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Domains getDomains() {
        return this.domains;
    }

    public int hashCode() {
        String str = this.countryCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Domains domains = this.domains;
        return iHashCode + (domains != null ? domains.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LocationConfig(countryCode=" + this.countryCode + ", domains=" + this.domains + ')';
    }
}
