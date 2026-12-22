package com.appsflyer.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFa1mSDK;
import com.facebook.FacebookSdk;
import com.facebook.bolts.AppLinks;
import com.facebook.share.internal.ShareConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFc1gSDK implements AFc1iSDK {
    private boolean AFInAppEventType;

    @NotNull
    private final AFd1tSDK valueOf;
    Map<String, Object> values;

    public static final class AFa1uSDK implements AFa1mSDK.AFa1ySDK {
        private /* synthetic */ long valueOf;

        public AFa1uSDK(long j10) {
            this.valueOf = j10;
        }

        @Override // com.appsflyer.internal.AFa1mSDK.AFa1ySDK
        public final void AFInAppEventParameterName(String str) {
            Map<String, Object> map = AFc1gSDK.this.values;
            if (map != null) {
                map.put("error", str);
            }
        }

        @Override // com.appsflyer.internal.AFa1mSDK.AFa1ySDK
        public final void AFInAppEventType(String str, String str2, String str3) {
            Map<String, Object> map;
            if (str != null) {
                AFLogger.afInfoLog("Facebook Deferred AppLink data received: ".concat(str));
                Map<String, Object> map2 = AFc1gSDK.this.values;
                if (map2 != null) {
                    map2.put("link", str);
                }
                if (str2 != null && (map = AFc1gSDK.this.values) != null) {
                    map.put("target_url", str2);
                }
                if (str3 != null) {
                    AFc1gSDK aFc1gSDK = AFc1gSDK.this;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put(ShareConstants.PROMO_CODE, str3);
                    linkedHashMap.put(ShareConstants.DEEPLINK_CONTEXT, linkedHashMap2);
                    Map<String, Object> map3 = aFc1gSDK.values;
                    if (map3 != null) {
                        map3.put(AppLinks.KEY_NAME_EXTRAS, linkedHashMap);
                    }
                }
            } else {
                Map<String, Object> map4 = AFc1gSDK.this.values;
                if (map4 != null) {
                    map4.put("link", "");
                }
            }
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.valueOf);
            Map<String, Object> map5 = AFc1gSDK.this.values;
            if (map5 != null) {
                map5.put("ttr", strValueOf);
            }
        }
    }

    public AFc1gSDK(@NotNull AFd1tSDK aFd1tSDK) {
        Intrinsics.checkNotNullParameter(aFd1tSDK, "");
        this.valueOf = aFd1tSDK;
    }

    private boolean AFKeystoreWrapper() {
        return this.AFInAppEventType;
    }

    @Override // com.appsflyer.internal.AFc1iSDK
    public final void AFInAppEventParameterName() {
        Context context;
        if (AFKeystoreWrapper() && (context = this.valueOf.AFInAppEventType) != null) {
            this.values = new LinkedHashMap();
            AFa1uSDK aFa1uSDK = new AFa1uSDK(System.currentTimeMillis());
            try {
                FacebookSdk facebookSdk = FacebookSdk.INSTANCE;
                FacebookSdk.class.getMethod("sdkInitialize", Context.class).invoke(null, context);
                Class<?> cls = Class.forName("com.facebook.applinks.AppLinkData");
                Class<?> cls2 = Class.forName("com.facebook.applinks.AppLinkData$CompletionHandler");
                Method method = cls.getMethod("fetchDeferredAppLinkData", Context.class, String.class, cls2);
                Object objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.appsflyer.internal.AFa1mSDK.3
                    private /* synthetic */ AFa1ySDK valueOf;
                    private /* synthetic */ Class values;

                    public AnonymousClass3(Class cls3, AFa1ySDK aFa1uSDK2) {
                        cls = cls3;
                        aFa1ySDK = aFa1uSDK2;
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method2, Object[] objArr) throws Throwable {
                        String string;
                        String string2;
                        String string3;
                        Bundle bundle;
                        if (!method2.getName().equals("onDeferredAppLinkDataFetched")) {
                            AFa1ySDK aFa1ySDK = aFa1ySDK;
                            if (aFa1ySDK != null) {
                                aFa1ySDK.AFInAppEventParameterName("onDeferredAppLinkDataFetched invocation failed");
                            }
                            return null;
                        }
                        Object obj2 = objArr[0];
                        if (obj2 != null) {
                            Bundle bundle2 = (Bundle) Bundle.class.cast(cls.getMethod("getArgumentBundle", null).invoke(cls.cast(obj2), null));
                            if (bundle2 != null) {
                                string2 = bundle2.getString("com.facebook.platform.APPLINK_NATIVE_URL");
                                string3 = bundle2.getString("target_url");
                                Bundle bundle3 = bundle2.getBundle(AppLinks.KEY_NAME_EXTRAS);
                                string = (bundle3 == null || (bundle = bundle3.getBundle(ShareConstants.DEEPLINK_CONTEXT)) == null) ? null : bundle.getString(ShareConstants.PROMO_CODE);
                            } else {
                                string = null;
                                string2 = null;
                                string3 = null;
                            }
                            AFa1ySDK aFa1ySDK2 = aFa1ySDK;
                            if (aFa1ySDK2 != null) {
                                aFa1ySDK2.AFInAppEventType(string2, string3, string);
                            }
                        } else {
                            AFa1ySDK aFa1ySDK3 = aFa1ySDK;
                            if (aFa1ySDK3 != null) {
                                aFa1ySDK3.AFInAppEventType(null, null, null);
                            }
                        }
                        return null;
                    }
                });
                String string = context.getString(context.getResources().getIdentifier("facebook_app_id", org.web3j.abi.datatypes.v.TYPE_NAME, context.getPackageName()));
                if (TextUtils.isEmpty(string)) {
                    aFa1uSDK2.AFInAppEventParameterName("Facebook app id not defined in resources");
                } else {
                    method.invoke(null, context, string, objNewProxyInstance);
                }
            } catch (ClassNotFoundException e10) {
                AFLogger.afErrorLogForExcManagerOnly("FB class missing error", e10);
                aFa1uSDK2.AFInAppEventParameterName(e10.toString());
            } catch (IllegalAccessException e11) {
                AFLogger.afErrorLogForExcManagerOnly("FB illegal access", e11);
                aFa1uSDK2.AFInAppEventParameterName(e11.toString());
            } catch (NoSuchMethodException e12) {
                AFLogger.afErrorLogForExcManagerOnly("FB method missing error", e12);
                aFa1uSDK2.AFInAppEventParameterName(e12.toString());
            } catch (InvocationTargetException e13) {
                AFLogger.afErrorLogForExcManagerOnly("FB invocation error", e13);
                aFa1uSDK2.AFInAppEventParameterName(e13.toString());
            }
        }
    }

    @Override // com.appsflyer.internal.AFc1iSDK
    public final boolean AFInAppEventType() {
        if (!AFKeystoreWrapper()) {
            return false;
        }
        Map<String, Object> map = this.values;
        return map == null || map.isEmpty();
    }

    @Override // com.appsflyer.internal.AFc1iSDK
    public final void values(boolean z10) {
        this.AFInAppEventType = z10;
    }

    @Override // com.appsflyer.internal.AFc1iSDK
    public final Map<String, Object> values() {
        return this.values;
    }
}
