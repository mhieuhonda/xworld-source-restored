package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1783c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f1781a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w0 f1784d = null;

    public interface a {
        <T> T get(CameraCharacteristics.Key<T> key);

        Set<String> getPhysicalCameraIds();

        CameraCharacteristics unwrap();
    }

    public d0(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1782b = new y(cameraCharacteristics);
        } else {
            this.f1782b = new z(cameraCharacteristics);
        }
        this.f1783c = str;
    }

    public static d0 toCameraCharacteristicsCompat(CameraCharacteristics cameraCharacteristics, String str) {
        return new d0(cameraCharacteristics, str);
    }

    public final boolean a() {
        Boolean bool = (Boolean) get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    public final boolean b(CameraCharacteristics.Key key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public <T> T get(CameraCharacteristics.Key<T> key) {
        if (b(key)) {
            return (T) this.f1782b.get(key);
        }
        synchronized (this) {
            try {
                T t10 = (T) this.f1781a.get(key);
                if (t10 != null) {
                    return t10;
                }
                T t11 = (T) this.f1782b.get(key);
                if (t11 != null) {
                    this.f1781a.put(key, t11);
                }
                return t11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String getCameraId() {
        return this.f1783c;
    }

    public int getDefaultTorchStrengthLevel() {
        Integer num = (!a() || Build.VERSION.SDK_INT < 35) ? null : (Integer) get(CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public int getMaxTorchStrengthLevel() {
        Integer num = (!a() || Build.VERSION.SDK_INT < 35) ? null : (Integer) get(CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public Set<String> getPhysicalCameraIds() {
        return this.f1782b.getPhysicalCameraIds();
    }

    public w0 getStreamConfigurationMapCompat() {
        if (this.f1784d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f1784d = w0.a(streamConfigurationMap, new c2.n(this.f1783c));
            } catch (AssertionError | NullPointerException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.f1784d;
    }

    public boolean isTorchStrengthLevelSupported() {
        return a() && Build.VERSION.SDK_INT >= 35 && getMaxTorchStrengthLevel() > 1;
    }

    public boolean isZoomOverrideAvailable() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f1782b.get(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public CameraCharacteristics toCameraCharacteristics() {
        return this.f1782b.unwrap();
    }
}
