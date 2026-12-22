package pro.xworld.app.utils;

import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes8.dex */
public class k1 {

    public interface a {
        void onPermissionCall(Intent intent);
    }

    public static boolean a(Context context, boolean z10) {
        boolean zCanDrawOverlays = Settings.canDrawOverlays(context);
        if (!zCanDrawOverlays) {
            zCanDrawOverlays = b(context);
        }
        return (zCanDrawOverlays || !z10) ? zCanDrawOverlays : checkOverlaysPermission(context);
    }

    public static void applyDefault(Context context, a aVar) {
        try {
            aVar.onPermissionCall(d(context));
        } catch (Exception e10) {
            Log.e("PermissionWindowHelper", Log.getStackTraceString(e10));
        }
    }

    public static void applyHuawei(Context context, a aVar) throws Throwable {
        try {
            double emuiVersion = getEmuiVersion();
            if (emuiVersion < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                return;
            }
            Intent intent = new Intent();
            intent.setComponent(emuiVersion == 3.1d ? new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity") : new ComponentName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
            aVar.onPermissionCall(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName("com.android.settings", "com.android.settings.permission.TabItem"));
            aVar.onPermissionCall(intent2);
        } catch (SecurityException unused2) {
            Intent intent3 = new Intent();
            intent3.setFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            intent3.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            aVar.onPermissionCall(intent3);
        } catch (Exception e10) {
            Log.e("PermissionWindowHelper", Log.getStackTraceString(e10));
        }
    }

    public static void applyMeizu(Context context, a aVar) {
        try {
            Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.putExtra("packageName", context.getPackageName());
            aVar.onPermissionCall(intent);
        } catch (Exception unused) {
            applyDefault(context, aVar);
        }
    }

    public static void applyMiui(Context context, a aVar) throws Throwable {
        int miuiVersion = getMiuiVersion();
        if (miuiVersion == 5) {
            String packageName = context.getPackageName();
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", packageName, null));
            if (m2.areActivityIntent(context, intent)) {
                aVar.onPermissionCall(intent);
                return;
            }
            return;
        }
        if (miuiVersion == 6) {
            Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent2.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
            intent2.putExtra("extra_pkgname", context.getPackageName());
            if (m2.areActivityIntent(context, intent2)) {
                aVar.onPermissionCall(intent2);
                return;
            }
            return;
        }
        if (miuiVersion == 7) {
            Intent intent3 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent3.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
            intent3.putExtra("extra_pkgname", context.getPackageName());
            if (m2.areActivityIntent(context, intent3)) {
                aVar.onPermissionCall(intent3);
                return;
            }
            return;
        }
        if (miuiVersion >= 8) {
            Intent intent4 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent4.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
            intent4.putExtra("extra_pkgname", context.getPackageName());
            if (m2.areActivityIntent(context, intent4)) {
                aVar.onPermissionCall(intent4);
                return;
            }
            Intent intent5 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent5.setPackage("com.miui.securitycenter");
            intent5.putExtra("extra_pkgname", context.getPackageName());
            if (m2.areActivityIntent(context, intent5)) {
                aVar.onPermissionCall(intent5);
            }
        }
    }

    public static void applyOppo(Context context, a aVar) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
            aVar.onPermissionCall(intent);
        } catch (Exception e10) {
            Log.e("PermissionWindowHelper", Log.getStackTraceString(e10));
        }
    }

    public static void applyQiku(Context context, a aVar) {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$OverlaySettingsActivity");
        if (m2.areActivityIntent(context, intent)) {
            aVar.onPermissionCall(intent);
            return;
        }
        intent.setClassName("com.qihoo360.mobilesafe", "com.qihoo360.mobilesafe.ui.index.AppEnterActivity");
        if (m2.areActivityIntent(context, intent)) {
            aVar.onPermissionCall(intent);
        }
    }

    public static boolean b(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
        return appOpsManager != null && appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), context.getPackageName()) == 0;
    }

    public static Intent c() {
        return new Intent("android.settings.SETTINGS");
    }

    public static boolean checkOverlaysPermission(Context context) {
        try {
            Class<?> cls = Class.forName("android.content.Context");
            Field declaredField = cls.getDeclaredField("APP_OPS_SERVICE");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(cls);
            if (!(obj instanceof String)) {
                return false;
            }
            Object objInvoke = cls.getMethod("getSystemService", String.class).invoke(context, (String) obj);
            Class<?> cls2 = Class.forName("android.app.AppOpsManager");
            Field declaredField2 = cls2.getDeclaredField("MODE_ALLOWED");
            declaredField2.setAccessible(true);
            Class<?> cls3 = Integer.TYPE;
            Integer num = (Integer) cls2.getMethod("checkOp", cls3, cls3, String.class).invoke(objInvoke, 24, Integer.valueOf(Binder.getCallingUid()), context.getPackageName());
            if (num == null) {
                return false;
            }
            return num.intValue() == declaredField2.getInt(cls2);
        } catch (Exception e10) {
            Log.e("PermissionWindowHelper", Log.getStackTraceString(e10));
            return false;
        }
    }

    public static boolean checkPermission(Context context) {
        if (!y1.isMeizu()) {
            return a(context, true);
        }
        if (checkOverlaysPermission(context)) {
            return true;
        }
        return a(context, false);
    }

    public static Intent d(Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(m2.getPackageNameUri(context));
        return m2.areActivityIntent(context, intent) ? intent : getApplicationDetailsIntent(context);
    }

    @NonNull
    public static Intent getApplicationDetailsIntent(@NonNull Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(m2.getPackageNameUri(context));
        if (m2.areActivityIntent(context, intent)) {
            return intent;
        }
        Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
        if (m2.areActivityIntent(context, intent2)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        return m2.areActivityIntent(context, intent3) ? intent3 : c();
    }

    public static double getEmuiVersion() throws Throwable {
        try {
            String systemProperty = getSystemProperty("ro.build.version.emui");
            if (TextUtils.isEmpty(systemProperty)) {
                return -1.0d;
            }
            return Double.parseDouble(systemProperty.substring(systemProperty.indexOf("_") + 1));
        } catch (Exception e10) {
            Log.e("PermissionWindowHelper", Log.getStackTraceString(e10));
            return 4.0d;
        }
    }

    public static int getMiuiVersion() throws Throwable {
        String systemProperty = getSystemProperty("ro.miui.ui.version.name");
        if (TextUtils.isEmpty(systemProperty)) {
            return -1;
        }
        try {
            return Integer.parseInt(systemProperty.substring(1));
        } catch (Exception e10) {
            Log.e("PermissionWindowHelper", Log.getStackTraceString(e10));
            return -1;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x003c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:61), block:B:11:0x003c */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getSystemProperty(java.lang.String r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Exception while closing InputStream"
            java.lang.String r1 = "PermissionWindowHelper"
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            r4.<init>()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.lang.String r5 = "getprop "
            r4.append(r5)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            r4.append(r6)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.lang.Process r3 = r3.exec(r4)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.io.InputStream r3 = r3.getInputStream()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            r3 = 1024(0x400, float:1.435E-42)
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            r4.close()     // Catch: java.io.IOException -> L36
            return r6
        L36:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
            return r6
        L3b:
            r6 = move-exception
            r2 = r4
            goto L66
        L3e:
            r2 = move-exception
            goto L45
        L40:
            r6 = move-exception
            goto L66
        L42:
            r3 = move-exception
            r4 = r2
            r2 = r3
        L45:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r3.<init>()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r5 = "Unable to read sysprop "
            r3.append(r5)     // Catch: java.lang.Throwable -> L3b
            r3.append(r6)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L3b
            android.util.Log.e(r1, r6, r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r6 = ""
            if (r4 == 0) goto L65
            r4.close()     // Catch: java.io.IOException -> L61
            goto L65
        L61:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L65:
            return r6
        L66:
            if (r2 == 0) goto L70
            r2.close()     // Catch: java.io.IOException -> L6c
            goto L70
        L6c:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L70:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.utils.k1.getSystemProperty(java.lang.String):java.lang.String");
    }

    public static boolean isIntentAvailable(Intent intent, Context context) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    public static void requestPermission(Context context, a aVar) {
        if (y1.isMeizu()) {
            applyMeizu(context, aVar);
        } else {
            applyDefault(context, aVar);
        }
    }
}
