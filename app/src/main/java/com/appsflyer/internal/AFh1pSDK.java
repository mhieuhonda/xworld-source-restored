package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFh1mSDK;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class AFh1pSDK extends AFh1qSDK {
    public final Map<String, Object> AFInAppEventParameterName;

    @NonNull
    private final ExecutorService AFInAppEventType;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFh1pSDK$3, reason: invalid class name */
    public class AnonymousClass3 implements InstallReferrerStateListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ InstallReferrerClient val$referrerClient;

        public AnonymousClass3(InstallReferrerClient installReferrerClient, Context context) {
            this.val$referrerClient = installReferrerClient;
            this.val$context = context;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerServiceDisconnected() {
            AFLogger.afDebugLog("Install Referrer service disconnected");
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public final void onInstallReferrerSetupFinished(final int i10) {
            ExecutorService executorService = AFh1pSDK.this.AFInAppEventType;
            final InstallReferrerClient installReferrerClient = this.val$referrerClient;
            final Context context = this.val$context;
            executorService.execute(new Runnable() { // from class: com.appsflyer.internal.x
                @Override // java.lang.Runnable
                public final void run() {
                    AFh1pSDK.AFInAppEventParameterName(AFh1pSDK.this, installReferrerClient, context, i10);
                }
            });
        }
    }

    public AFh1pSDK(@NonNull Runnable runnable, @NonNull ExecutorService executorService, @NonNull AFd1vSDK aFd1vSDK) {
        super(TapjoyConstants.TJC_STORE, "google", aFd1vSDK, runnable);
        this.AFInAppEventParameterName = new HashMap();
        this.AFInAppEventType = executorService;
    }

    private boolean AFInAppEventParameterName(@NonNull Context context) {
        if (!AFKeystoreWrapper()) {
            return false;
        }
        try {
            if (AFb1rSDK.AFInAppEventParameterName(context, "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE")) {
                AFLogger.afDebugLog("Install referrer is allowed");
                return true;
            }
            AFLogger.afDebugLog("Install referrer is not allowed");
            return false;
        } catch (ClassNotFoundException e10) {
            AFLogger.afErrorLogForExcManagerOnly("InstallReferrerClient not found", e10);
            StringBuilder sb2 = new StringBuilder("Class ");
            sb2.append("com.android.installreferrer.api.InstallReferrerClient");
            sb2.append(" not found");
            AFLogger.afRDLog(sb2.toString());
            return false;
        } catch (Throwable th2) {
            AFLogger.afErrorLog("An error occurred while trying to verify manifest : ".concat("com.android.installreferrer.api.InstallReferrerClient"), th2);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFh1mSDK
    public final void valueOf(Context context) {
        if (AFInAppEventParameterName(context)) {
            this.afRDLog = System.currentTimeMillis();
            this.afDebugLog = AFh1mSDK.AFa1ySDK.STARTED;
            addObserver(new AFh1mSDK.AnonymousClass5());
            try {
                InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(context).build();
                AFLogger.afDebugLog("Connecting to Install Referrer Library...");
                installReferrerClientBuild.startConnection(new AnonymousClass3(installReferrerClientBuild, context));
            } catch (Throwable th2) {
                AFLogger.afErrorLog("referrerClient -> startConnection", th2);
            }
        }
    }

    public static /* synthetic */ void AFInAppEventParameterName(AFh1pSDK aFh1pSDK, InstallReferrerClient installReferrerClient, Context context, int i10) {
        aFh1pSDK.AFInAppEventParameterName.put(ru.ok.android.sdk.d.PARAM_CODE, String.valueOf(i10));
        aFh1pSDK.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1rSDK.AFKeystoreWrapper(context, "com.android.vending")));
        aFh1pSDK.AFKeystoreWrapper.put("api_ver_name", AFb1rSDK.values(context, "com.android.vending"));
        if (i10 == -1) {
            AFLogger.afWarnLog("InstallReferrer SERVICE_DISCONNECTED");
            aFh1pSDK.AFKeystoreWrapper.put("response", "SERVICE_DISCONNECTED");
        } else if (i10 == 0) {
            aFh1pSDK.AFKeystoreWrapper.put("response", "OK");
            try {
                AFLogger.afDebugLog("InstallReferrer connected");
                if (installReferrerClient.isReady()) {
                    ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null) {
                        aFh1pSDK.AFInAppEventParameterName.put("val", installReferrer2);
                        aFh1pSDK.AFKeystoreWrapper.put(TapjoyConstants.TJC_REFERRER, installReferrer2);
                    }
                    long referrerClickTimestampSeconds = installReferrer.getReferrerClickTimestampSeconds();
                    aFh1pSDK.AFInAppEventParameterName.put("clk", Long.toString(referrerClickTimestampSeconds));
                    aFh1pSDK.AFKeystoreWrapper.put("click_ts", Long.valueOf(referrerClickTimestampSeconds));
                    long installBeginTimestampSeconds = installReferrer.getInstallBeginTimestampSeconds();
                    aFh1pSDK.AFInAppEventParameterName.put("install", Long.toString(installBeginTimestampSeconds));
                    aFh1pSDK.AFKeystoreWrapper.put("install_begin_ts", Long.valueOf(installBeginTimestampSeconds));
                    HashMap map = new HashMap();
                    try {
                        boolean googlePlayInstantParam = installReferrer.getGooglePlayInstantParam();
                        aFh1pSDK.AFInAppEventParameterName.put("instant", Boolean.valueOf(googlePlayInstantParam));
                        map.put("instant", Boolean.valueOf(googlePlayInstantParam));
                    } catch (NoSuchMethodError e10) {
                        AFLogger.afErrorLogForExcManagerOnly("getGooglePlayInstantParam not exist", e10);
                    }
                    try {
                        map.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                        map.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                        map.put("install_version", installReferrer.getInstallVersion());
                    } catch (NoSuchMethodError e11) {
                        AFLogger.afErrorLogForExcManagerOnly("some method not exist", e11);
                    }
                    if (!map.isEmpty()) {
                        aFh1pSDK.AFKeystoreWrapper.put("google_custom", map);
                    }
                    installReferrerClient.endConnection();
                } else {
                    AFLogger.afWarnLog("ReferrerClient: InstallReferrer is not ready");
                    aFh1pSDK.AFInAppEventParameterName.put(androidx.core.app.v.CATEGORY_ERROR, "ReferrerClient: InstallReferrer is not ready");
                }
            } catch (Throwable th2) {
                StringBuilder sb2 = new StringBuilder("Failed to get install referrer: ");
                sb2.append(th2.getMessage());
                AFLogger.afWarnLog(sb2.toString());
                aFh1pSDK.AFInAppEventParameterName.put(androidx.core.app.v.CATEGORY_ERROR, th2.getMessage());
                AFLogger.afErrorLogForExcManagerOnly("Failed to get install referrer", th2);
            }
        } else if (i10 == 1) {
            aFh1pSDK.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
            AFLogger.afWarnLog("InstallReferrer not supported");
        } else if (i10 == 2) {
            AFLogger.afWarnLog("InstallReferrer FEATURE_NOT_SUPPORTED");
            aFh1pSDK.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
        } else if (i10 != 3) {
            AFLogger.afWarnLog("responseCode not found.");
        } else {
            AFLogger.afWarnLog("InstallReferrer DEVELOPER_ERROR");
            aFh1pSDK.AFKeystoreWrapper.put("response", "DEVELOPER_ERROR");
        }
        AFLogger.afDebugLog("Install Referrer collected locally");
        aFh1pSDK.AFInAppEventParameterName();
    }
}
