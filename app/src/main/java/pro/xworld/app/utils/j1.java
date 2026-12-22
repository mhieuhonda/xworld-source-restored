package pro.xworld.app.utils;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes8.dex */
public class j1 {
    public static boolean a(Context context, String str, int i10) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i11 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            try {
                i10 = ((Integer) cls.getDeclaredField(str).get(Integer.class)).intValue();
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(i10), Integer.valueOf(i11), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public static Intent b(Context context) {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 26) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else {
            intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        }
        return !m2.areActivityIntent(context, intent) ? k1.getApplicationDetailsIntent(context) : intent;
    }

    public static boolean checkPermission(Context context) {
        if (context == null) {
            return true;
        }
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 33 ? context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 : i10 >= 24 ? ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled() : a(context, "OP_POST_NOTIFICATION", 11);
    }

    public static int requestPermission(Activity activity) {
        if (Build.VERSION.SDK_INT < 33) {
            requestPermissionSetting(activity);
            return 0;
        }
        boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale(activity);
        if (!v2.INSTANCE.getNormalInstance().getBoolean(v2.REQUEST_NOTIFICATION, false) || zShouldShowRequestPermissionRationale) {
            requestPermissionUp13(activity);
            return 1;
        }
        requestPermissionSetting(activity);
        return 0;
    }

    public static void requestPermissionSetting(Activity activity) {
        if (activity == null) {
            return;
        }
        activity.startActivity(b(activity));
    }

    public static void requestPermissionUp13(Activity activity) {
        if (activity == null) {
            return;
        }
        activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
        v2.INSTANCE.getNormalInstance().put(v2.REQUEST_NOTIFICATION, true);
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity) {
        if (activity != null && Build.VERSION.SDK_INT >= 33) {
            return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
        }
        return false;
    }
}
