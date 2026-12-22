package com.appsflyer.internal;

import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class AFb1gSDK {
    private final AFa1ySDK AFKeystoreWrapper = new AFa1ySDK() { // from class: com.appsflyer.internal.AFb1gSDK.5
        @Override // com.appsflyer.internal.AFb1gSDK.AFa1ySDK
        public final Class<?> values(String str) throws ClassNotFoundException {
            return Class.forName(str);
        }
    };

    public enum AFa1tSDK {
        ADOBE_AIR("android_adobe_air", "com.appsflyer.adobeair.AppsFlyerExtension"),
        ADOBE_MOBILE_SDK("android_adobe_mobile", "com.appsflyer.adobeextension.AppsFlyerAdobeExtension"),
        COCOS2DX("android_cocos2dx", "org.cocos2dx.lib.Cocos2dxActivity"),
        CORDOVA("android_cordova", "com.appsflyer.cordova.plugin.AppsFlyerPlugin"),
        DEFAULT("android_native", "android_native"),
        FLUTTER("android_flutter", "com.appsflyer.appsflyersdk.AppsflyerSdkPlugin"),
        M_PARTICLE("android_mparticle", "com.mparticle.kits.AppsFlyerKit"),
        NATIVE_SCRIPT("android_native_script", "com.tns.NativeScriptActivity"),
        EXPO("android_expo", "expo.modules.devmenu.react.DevMenuAwareReactActivity"),
        REACT_NATIVE("android_reactNative", "com.appsflyer.reactnative.RNAppsFlyerModule"),
        UNITY("android_unity", "com.appsflyer.unity.AppsFlyerAndroidWrapper"),
        UNREAL_ENGINE("android_unreal", "com.epicgames.ue4.GameActivity"),
        XAMARIN("android_xamarin", "mono.android.Runtime"),
        CAPACITOR("android_capacitor", "capacitor.plugin.appsflyer.sdk.AppsFlyerPlugin");

        private final String afErrorLogForExcManagerOnly;
        private final String onInstallConversionFailureNative;

        AFa1tSDK(String str, String str2) {
            this.afErrorLogForExcManagerOnly = str;
            this.onInstallConversionFailureNative = str2;
        }
    }

    public interface AFa1ySDK {
        Class<?> values(String str) throws ClassNotFoundException;
    }

    private boolean AFKeystoreWrapper(String str) {
        try {
            this.AFKeystoreWrapper.values(str);
            StringBuilder sb2 = new StringBuilder("Class: ");
            sb2.append(str);
            sb2.append(" is found.");
            AFLogger.afRDLog(sb2.toString());
            return true;
        } catch (ClassNotFoundException e10) {
            StringBuilder sb3 = new StringBuilder("Class: ");
            sb3.append(str);
            sb3.append(" is  not found. (Platform extension)");
            AFLogger.afErrorLogForExcManagerOnly(sb3.toString(), e10, true);
            return false;
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
            return false;
        }
    }

    public final String AFInAppEventParameterName() {
        for (AFa1tSDK aFa1tSDK : AFa1tSDK.values()) {
            if (AFKeystoreWrapper(aFa1tSDK.onInstallConversionFailureNative)) {
                return aFa1tSDK.afErrorLogForExcManagerOnly;
            }
        }
        return AFa1tSDK.DEFAULT.afErrorLogForExcManagerOnly;
    }
}
