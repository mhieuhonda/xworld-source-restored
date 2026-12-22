package pro.xworld.usagewindow;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import pro.xworld.app.utils.k1;

/* JADX INFO: loaded from: classes8.dex */
public class b0 {
    public static boolean checkFloatPermission(Context context) {
        try {
            return k1.checkPermission(context);
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean isPackageInstalled(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static boolean launchPackage(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                return false;
            }
            context.startActivity(launchIntentForPackage);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
