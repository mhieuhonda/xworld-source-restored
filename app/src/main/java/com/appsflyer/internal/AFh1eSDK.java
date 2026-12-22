package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1eSDK implements SensorEventListener {

    @NonNull
    private final String AFInAppEventType;

    @NonNull
    private final String AFKeystoreWrapper;
    private double AFLogger;
    private final int afDebugLog;
    private long afErrorLog;
    private Executor afInfoLog;
    private final int valueOf;
    private final float[][] values = new float[2][];
    private final long[] AFInAppEventParameterName = new long[2];

    public AFh1eSDK(Sensor sensor) {
        int type = sensor.getType();
        this.valueOf = type;
        String name = sensor.getName();
        name = name == null ? "" : name;
        this.AFKeystoreWrapper = name;
        String vendor = sensor.getVendor();
        String str = vendor != null ? vendor : "";
        this.AFInAppEventType = str;
        this.afDebugLog = ((((type + 31) * 31) + name.hashCode()) * 31) + str.hashCode();
    }

    @NonNull
    private static List<Float> AFInAppEventParameterName(@NonNull float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    @NonNull
    private synchronized Executor AFInAppEventType() {
        try {
            if (this.afInfoLog == null) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
                this.afInfoLog = executorServiceNewSingleThreadExecutor;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.afInfoLog;
    }

    @NonNull
    private Map<String, Object> values() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(7);
        concurrentHashMap.put("sT", Integer.valueOf(this.valueOf));
        concurrentHashMap.put("sN", this.AFKeystoreWrapper);
        concurrentHashMap.put("sV", this.AFInAppEventType);
        float[] fArr = this.values[0];
        if (fArr != null) {
            concurrentHashMap.put("sVS", AFInAppEventParameterName(fArr));
        }
        float[] fArr2 = this.values[1];
        if (fArr2 != null) {
            concurrentHashMap.put("sVE", AFInAppEventParameterName(fArr2));
        }
        return concurrentHashMap;
    }

    public final void AFKeystoreWrapper(@NonNull Map<AFh1eSDK, Map<String, Object>> map, boolean z10) {
        if (!AFKeystoreWrapper()) {
            if (map.containsKey(this)) {
                return;
            }
            map.put(this, values());
            return;
        }
        map.put(this, values());
        if (z10) {
            int length = this.values.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.values[i10] = null;
            }
            int length2 = this.AFInAppEventParameterName.length;
            for (int i11 = 0; i11 < length2; i11++) {
                this.AFInAppEventParameterName[i11] = 0;
            }
            this.AFLogger = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            this.afErrorLog = 0L;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AFh1eSDK)) {
            return false;
        }
        AFh1eSDK aFh1eSDK = (AFh1eSDK) obj;
        return AFInAppEventType(aFh1eSDK.valueOf, aFh1eSDK.AFKeystoreWrapper, aFh1eSDK.AFInAppEventType);
    }

    public final int hashCode() {
        return this.afDebugLog;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(final SensorEvent sensorEvent) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AFInAppEventType().execute(new Runnable() { // from class: com.appsflyer.internal.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17692a.AFInAppEventType(sensorEvent);
                }
            });
        } else {
            AFInAppEventType(sensorEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
    public void AFInAppEventType(SensorEvent sensorEvent) {
        long j10 = sensorEvent.timestamp;
        float[] fArr = sensorEvent.values;
        long jCurrentTimeMillis = System.currentTimeMillis();
        float[][] fArr2 = this.values;
        float[] fArr3 = fArr2[0];
        if (fArr3 == null) {
            fArr2[0] = Arrays.copyOf(fArr, fArr.length);
            this.AFInAppEventParameterName[0] = jCurrentTimeMillis;
            return;
        }
        float[] fArr4 = fArr2[1];
        if (fArr4 == null) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            this.values[1] = fArrCopyOf;
            this.AFInAppEventParameterName[1] = jCurrentTimeMillis;
            this.AFLogger = AFInAppEventType(fArr3, fArrCopyOf);
            return;
        }
        if (50000000 <= j10 - this.afErrorLog) {
            this.afErrorLog = j10;
            if (Arrays.equals(fArr4, fArr)) {
                this.AFInAppEventParameterName[1] = jCurrentTimeMillis;
                return;
            }
            double dAFInAppEventType = AFInAppEventType(fArr3, fArr);
            if (dAFInAppEventType > this.AFLogger) {
                this.values[1] = Arrays.copyOf(fArr, fArr.length);
                this.AFInAppEventParameterName[1] = jCurrentTimeMillis;
                this.AFLogger = dAFInAppEventType;
            }
        }
    }

    private static double AFInAppEventType(@NonNull float[] fArr, @NonNull float[] fArr2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        double dPow = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        for (int i10 = 0; i10 < iMin; i10++) {
            dPow += StrictMath.pow(fArr[i10] - fArr2[i10], 2.0d);
        }
        return Math.sqrt(dPow);
    }

    private boolean AFInAppEventType(int i10, @NonNull String str, @NonNull String str2) {
        return this.valueOf == i10 && this.AFKeystoreWrapper.equals(str) && this.AFInAppEventType.equals(str2);
    }

    private boolean AFKeystoreWrapper() {
        return this.values[0] != null;
    }
}
