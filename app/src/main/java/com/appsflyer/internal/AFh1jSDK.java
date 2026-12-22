package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1jSDK extends AFh1mSDK {
    private final AFd1pSDK AFInAppEventParameterName;
    final ProviderInfo AFInAppEventType;

    public AFh1jSDK(ProviderInfo providerInfo, Runnable runnable, AFd1pSDK aFd1pSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.AFInAppEventParameterName = aFd1pSDK;
        this.AFInAppEventType = providerInfo;
    }

    public static ContentProviderClient values(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e10) {
            AFLogger.afErrorLog("[Preinstall]: Failed to acquire unstable content providerClient due to SecurityException", e10, false);
            return null;
        } catch (Throwable th2) {
            AFLogger.afErrorLog("[Preinstall]: Failed to acquire unstable content providerClient due to unexpected throwable", th2, false);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFh1mSDK
    public final void valueOf(final Context context) {
        this.AFInAppEventParameterName.AFInAppEventType().execute(new Runnable() { // from class: com.appsflyer.internal.AFh1jSDK.5
            /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Exception {
                /*
                    Method dump skipped, instruction units count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFh1jSDK.AnonymousClass5.run():void");
            }
        });
    }
}
