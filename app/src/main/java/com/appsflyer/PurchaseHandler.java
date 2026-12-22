package com.appsflyer;

import androidx.annotation.NonNull;
import com.appsflyer.internal.AFb1jSDK;
import com.appsflyer.internal.AFd1pSDK;
import com.appsflyer.internal.AFd1vSDK;
import com.appsflyer.internal.AFe1jSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class PurchaseHandler {

    @NonNull
    public final AFd1pSDK AFInAppEventParameterName;

    @NonNull
    private final AFd1vSDK AFInAppEventType;

    @NonNull
    public final AFe1jSDK values;

    public interface PurchaseValidationCallback {
        void onFailure(@NonNull Throwable th2);

        void onResponse(@NonNull ResponseNetwork<String> responseNetwork);
    }

    public PurchaseHandler(@NonNull AFd1pSDK aFd1pSDK) {
        this.AFInAppEventParameterName = aFd1pSDK;
        this.AFInAppEventType = aFd1pSDK.valueOf();
        this.values = aFd1pSDK.afWarnLog();
    }

    public final boolean AFKeystoreWrapper(Map<String, Object> map, PurchaseValidationCallback purchaseValidationCallback, String... strArr) {
        boolean zAFInAppEventType = AFb1jSDK.AFInAppEventType(map, strArr, this.AFInAppEventType);
        if (!zAFInAppEventType && purchaseValidationCallback != null) {
            purchaseValidationCallback.onFailure(new IllegalArgumentException("Invalid Request Data"));
        }
        return zAFInAppEventType;
    }
}
