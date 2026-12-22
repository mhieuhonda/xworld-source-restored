package pro.xworld.app.net.report.helper;

import a2.k;
import androidx.annotation.Keep;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TapjoyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003JY\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0005HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015¨\u00061"}, d2 = {"Lpro/xworld/app/net/report/helper/BatteryData;", "", "ts", "", "status", "", FirebaseAnalytics.Param.LEVEL, "scale", "temperature", "plugged", IntegrityManager.INTEGRITY_TYPE_HEALTH, TapjoyConstants.TJC_DEVICE_SCREEN_BRIGHTNESS, "<init>", "(JIIIIIII)V", "getTs", "()J", "setTs", "(J)V", "getStatus", "()I", "setStatus", "(I)V", "getLevel", "setLevel", "getScale", "setScale", "getTemperature", "setTemperature", "getPlugged", "setPlugged", "getHealth", "setHealth", "getBrightness", "setBrightness", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BatteryData {
    private int brightness;
    private int health;
    private int level;
    private int plugged;
    private int scale;
    private int status;
    private int temperature;
    private long ts;

    public BatteryData() {
        this(0L, 0, 0, 0, 0, 0, 0, 0, 255, null);
    }

    public static /* synthetic */ BatteryData copy$default(BatteryData batteryData, long j10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            j10 = batteryData.ts;
        }
        long j11 = j10;
        if ((i17 & 2) != 0) {
            i10 = batteryData.status;
        }
        int i18 = i10;
        if ((i17 & 4) != 0) {
            i11 = batteryData.level;
        }
        int i19 = i11;
        if ((i17 & 8) != 0) {
            i12 = batteryData.scale;
        }
        return batteryData.copy(j11, i18, i19, i12, (i17 & 16) != 0 ? batteryData.temperature : i13, (i17 & 32) != 0 ? batteryData.plugged : i14, (i17 & 64) != 0 ? batteryData.health : i15, (i17 & 128) != 0 ? batteryData.brightness : i16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTs() {
        return this.ts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPlugged() {
        return this.plugged;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getHealth() {
        return this.health;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBrightness() {
        return this.brightness;
    }

    @NotNull
    public final BatteryData copy(long ts, int status, int level, int scale, int temperature, int plugged, int health, int brightness) {
        return new BatteryData(ts, status, level, scale, temperature, plugged, health, brightness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryData)) {
            return false;
        }
        BatteryData batteryData = (BatteryData) other;
        return this.ts == batteryData.ts && this.status == batteryData.status && this.level == batteryData.level && this.scale == batteryData.scale && this.temperature == batteryData.temperature && this.plugged == batteryData.plugged && this.health == batteryData.health && this.brightness == batteryData.brightness;
    }

    public final int getBrightness() {
        return this.brightness;
    }

    public final int getHealth() {
        return this.health;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getPlugged() {
        return this.plugged;
    }

    public final int getScale() {
        return this.scale;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTemperature() {
        return this.temperature;
    }

    public final long getTs() {
        return this.ts;
    }

    public int hashCode() {
        return (((((((((((((k.a(this.ts) * 31) + this.status) * 31) + this.level) * 31) + this.scale) * 31) + this.temperature) * 31) + this.plugged) * 31) + this.health) * 31) + this.brightness;
    }

    public final void setBrightness(int i10) {
        this.brightness = i10;
    }

    public final void setHealth(int i10) {
        this.health = i10;
    }

    public final void setLevel(int i10) {
        this.level = i10;
    }

    public final void setPlugged(int i10) {
        this.plugged = i10;
    }

    public final void setScale(int i10) {
        this.scale = i10;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    public final void setTemperature(int i10) {
        this.temperature = i10;
    }

    public final void setTs(long j10) {
        this.ts = j10;
    }

    @NotNull
    public String toString() {
        return "BatteryData(ts=" + this.ts + ", status=" + this.status + ", level=" + this.level + ", scale=" + this.scale + ", temperature=" + this.temperature + ", plugged=" + this.plugged + ", health=" + this.health + ", brightness=" + this.brightness + ')';
    }

    public BatteryData(long j10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.ts = j10;
        this.status = i10;
        this.level = i11;
        this.scale = i12;
        this.temperature = i13;
        this.plugged = i14;
        this.health = i15;
        this.brightness = i16;
    }

    public /* synthetic */ BatteryData(long j10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? 0L : j10, (i17 & 2) != 0 ? 0 : i10, (i17 & 4) != 0 ? 0 : i11, (i17 & 8) != 0 ? 0 : i12, (i17 & 16) != 0 ? 0 : i13, (i17 & 32) != 0 ? 0 : i14, (i17 & 64) != 0 ? 0 : i15, (i17 & 128) != 0 ? 0 : i16);
    }
}
