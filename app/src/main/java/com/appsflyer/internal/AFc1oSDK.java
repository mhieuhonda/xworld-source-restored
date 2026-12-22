package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFh1mSDK;
import com.tapjoy.TapjoyConstants;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class AFc1oSDK extends AFg1pSDK {
    private final List<AFh1mSDK> AFLogger$LogLevel;
    private final CountDownLatch AFVersionDeclaration;
    private final AFc1kSDK AppsFlyer2dXConversionCallback;
    private final AFd1vSDK afErrorLogForExcManagerOnly;
    private final AFf1iSDK afWarnLog;
    private final AFg1uSDK getLevel;
    private final AFh1nSDK init;
    private final AFb1hSDK onAppOpenAttributionNative;
    private boolean onConversionDataSuccess;
    private int onDeepLinkingNative;
    private int onInstallConversionDataLoadedNative;
    private final ExecutorService onInstallConversionFailureNative;
    private int onResponseNative;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFc1oSDK$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] AFKeystoreWrapper;

        static {
            int[] iArr = new int[AFh1mSDK.AFa1ySDK.values().length];
            AFKeystoreWrapper = iArr;
            try {
                iArr[AFh1mSDK.AFa1ySDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFKeystoreWrapper[AFh1mSDK.AFa1ySDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AFc1oSDK(AFd1pSDK aFd1pSDK) {
        super(null, "https://%sdlsdk.%s/v1.0/android/", Boolean.FALSE, Boolean.TRUE, null);
        this.AFLogger$LogLevel = new ArrayList();
        this.AFVersionDeclaration = new CountDownLatch(1);
        this.getLevel = aFd1pSDK.AFLogger();
        this.afErrorLogForExcManagerOnly = aFd1pSDK.valueOf();
        this.afWarnLog = aFd1pSDK.afErrorLogForExcManagerOnly();
        this.init = aFd1pSDK.getLevel();
        this.onInstallConversionFailureNative = aFd1pSDK.AFInAppEventType();
        this.onAppOpenAttributionNative = aFd1pSDK.AFLogger$LogLevel();
        this.AppsFlyer2dXConversionCallback = aFd1pSDK.onInstallConversionDataLoadedNative();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AFInAppEventParameterName(AFh1mSDK aFh1mSDK) {
        if (AFInAppEventType(aFh1mSDK)) {
            this.AFLogger$LogLevel.add(aFh1mSDK);
            this.AFVersionDeclaration.countDown();
            StringBuilder sb2 = new StringBuilder("[DDL] Added non-organic ");
            sb2.append(aFh1mSDK.getClass().getSimpleName());
            AFLogger.afDebugLog(sb2.toString());
            return;
        }
        int i10 = this.onInstallConversionDataLoadedNative + 1;
        this.onInstallConversionDataLoadedNative = i10;
        if (i10 == this.onDeepLinkingNative) {
            this.AFVersionDeclaration.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afErrorLogForExcManagerOnly() {
        String[] strArr;
        this.onResponseNative++;
        StringBuilder sb2 = new StringBuilder("[DDL] Preparing request ");
        sb2.append(this.onResponseNative);
        AFLogger.afDebugLog(sb2.toString());
        if (this.onResponseNative == 1) {
            AFb1tSDK aFb1tSDKAFKeystoreWrapper = AFb1tSDK.AFKeystoreWrapper();
            this.valueOf.put("is_first", Boolean.valueOf(this.afErrorLogForExcManagerOnly.valueOf.AFKeystoreWrapper("appsFlyerCount", 0) == 0));
            Map<String, Object> map = this.valueOf;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Locale.getDefault().getLanguage());
            sb3.append("-");
            sb3.append(Locale.getDefault().getCountry());
            map.put("lang", sb3.toString());
            this.valueOf.put("os", Build.VERSION.RELEASE);
            this.valueOf.put("type", Build.MODEL);
            Map<String, Object> map2 = this.valueOf;
            AFd1vSDK aFd1vSDK = this.afErrorLogForExcManagerOnly;
            map2.put("request_id", AFb1iSDK.AFKeystoreWrapper(aFd1vSDK.AFKeystoreWrapper, aFd1vSDK.valueOf));
            AFc1bSDK aFc1bSDK = aFb1tSDKAFKeystoreWrapper.AFLogger;
            if (aFc1bSDK != null && (strArr = aFc1bSDK.AFKeystoreWrapper) != null) {
                this.valueOf.put("sharing_filter", strArr);
            }
            Map<String, Object> mapAFInAppEventType = AFInAppEventType(AFb1qSDK.AFKeystoreWrapper(this.afErrorLogForExcManagerOnly.AFKeystoreWrapper.AFInAppEventType, new HashMap()));
            Map<String, Object> mapAFInAppEventType2 = AFInAppEventType(AFb1qSDK.AFInAppEventParameterName(this.afErrorLogForExcManagerOnly.AFKeystoreWrapper.AFInAppEventType));
            if (mapAFInAppEventType != null) {
                this.valueOf.put("gaid", mapAFInAppEventType);
            }
            if (mapAFInAppEventType2 != null) {
                this.valueOf.put("oaid", mapAFInAppEventType2);
            }
        }
        Map<String, Object> map3 = this.valueOf;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        long jCurrentTimeMillis = System.currentTimeMillis();
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        map3.put(TapjoyConstants.TJC_TIMESTAMP, simpleDateFormat.format(new Date(jCurrentTimeMillis)));
        this.valueOf.put("request_count", Integer.valueOf(this.onResponseNative));
        ArrayList arrayList = new ArrayList();
        Iterator<AFh1mSDK> it = this.AFLogger$LogLevel.iterator();
        while (it.hasNext()) {
            Map<String, String> mapValueOf = valueOf(it.next());
            if (mapValueOf != null) {
                arrayList.add(mapValueOf);
            }
        }
        if (!arrayList.isEmpty()) {
            this.valueOf.put("referrers", arrayList);
        }
        AFInAppEventType(init());
    }

    private boolean getLevel() {
        List list = (List) this.valueOf.get("referrers");
        return (list != null ? list.size() : 0) < this.onDeepLinkingNative && !this.valueOf.containsKey("referrers");
    }

    private String init() {
        return new AFi1zSDK(this.afErrorLogForExcManagerOnly).AFInAppEventParameterName(this.afWarnLog.afErrorLog, (String) this.valueOf.get(TapjoyConstants.TJC_TIMESTAMP));
    }

    private static Map<String, String> valueOf(AFh1mSDK aFh1mSDK) {
        if (aFh1mSDK.afDebugLog != AFh1mSDK.AFa1ySDK.FINISHED) {
            return null;
        }
        HashMap map = new HashMap();
        String str = (String) aFh1mSDK.AFKeystoreWrapper.get(TapjoyConstants.TJC_REFERRER);
        if (str == null) {
            return null;
        }
        map.put("source", (String) aFh1mSDK.AFKeystoreWrapper.get("source"));
        map.put("value", str);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.appsflyer.deeplink.DeepLinkResult AFLogger() {
        /*
            r5 = this;
            java.lang.String r0 = "[DDL] start"
            com.appsflyer.AFLogger.afDebugLog(r0)
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            com.appsflyer.internal.AFc1oSDK$3 r1 = new com.appsflyer.internal.AFc1oSDK$3
            r1.<init>()
            r0.<init>(r1)
            java.util.concurrent.ExecutorService r1 = r5.onInstallConversionFailureNative
            r1.execute(r0)
            r1 = 0
            com.appsflyer.internal.AFc1kSDK r2 = r5.AppsFlyer2dXConversionCallback     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            long r2 = r2.AFLogger     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            java.lang.Object r0 = r0.get(r2, r4)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            com.appsflyer.deeplink.DeepLinkResult r0 = (com.appsflyer.deeplink.DeepLinkResult) r0     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            com.appsflyer.internal.AFg1uSDK r2 = r5.getLevel     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            com.appsflyer.internal.AFc1kSDK r3 = r5.AppsFlyer2dXConversionCallback     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            long r3 = r3.AFLogger     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            r2.AFInAppEventType(r0, r3)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            com.appsflyer.internal.AFc1kSDK r2 = r5.AppsFlyer2dXConversionCallback     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            r2.valueOf(r0)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L32 java.util.concurrent.ExecutionException -> L34
            return r0
        L30:
            r0 = move-exception
            goto L36
        L32:
            r0 = move-exception
            goto L75
        L34:
            r0 = move-exception
            goto L75
        L36:
            java.lang.String r2 = "[DDL] Timeout"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "[DDL] Timeout, didn't manage to find deferred deep link after "
            r0.<init>(r2)
            int r2 = r5.onResponseNative
            r0.append(r2)
            java.lang.String r2 = " attempt(s) within "
            r0.append(r2)
            com.appsflyer.internal.AFc1kSDK r2 = r5.AppsFlyer2dXConversionCallback
            long r2 = r2.AFLogger
            r0.append(r2)
            java.lang.String r2 = " milliseconds"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afDebugLog(r0)
            com.appsflyer.deeplink.DeepLinkResult r0 = new com.appsflyer.deeplink.DeepLinkResult
            com.appsflyer.deeplink.DeepLinkResult$Error r2 = com.appsflyer.deeplink.DeepLinkResult.Error.TIMEOUT
            r0.<init>(r1, r2)
            com.appsflyer.internal.AFg1uSDK r1 = r5.getLevel
            com.appsflyer.internal.AFc1kSDK r2 = r5.AppsFlyer2dXConversionCallback
            long r2 = r2.AFLogger
            r1.AFInAppEventType(r0, r2)
            com.appsflyer.internal.AFc1kSDK r1 = r5.AppsFlyer2dXConversionCallback
            r1.valueOf(r0)
            goto L9d
        L75:
            r2 = 1
            r3 = 0
            java.lang.String r4 = "[DDL] Error occurred"
            com.appsflyer.AFLogger.afErrorLog(r4, r0, r2, r3)
            com.appsflyer.deeplink.DeepLinkResult r2 = new com.appsflyer.deeplink.DeepLinkResult
            java.lang.Throwable r0 = r0.getCause()
            boolean r0 = r0 instanceof java.io.IOException
            if (r0 == 0) goto L89
            com.appsflyer.deeplink.DeepLinkResult$Error r0 = com.appsflyer.deeplink.DeepLinkResult.Error.NETWORK
            goto L8b
        L89:
            com.appsflyer.deeplink.DeepLinkResult$Error r0 = com.appsflyer.deeplink.DeepLinkResult.Error.UNEXPECTED
        L8b:
            r2.<init>(r1, r0)
            com.appsflyer.internal.AFg1uSDK r0 = r5.getLevel
            com.appsflyer.internal.AFc1kSDK r1 = r5.AppsFlyer2dXConversionCallback
            long r3 = r1.AFLogger
            r0.AFInAppEventType(r2, r3)
            com.appsflyer.internal.AFc1kSDK r0 = r5.AppsFlyer2dXConversionCallback
            r0.valueOf(r2)
            r0 = r2
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.AFLogger():com.appsflyer.deeplink.DeepLinkResult");
    }

    private static boolean AFInAppEventType(AFh1mSDK aFh1mSDK) {
        Long l10 = (Long) aFh1mSDK.AFKeystoreWrapper.get("click_ts");
        return l10 != null && System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l10.longValue()) < TimeUnit.DAYS.toMillis(1L);
    }

    @Override // com.appsflyer.internal.AFa1oSDK
    public final AFe1kSDK AFInAppEventType() {
        return AFe1kSDK.DLSDK;
    }

    private Map<String, Object> AFInAppEventType(final AFa1aSDK aFa1aSDK) {
        if (aFa1aSDK == null || aFa1aSDK.AFKeystoreWrapper == null) {
            return null;
        }
        Boolean bool = aFa1aSDK.AFInAppEventParameterName;
        if (bool == null || !bool.booleanValue()) {
            return new HashMap<String, Object>() { // from class: com.appsflyer.internal.AFc1oSDK.2
                {
                    put("type", "unhashed");
                    put("value", aFa1aSDK.AFKeystoreWrapper);
                }
            };
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x016c, code lost:
    
        return new com.appsflyer.deeplink.DeepLinkResult(null, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ com.appsflyer.deeplink.DeepLinkResult AFInAppEventParameterName(com.appsflyer.internal.AFc1oSDK r13) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.AFInAppEventParameterName(com.appsflyer.internal.AFc1oSDK):com.appsflyer.deeplink.DeepLinkResult");
    }

    public static /* synthetic */ void AFInAppEventType(AFc1oSDK aFc1oSDK) {
        ArrayList<AFh1mSDK> arrayList = new ArrayList();
        for (AFh1mSDK aFh1mSDK : aFc1oSDK.init.values()) {
            if (aFh1mSDK != null && aFh1mSDK.afDebugLog != AFh1mSDK.AFa1ySDK.NOT_STARTED) {
                arrayList.add(aFh1mSDK);
            }
        }
        aFc1oSDK.onDeepLinkingNative = arrayList.size();
        for (final AFh1mSDK aFh1mSDK2 : arrayList) {
            int i10 = AnonymousClass5.AFKeystoreWrapper[aFh1mSDK2.afDebugLog.ordinal()];
            if (i10 == 1) {
                StringBuilder sb2 = new StringBuilder("[DDL] ");
                sb2.append(aFh1mSDK2.AFKeystoreWrapper.get("source"));
                sb2.append(" referrer collected earlier");
                AFLogger.afDebugLog(sb2.toString());
                aFc1oSDK.AFInAppEventParameterName(aFh1mSDK2);
            } else if (i10 == 2) {
                aFh1mSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.AFc1oSDK.4
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        StringBuilder sb3 = new StringBuilder("[DDL] ");
                        sb3.append(aFh1mSDK2.AFKeystoreWrapper.get("source"));
                        sb3.append(" referrer collected via observer");
                        AFLogger.afDebugLog(sb3.toString());
                        AFc1oSDK.this.AFInAppEventParameterName((AFh1mSDK) observable);
                    }
                });
            }
        }
    }
}
