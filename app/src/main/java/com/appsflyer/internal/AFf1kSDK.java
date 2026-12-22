package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.appsflyer.AFLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFf1kSDK {

    @NotNull
    private final Map<String, Object> AFInAppEventParameterName;
    private final PackageManager AFInAppEventType;

    @NotNull
    private final String AFKeystoreWrapper;

    public AFf1kSDK(@NotNull AFd1tSDK aFd1tSDK, @NotNull AFd1vSDK aFd1vSDK) {
        Intrinsics.checkNotNullParameter(aFd1tSDK, "");
        Intrinsics.checkNotNullParameter(aFd1vSDK, "");
        this.AFInAppEventParameterName = new LinkedHashMap();
        Context context = aFd1tSDK.AFInAppEventType;
        this.AFInAppEventType = context != null ? context.getPackageManager() : null;
        String packageName = aFd1vSDK.AFKeystoreWrapper.AFInAppEventType.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        this.AFKeystoreWrapper = packageName;
    }

    @NotNull
    public final Map<String, Object> AFKeystoreWrapper() {
        InstallSourceInfo installSourceInfo;
        String installerPackageName;
        if (this.AFInAppEventParameterName.isEmpty()) {
            try {
                PackageManager packageManager = this.AFInAppEventType;
                if (packageManager != null && (installerPackageName = packageManager.getInstallerPackageName(this.AFKeystoreWrapper)) != null) {
                    this.AFInAppEventParameterName.put("installer_package", installerPackageName);
                }
            } catch (Exception e10) {
                AFLogger.afErrorLog("Exception while getting the app's installer package. ", e10);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                Map<String, Object> map = this.AFInAppEventParameterName;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = this.AFKeystoreWrapper;
                PackageManager packageManager2 = this.AFInAppEventType;
                if (packageManager2 != null && (installSourceInfo = packageManager2.getInstallSourceInfo(str)) != null) {
                    Intrinsics.checkNotNullExpressionValue(installSourceInfo, "");
                    linkedHashMap = new LinkedHashMap();
                    String initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                    if (initiatingPackageName != null) {
                        linkedHashMap.put("initiating_package", initiatingPackageName);
                    }
                    String installingPackageName = installSourceInfo.getInstallingPackageName();
                    if (installingPackageName != null) {
                        linkedHashMap.put("installing_package", installingPackageName);
                    }
                    String originatingPackageName = installSourceInfo.getOriginatingPackageName();
                    if (originatingPackageName != null) {
                        linkedHashMap.put("originating_package", originatingPackageName);
                    }
                }
                map.put("install_source_info", linkedHashMap);
            }
        }
        return this.AFInAppEventParameterName;
    }
}
