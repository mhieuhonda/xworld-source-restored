package androidx.camera.core.impl;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import androidx.camera.core.impl.d3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class QuirkSettingsLoader implements v1.a {
    public static final String KEY_DEFAULT_QUIRK_ENABLED = "androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED";
    public static final String KEY_QUIRK_FORCE_DISABLED = "androidx.camera.core.quirks.FORCE_DISABLED";
    public static final String KEY_QUIRK_FORCE_ENABLED = "androidx.camera.core.quirks.FORCE_ENABLED";

    public static class MetadataHolderService extends Service {
        private MetadataHolderService() {
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    public static d3 a(Context context, Bundle bundle) {
        boolean z10 = bundle.getBoolean(KEY_DEFAULT_QUIRK_ENABLED, true);
        String[] strArrB = b(context, bundle, KEY_QUIRK_FORCE_ENABLED);
        String[] strArrB2 = b(context, bundle, KEY_QUIRK_FORCE_DISABLED);
        androidx.camera.core.e2.d("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        androidx.camera.core.e2.d("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        androidx.camera.core.e2.d("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrB));
        androidx.camera.core.e2.d("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrB2));
        return new d3.b().setEnabledWhenDeviceHasQuirk(z10).forceEnableQuirks(d(strArrB)).forceDisableQuirks(d(strArrB2)).build();
    }

    public static String[] b(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            androidx.camera.core.e2.w("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            androidx.camera.core.e2.w("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    public static Class c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (c3.class.isAssignableFrom(cls)) {
                return cls;
            }
            androidx.camera.core.e2.w("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e10) {
            androidx.camera.core.e2.w("QuirkSettingsLoader", "Class not found: " + str, e10);
            return null;
        }
    }

    public static Set d(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class clsC = c(str);
            if (clsC != null) {
                hashSet.add(clsC);
            }
        }
        return hashSet;
    }

    @Override // v1.a
    public d3 apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) MetadataHolderService.class), 640).metaData;
            if (bundle != null) {
                return a(context, bundle);
            }
            androidx.camera.core.e2.w("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            androidx.camera.core.e2.d("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
