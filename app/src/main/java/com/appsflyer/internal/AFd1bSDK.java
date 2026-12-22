package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1bSDK<ResponseBody> {
    public final AFe1zSDK AFInAppEventParameterName;
    private final ExecutorService AFInAppEventType;
    private final AtomicBoolean AFKeystoreWrapper = new AtomicBoolean(false);
    private final AFe1rSDK<ResponseBody> valueOf;
    private final AFe1vSDK values;

    public AFd1bSDK(AFe1zSDK aFe1zSDK, ExecutorService executorService, AFe1vSDK aFe1vSDK, AFe1rSDK<ResponseBody> aFe1rSDK) {
        this.AFInAppEventParameterName = aFe1zSDK;
        this.AFInAppEventType = executorService;
        this.values = aFe1vSDK;
        this.valueOf = aFe1rSDK;
    }

    public final AFe1qSDK<ResponseBody> values() throws Throwable {
        if (this.AFKeystoreWrapper.getAndSet(true)) {
            throw new IllegalStateException("Http call is already executed");
        }
        AFe1qSDK<String> aFe1qSDKAFInAppEventParameterName = this.values.AFInAppEventParameterName(this.AFInAppEventParameterName);
        try {
            return new AFe1qSDK<>(this.valueOf.AFKeystoreWrapper(aFe1qSDKAFInAppEventParameterName.getBody()), aFe1qSDKAFInAppEventParameterName.AFInAppEventType, aFe1qSDKAFInAppEventParameterName.AFKeystoreWrapper, aFe1qSDKAFInAppEventParameterName.valueOf, aFe1qSDKAFInAppEventParameterName.AFInAppEventParameterName);
        } catch (JSONException e10) {
            AFLogger.afErrorLogForExcManagerOnly("could not parse raw response - execute", e10);
            throw new ParsingException(e10.getMessage(), e10, aFe1qSDKAFInAppEventParameterName);
        }
    }
}
