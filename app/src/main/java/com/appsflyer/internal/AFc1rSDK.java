package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AFKeystoreWrapper;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.security.KeyStoreException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\u000b"}, d2 = {"Lcom/appsflyer/internal/AFc1rSDK;", "", "Lcom/appsflyer/internal/AFd1tSDK;", "p0", "Lcom/appsflyer/internal/AFd1xSDK;", "p1", "", "AFKeystoreWrapper", "(Lcom/appsflyer/internal/AFd1tSDK;Lcom/appsflyer/internal/AFd1xSDK;)V", "", "valueOf", "()Ljava/lang/String;", "AFInAppEventType", "<init>", "()V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFc1rSDK {

    @NotNull
    public static final AFc1rSDK INSTANCE = new AFc1rSDK();

    private AFc1rSDK() {
    }

    public static String AFInAppEventType() {
        return AppsFlyerProperties.getInstance().getString("KSAppsFlyerRICounter");
    }

    public static final void AFKeystoreWrapper(@NotNull AFd1tSDK p02, @NotNull AFd1xSDK p12) {
        int i10;
        Intrinsics.checkNotNullParameter(p02, "");
        Intrinsics.checkNotNullParameter(p12, "");
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        if (AFb1rSDK.valueOf()) {
            AFLogger.afRDLog("OPPO device found");
            i10 = 23;
        } else {
            i10 = 18;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < i10 || appsFlyerProperties.getBoolean(AppsFlyerProperties.DISABLE_KEYSTORE, true)) {
            StringBuilder sb2 = new StringBuilder("OS SDK is=");
            sb2.append(i11);
            sb2.append("; no KeyStore usage");
            AFLogger.afRDLog(sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder("OS SDK is=");
        sb3.append(i11);
        sb3.append("; use KeyStore");
        AFLogger.afRDLog(sb3.toString());
        AFKeystoreWrapper aFKeystoreWrapper = new AFKeystoreWrapper(p02.AFInAppEventType);
        if (aFKeystoreWrapper.values()) {
            String strAFKeystoreWrapper = aFKeystoreWrapper.AFKeystoreWrapper();
            synchronized (aFKeystoreWrapper.values) {
                aFKeystoreWrapper.AFInAppEventParameterName++;
                AFLogger.afInfoLog("Deleting key with alias: ".concat(String.valueOf(strAFKeystoreWrapper)));
                try {
                    synchronized (aFKeystoreWrapper.values) {
                        aFKeystoreWrapper.AFInAppEventType.deleteEntry(strAFKeystoreWrapper);
                    }
                } catch (KeyStoreException e10) {
                    StringBuilder sb4 = new StringBuilder("Exception ");
                    sb4.append(e10.getMessage());
                    sb4.append(" occurred");
                    AFLogger.afErrorLog(sb4.toString(), e10);
                }
            }
            aFKeystoreWrapper.AFInAppEventType(aFKeystoreWrapper.AFKeystoreWrapper());
        } else {
            aFKeystoreWrapper.AFKeystoreWrapper = AFb1iSDK.AFKeystoreWrapper(p02, p12);
            aFKeystoreWrapper.AFInAppEventParameterName = 0;
            aFKeystoreWrapper.AFInAppEventType(aFKeystoreWrapper.AFKeystoreWrapper());
        }
        appsFlyerProperties.set("KSAppsFlyerId", aFKeystoreWrapper.valueOf());
        appsFlyerProperties.set("KSAppsFlyerRICounter", String.valueOf(aFKeystoreWrapper.AFInAppEventParameterName()));
    }

    public static String valueOf() {
        return AppsFlyerProperties.getInstance().getString("KSAppsFlyerId");
    }
}
