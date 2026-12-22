package pro.xworld.app.net.report.helper;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003JY\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e¨\u00063"}, d2 = {"Lpro/xworld/app/net/report/helper/SensorData;", "", "type", "", "name", "", "version", "vendor", "max_range", "", "min_delay", "power", "resolution", "<init>", "(ILjava/lang/String;ILjava/lang/String;FIFF)V", "getType", "()I", "setType", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getVendor", "setVendor", "getMax_range", "()F", "setMax_range", "(F)V", "getMin_delay", "setMin_delay", "getPower", "setPower", "getResolution", "setResolution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SensorData {
    private float max_range;
    private int min_delay;

    @NotNull
    private String name;
    private float power;
    private float resolution;
    private int type;

    @NotNull
    private String vendor;
    private int version;

    public SensorData() {
        this(0, null, 0, null, 0.0f, 0, 0.0f, 0.0f, 255, null);
    }

    public static /* synthetic */ SensorData copy$default(SensorData sensorData, int i10, String str, int i11, String str2, float f10, int i12, float f11, float f12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = sensorData.type;
        }
        if ((i13 & 2) != 0) {
            str = sensorData.name;
        }
        if ((i13 & 4) != 0) {
            i11 = sensorData.version;
        }
        if ((i13 & 8) != 0) {
            str2 = sensorData.vendor;
        }
        if ((i13 & 16) != 0) {
            f10 = sensorData.max_range;
        }
        if ((i13 & 32) != 0) {
            i12 = sensorData.min_delay;
        }
        if ((i13 & 64) != 0) {
            f11 = sensorData.power;
        }
        if ((i13 & 128) != 0) {
            f12 = sensorData.resolution;
        }
        float f13 = f11;
        float f14 = f12;
        float f15 = f10;
        int i14 = i12;
        return sensorData.copy(i10, str, i11, str2, f15, i14, f13, f14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getMax_range() {
        return this.max_range;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMin_delay() {
        return this.min_delay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getPower() {
        return this.power;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getResolution() {
        return this.resolution;
    }

    @NotNull
    public final SensorData copy(int type, @NotNull String name, int version, @NotNull String vendor, float max_range, int min_delay, float power, float resolution) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return new SensorData(type, name, version, vendor, max_range, min_delay, power, resolution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorData)) {
            return false;
        }
        SensorData sensorData = (SensorData) other;
        return this.type == sensorData.type && Intrinsics.areEqual(this.name, sensorData.name) && this.version == sensorData.version && Intrinsics.areEqual(this.vendor, sensorData.vendor) && Float.compare(this.max_range, sensorData.max_range) == 0 && this.min_delay == sensorData.min_delay && Float.compare(this.power, sensorData.power) == 0 && Float.compare(this.resolution, sensorData.resolution) == 0;
    }

    public final float getMax_range() {
        return this.max_range;
    }

    public final int getMin_delay() {
        return this.min_delay;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getPower() {
        return this.power;
    }

    public final float getResolution() {
        return this.resolution;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((((((((this.type * 31) + this.name.hashCode()) * 31) + this.version) * 31) + this.vendor.hashCode()) * 31) + Float.floatToIntBits(this.max_range)) * 31) + this.min_delay) * 31) + Float.floatToIntBits(this.power)) * 31) + Float.floatToIntBits(this.resolution);
    }

    public final void setMax_range(float f10) {
        this.max_range = f10;
    }

    public final void setMin_delay(int i10) {
        this.min_delay = i10;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPower(float f10) {
        this.power = f10;
    }

    public final void setResolution(float f10) {
        this.resolution = f10;
    }

    public final void setType(int i10) {
        this.type = i10;
    }

    public final void setVendor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vendor = str;
    }

    public final void setVersion(int i10) {
        this.version = i10;
    }

    @NotNull
    public String toString() {
        return "SensorData(type=" + this.type + ", name=" + this.name + ", version=" + this.version + ", vendor=" + this.vendor + ", max_range=" + this.max_range + ", min_delay=" + this.min_delay + ", power=" + this.power + ", resolution=" + this.resolution + ')';
    }

    public SensorData(int i10, @NotNull String name, int i11, @NotNull String vendor, float f10, int i12, float f11, float f12) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.type = i10;
        this.name = name;
        this.version = i11;
        this.vendor = vendor;
        this.max_range = f10;
        this.min_delay = i12;
        this.power = f11;
        this.resolution = f12;
    }

    public /* synthetic */ SensorData(int i10, String str, int i11, String str2, float f10, int i12, float f11, float f12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? "" : str, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? "" : str2, (i13 & 16) != 0 ? 0.0f : f10, (i13 & 32) != 0 ? 0 : i12, (i13 & 64) != 0 ? 0.0f : f11, (i13 & 128) != 0 ? 0.0f : f12);
    }
}
