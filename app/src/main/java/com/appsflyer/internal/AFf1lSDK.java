package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.lvl.AppsFlyerLVL;

/* JADX INFO: loaded from: classes3.dex */
public final class AFf1lSDK {

    public interface AFa1zSDK {
        void AFKeystoreWrapper(String str, Exception exc);

        void values(@NonNull String str, @NonNull String str2);
    }

    public final boolean AFKeystoreWrapper(long j10, @NonNull Context context, @NonNull final AFa1zSDK aFa1zSDK) {
        try {
            AppsFlyerLVL.checkLicense(j10, context, new AppsFlyerLVL.resultListener() { // from class: com.appsflyer.internal.AFf1lSDK.4
                public final void onLvlFailure(Exception exc) {
                    aFa1zSDK.AFKeystoreWrapper("onLvlFailure with exception", exc);
                }

                public final void onLvlResult(String str, String str2) {
                    if (str != null && str2 != null) {
                        aFa1zSDK.values(str, str2);
                    } else if (str2 == null) {
                        aFa1zSDK.AFKeystoreWrapper("onLvlResult with error", new Exception("AFLVL Invalid signature"));
                    } else {
                        aFa1zSDK.AFKeystoreWrapper("onLvlResult with error", new Exception("AFLVL Invalid signedData"));
                    }
                }
            });
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
