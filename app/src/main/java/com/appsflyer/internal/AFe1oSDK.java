package com.appsflyer.internal;

import android.net.TrafficStats;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFe1oSDK<Result> implements Comparable<AFe1oSDK<?>>, Callable<AFe1pSDK> {
    private static final AtomicInteger afRDLog = new AtomicInteger();

    @NonNull
    public final Set<AFe1kSDK> AFInAppEventParameterName;
    public volatile int AFInAppEventType;

    @NonNull
    public final Set<AFe1kSDK> AFKeystoreWrapper;
    private final String AFLogger;
    private boolean AFVersionDeclaration;
    private Throwable afDebugLog;
    private final int afErrorLog;
    private long afInfoLog;
    public AFe1pSDK valueOf;

    @NonNull
    public final AFe1kSDK values;

    public AFe1oSDK(@NonNull AFe1kSDK aFe1kSDK, @NonNull AFe1kSDK[] aFe1kSDKArr, String str) {
        HashSet hashSet = new HashSet();
        this.AFKeystoreWrapper = hashSet;
        this.AFInAppEventParameterName = new HashSet();
        int iIncrementAndGet = afRDLog.incrementAndGet();
        this.afErrorLog = iIncrementAndGet;
        this.AFVersionDeclaration = false;
        this.AFInAppEventType = 0;
        this.values = aFe1kSDK;
        Collections.addAll(hashSet, aFe1kSDKArr);
        if (str != null) {
            this.AFLogger = str;
        } else {
            this.AFLogger = String.valueOf(iIncrementAndGet);
        }
    }

    @NonNull
    public abstract AFe1pSDK AFInAppEventParameterName() throws Exception;

    public void AFInAppEventType() {
        this.AFVersionDeclaration = true;
    }

    public void AFKeystoreWrapper() {
    }

    public final Throwable afDebugLog() {
        return this.afDebugLog;
    }

    public final boolean afInfoLog() {
        return this.AFVersionDeclaration;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: afRDLog, reason: merged with bridge method [inline-methods] */
    public final AFe1pSDK call() throws Exception {
        TrafficStats.setThreadStatsTag(82339054);
        this.valueOf = null;
        this.afDebugLog = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.AFInAppEventType++;
        try {
            AFe1pSDK aFe1pSDKAFInAppEventParameterName = AFInAppEventParameterName();
            this.valueOf = aFe1pSDKAFInAppEventParameterName;
            return aFe1pSDKAFInAppEventParameterName;
        } finally {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFe1oSDK aFe1oSDK = (AFe1oSDK) obj;
        if (this.values != aFe1oSDK.values) {
            return false;
        }
        return this.AFLogger.equals(aFe1oSDK.AFLogger);
    }

    public final int hashCode() {
        return (this.values.hashCode() * 31) + this.AFLogger.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.values);
        sb2.append("-");
        sb2.append(this.AFLogger);
        String string = sb2.toString();
        if (String.valueOf(this.afErrorLog).equals(this.AFLogger)) {
            return string;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        sb3.append("-");
        sb3.append(this.afErrorLog);
        return sb3.toString();
    }

    public abstract long valueOf();

    public void values(Throwable th2) {
    }

    public abstract boolean values();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AFe1oSDK<?> aFe1oSDK) {
        int i10 = this.values.onInstallConversionFailureNative - aFe1oSDK.values.onInstallConversionFailureNative;
        if (i10 != 0) {
            return i10;
        }
        if (this.AFLogger.equals(aFe1oSDK.AFLogger)) {
            return 0;
        }
        return this.afErrorLog - aFe1oSDK.afErrorLog;
    }
}
