package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFa1oSDK {
    public String AFInAppEventParameterName;
    public AppsFlyerRequestListener AFInAppEventType;
    public Map<String, Object> AFKeystoreWrapper;
    public String AFLogger;
    private byte[] AFLogger$LogLevel;
    public String afDebugLog;
    public String afErrorLog;
    public int afInfoLog;
    public String afRDLog;
    private final boolean afWarnLog;
    public final Map<String, Object> valueOf;
    public String values;

    public AFa1oSDK() {
        this(null, null, null);
    }

    public final boolean AFInAppEventParameterName() {
        return this.afRDLog == null && this.values == null;
    }

    public AFa1oSDK AFInAppEventType(String str) {
        this.afErrorLog = str;
        return this;
    }

    public abstract AFe1kSDK AFInAppEventType();

    public final Map<String, Object> AFKeystoreWrapper() {
        return this.valueOf;
    }

    public boolean afDebugLog() {
        return false;
    }

    public boolean afErrorLog() {
        return true;
    }

    public boolean afInfoLog() {
        return true;
    }

    public boolean afRDLog() {
        return true;
    }

    public final AFa1oSDK valueOf(byte[] bArr) {
        this.AFLogger$LogLevel = bArr;
        return this;
    }

    public final AFa1oSDK values(Map<String, ?> map) {
        synchronized (map) {
            this.valueOf.putAll(map);
        }
        return this;
    }

    public AFa1oSDK(String str, String str2, Boolean bool) {
        this.valueOf = new HashMap();
        this.afRDLog = str;
        this.afErrorLog = str2;
        this.afWarnLog = bool != null ? bool.booleanValue() : true;
    }

    public final AFa1oSDK AFInAppEventParameterName(int i10) {
        this.afInfoLog = i10;
        synchronized (this.valueOf) {
            try {
                if (this.valueOf.containsKey("counter")) {
                    this.valueOf.put("counter", Integer.toString(i10));
                }
                if (this.valueOf.containsKey("launch_counter")) {
                    this.valueOf.put("launch_counter", Integer.toString(i10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final byte[] valueOf() {
        return this.AFLogger$LogLevel;
    }

    public final AFa1oSDK values(String str, Object obj) {
        synchronized (this.valueOf) {
            this.valueOf.put(str, obj);
        }
        return this;
    }

    public final boolean values() {
        return this.afWarnLog;
    }

    public static boolean values(double d10) {
        if (d10 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || d10 >= 1.0d) {
            return false;
        }
        if (d10 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            return true;
        }
        int i10 = (int) (1.0d / d10);
        if (i10 + 1 > 0) {
            return ((int) ((Math.random() * ((double) i10)) + 1.0d)) != i10;
        }
        throw new IllegalArgumentException("Unsupported max value");
    }

    @NonNull
    public static String AFInAppEventParameterName(String str) {
        String strAFKeystoreWrapper = AFb1tSDK.AFKeystoreWrapper().values().valueOf().AFKeystoreWrapper();
        return strAFKeystoreWrapper != null ? Uri.parse(str).buildUpon().appendQueryParameter(AppsFlyerProperties.CHANNEL, strAFKeystoreWrapper).build().toString() : str;
    }
}
