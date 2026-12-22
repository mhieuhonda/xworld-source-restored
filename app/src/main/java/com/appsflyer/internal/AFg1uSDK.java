package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1uSDK {
    public final Map<String, Object> AFInAppEventParameterName;
    public long AFInAppEventType;
    public final AFd1xSDK AFKeystoreWrapper;
    public long AFLogger;
    public long AFLogger$LogLevel;
    public final long[] afDebugLog;
    public final long[] afErrorLog;
    public long afInfoLog;
    public final long[] afRDLog;
    public long getLevel;
    public final Map<String, Object> valueOf;
    public final Map<String, Object> values;

    public AFg1uSDK(AFd1xSDK aFd1xSDK) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.AFInAppEventParameterName = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.values = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.valueOf = concurrentHashMap3;
        this.AFInAppEventType = 0L;
        this.AFLogger = 0L;
        this.afErrorLog = new long[2];
        this.afRDLog = new long[2];
        this.afDebugLog = new long[2];
        this.afInfoLog = 0L;
        this.getLevel = 0L;
        this.AFKeystoreWrapper = aFd1xSDK;
        concurrentHashMap.putAll(values("first_launch"));
        concurrentHashMap2.putAll(values("ddl"));
        concurrentHashMap3.putAll(values("gcd"));
        this.AFLogger$LogLevel = aFd1xSDK.AFInAppEventType("prev_session_dur", 0L);
    }

    private Map<String, Object> values(String str) {
        Map<String, Object> map = Collections.EMPTY_MAP;
        String strAFKeystoreWrapper = this.AFKeystoreWrapper.AFKeystoreWrapper(str, (String) null);
        if (strAFKeystoreWrapper != null) {
            try {
                return AFa1qSDK.AFInAppEventParameterName(new JSONObject(strAFKeystoreWrapper));
            } catch (Exception e10) {
                AFLogger.afErrorLog("Error while parsing cached json data", e10, true);
            }
        }
        return map;
    }

    public final void AFInAppEventType(AFg1xSDK aFg1xSDK) {
        if (values()) {
            this.AFInAppEventParameterName.put("start_with", aFg1xSDK.toString());
            this.AFKeystoreWrapper.valueOf("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
        }
    }

    public final void AFKeystoreWrapper() {
        this.AFLogger = System.currentTimeMillis();
        if (values()) {
            long j10 = this.AFInAppEventType;
            if (j10 == 0) {
                AFLogger.afInfoLog("Metrics: init ts is missing");
                return;
            }
            this.AFInAppEventParameterName.put("init_to_fg", Long.valueOf(this.AFLogger - j10));
            this.AFKeystoreWrapper.valueOf("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
        }
    }

    public final void valueOf(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.getLevel;
        if (j10 != 0) {
            this.valueOf.put("net", Long.valueOf(jCurrentTimeMillis - j10));
        } else {
            AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        }
        this.valueOf.put("retries", Integer.valueOf(i10));
        this.AFKeystoreWrapper.valueOf("gcd", new JSONObject(this.valueOf).toString());
    }

    public final void AFInAppEventType(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.afInfoLog = jCurrentTimeMillis;
        if (i10 == 1) {
            long j10 = this.AFLogger;
            if (j10 != 0) {
                this.AFInAppEventParameterName.put("from_fg", Long.valueOf(jCurrentTimeMillis - j10));
                this.AFKeystoreWrapper.valueOf("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: fg ts is missing");
        }
    }

    public final boolean values() {
        return this.AFKeystoreWrapper.AFKeystoreWrapper("appsFlyerCount", 0) == 0;
    }

    public final void AFInAppEventType(DeepLinkResult deepLinkResult, long j10) {
        this.values.put("status", deepLinkResult.getStatus().toString());
        this.values.put("timeout_value", Long.valueOf(j10));
        this.AFKeystoreWrapper.valueOf("ddl", new JSONObject(this.values).toString());
    }
}
