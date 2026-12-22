package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lpro/xworld/app/net/bean/ConfigInfo;", "", CryptoServicesPermission.GLOBAL_CONFIG, "Lpro/xworld/app/net/bean/GlobalConfig;", "locationInfo", "Lpro/xworld/app/net/bean/LocationConfig;", "signData", "Lpro/xworld/app/net/bean/SignData;", "<init>", "(Lpro/xworld/app/net/bean/GlobalConfig;Lpro/xworld/app/net/bean/LocationConfig;Lpro/xworld/app/net/bean/SignData;)V", "getGlobalConfig", "()Lpro/xworld/app/net/bean/GlobalConfig;", "getLocationInfo", "()Lpro/xworld/app/net/bean/LocationConfig;", "getSignData", "()Lpro/xworld/app/net/bean/SignData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ConfigInfo {

    @SerializedName("global_config")
    private final GlobalConfig globalConfig;

    @SerializedName("location_info")
    private final LocationConfig locationInfo;

    @SerializedName("shms")
    private final SignData signData;

    public ConfigInfo(GlobalConfig globalConfig, LocationConfig locationConfig, SignData signData) {
        this.globalConfig = globalConfig;
        this.locationInfo = locationConfig;
        this.signData = signData;
    }

    public static /* synthetic */ ConfigInfo copy$default(ConfigInfo configInfo, GlobalConfig globalConfig, LocationConfig locationConfig, SignData signData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            globalConfig = configInfo.globalConfig;
        }
        if ((i10 & 2) != 0) {
            locationConfig = configInfo.locationInfo;
        }
        if ((i10 & 4) != 0) {
            signData = configInfo.signData;
        }
        return configInfo.copy(globalConfig, locationConfig, signData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocationConfig getLocationInfo() {
        return this.locationInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SignData getSignData() {
        return this.signData;
    }

    @NotNull
    public final ConfigInfo copy(GlobalConfig globalConfig, LocationConfig locationInfo, SignData signData) {
        return new ConfigInfo(globalConfig, locationInfo, signData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigInfo)) {
            return false;
        }
        ConfigInfo configInfo = (ConfigInfo) other;
        return Intrinsics.areEqual(this.globalConfig, configInfo.globalConfig) && Intrinsics.areEqual(this.locationInfo, configInfo.locationInfo) && Intrinsics.areEqual(this.signData, configInfo.signData);
    }

    public final GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }

    public final LocationConfig getLocationInfo() {
        return this.locationInfo;
    }

    public final SignData getSignData() {
        return this.signData;
    }

    public int hashCode() {
        GlobalConfig globalConfig = this.globalConfig;
        int iHashCode = (globalConfig == null ? 0 : globalConfig.hashCode()) * 31;
        LocationConfig locationConfig = this.locationInfo;
        int iHashCode2 = (iHashCode + (locationConfig == null ? 0 : locationConfig.hashCode())) * 31;
        SignData signData = this.signData;
        return iHashCode2 + (signData != null ? signData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigInfo(globalConfig=" + this.globalConfig + ", locationInfo=" + this.locationInfo + ", signData=" + this.signData + ')';
    }
}
