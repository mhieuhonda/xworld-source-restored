package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.alphawallet.app.C;
import com.appsflyer.deeplink.DeepLinkResult;

/* JADX INFO: loaded from: classes3.dex */
public final class AFe1aSDK extends AFe1oSDK<DeepLinkResult> {
    private final AFc1oSDK afInfoLog;
    private DeepLinkResult afRDLog;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1aSDK$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] AFInAppEventType;

        static {
            int[] iArr = new int[DeepLinkResult.Status.values().length];
            AFInAppEventType = iArr;
            try {
                iArr[DeepLinkResult.Status.FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFInAppEventType[DeepLinkResult.Status.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                AFInAppEventType[DeepLinkResult.Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AFe1aSDK(@NonNull AFc1oSDK aFc1oSDK) {
        super(AFe1kSDK.DLSDK, new AFe1kSDK[]{AFe1kSDK.RC_CDN}, "DdlSdk");
        this.afInfoLog = aFc1oSDK;
    }

    @Override // com.appsflyer.internal.AFe1oSDK
    @NonNull
    public final AFe1pSDK AFInAppEventParameterName() throws Exception {
        DeepLinkResult deepLinkResultAFLogger = this.afInfoLog.AFLogger();
        this.afRDLog = deepLinkResultAFLogger;
        return AnonymousClass1.AFInAppEventType[deepLinkResultAFLogger.getStatus().ordinal()] != 1 ? this.afRDLog.getError() == DeepLinkResult.Error.TIMEOUT ? AFe1pSDK.TIMEOUT : AFe1pSDK.FAILURE : AFe1pSDK.SUCCESS;
    }

    @Override // com.appsflyer.internal.AFe1oSDK
    public final long valueOf() {
        return C.GAS_LIMIT_DEFAULT;
    }

    @Override // com.appsflyer.internal.AFe1oSDK
    public final boolean values() {
        return false;
    }
}
