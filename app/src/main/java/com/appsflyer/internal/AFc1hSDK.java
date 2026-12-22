package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import com.appsflyer.AFLogger;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFc1hSDK<T> {
    public final String AFInAppEventParameterName;
    public final AFd1pSDK AFInAppEventType;
    private final String[] AFKeystoreWrapper;
    public final Context valueOf;
    public final FutureTask<T> values = new FutureTask<>(new Callable<T>() { // from class: com.appsflyer.internal.AFc1hSDK.4
        @Override // java.util.concurrent.Callable
        public final T call() {
            if (AFc1hSDK.this.AFInAppEventType()) {
                return (T) AFc1hSDK.this.values();
            }
            return null;
        }
    });

    public AFc1hSDK(Context context, AFd1pSDK aFd1pSDK, String str, String... strArr) {
        this.valueOf = context;
        this.AFInAppEventParameterName = str;
        this.AFKeystoreWrapper = strArr;
        this.AFInAppEventType = aFd1pSDK;
    }

    public T AFInAppEventParameterName() {
        try {
            return this.values.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            e = e10;
            AFLogger.afErrorLog(e.getMessage(), e, false, true);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            AFLogger.afErrorLog(e.getMessage(), e, false, true);
            return null;
        } catch (TimeoutException e12) {
            AFLogger.afErrorLog(e12.getMessage(), e12, false, false);
            return null;
        }
    }

    public final boolean AFInAppEventType() {
        try {
            ProviderInfo providerInfoResolveContentProvider = this.valueOf.getPackageManager().resolveContentProvider(this.AFInAppEventParameterName, 128);
            if (providerInfoResolveContentProvider != null) {
                if (Arrays.asList(this.AFKeystoreWrapper).contains(AFb1rSDK.AFInAppEventParameterName(this.valueOf.getPackageManager(), ((PackageItemInfo) providerInfoResolveContentProvider).packageName))) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException | CertificateException e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10, false, true);
            return false;
        }
    }

    public abstract T values();
}
