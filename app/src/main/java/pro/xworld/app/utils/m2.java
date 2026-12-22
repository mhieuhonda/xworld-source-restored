package pro.xworld.app.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.alphawallet.app.C;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.login.LoginManager;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import pro.xworld.app.R$string;
import pro.xworld.app.WorldApplication;
import pro.xworld.app.ui.splash.WelcomeActivity;

/* JADX INFO: loaded from: classes8.dex */
public class m2 {
    public static final long DAY_MILL_SECOND = 86400000;

    public static String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 != 9) {
                String upperCase = Integer.toHexString(bArr[i10] & 255).toUpperCase();
                if (upperCase.length() == 1) {
                    sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                }
                sb2.append(upperCase);
            }
        }
        return sb2.toString();
    }

    public static void addMarginTop(View view, int i10) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin += i10;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean areActivityIntent(@NonNull Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        return !(Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)).isEmpty() : packageManager.queryIntentActivities(intent, 65536).isEmpty());
    }

    public static boolean b(Context context) {
        try {
            Field declaredField = context.getPackageManager().getClass().getDeclaredField("mPM");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(context.getPackageManager());
            if (obj == null) {
                return false;
            }
            Class<?> cls = obj.getClass();
            m0.Companion.getInstance().setCrm(true);
            return !Proxy.isProxyClass(cls);
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static Signature c(Context context) {
        try {
            String packageName = context.getPackageName();
            if (b(context)) {
                return context.getPackageManager().getPackageInfo(packageName, 64).signatures[0];
            }
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static boolean checkNeedUpdate(Context context, String str, String str2) {
        String[] strArrSplit = str2.split("\\.");
        String[] strArrSplit2 = getVersionName(context, str).split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMin = Math.min(length, length2);
        for (int i10 = 0; i10 < iMin; i10++) {
            try {
                int i11 = Integer.parseInt(strArrSplit[i10]);
                int i12 = Integer.parseInt(strArrSplit2[i10]);
                if (i11 > i12) {
                    return true;
                }
                if (i11 < i12) {
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return length > length2;
    }

    public static boolean checkQm(Context context) {
        String strD = d(context);
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        Iterator<String> it = CheckHelper.INSTANCE.getSigns().iterator();
        while (it.hasNext()) {
            if (strD.equals(getQm(false, it.next()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkRShenhe() {
        pro.xworld.app.c.isReview();
        return false;
    }

    public static void copyText(Context context, CharSequence charSequence) {
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(context.getPackageName(), charSequence));
            Toast.makeText(context, context.getResources().getString(R$string.toast_copy_success), 0).show();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String d(Context context) {
        Signature signatureC = c(context);
        if (signatureC == null) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(signatureC.toByteArray());
            m0.Companion.getInstance().setCq(true);
            return a(bArrDigest);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String decode(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 2));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void e() {
        try {
            LoginManager.getInstance().logOut();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String encodeByBase64(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 2);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void f(Context context) {
        new GoogleAccountHelper().logoutGoogle(context);
    }

    public static void g() {
        try {
            if (ru.ok.android.sdk.a.hasInstance()) {
                ru.ok.android.sdk.a.getInstance().clearTokens();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String getDate(long j10) {
        Date date = new Date(j10 * 1000);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return (calendar.get(1) == Calendar.getInstance().get(1) ? new SimpleDateFormat("dd/MM", Locale.getDefault()) : new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())).format(date);
    }

    public static long getDay0Clock() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (jCurrentTimeMillis - ((((long) TimeZone.getDefault().getRawOffset()) + jCurrentTimeMillis) % 86400000)) + 86400000;
    }

    public static String getFacebookInstall() {
        StringBuilder sb2 = new StringBuilder();
        WorldApplication worldApplicationInstance = WorldApplication.INSTANCE.instance();
        for (String str : m0.Companion.getInstance().getFacebookList()) {
            if (pro.xworld.usagewindow.b0.isPackageInstalled(worldApplicationInstance, str)) {
                sb2.append(str.substring(str.lastIndexOf(v8.a.JWT_DELIMITER) + 1));
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public static float getMinBackupAssets() {
        return v2.INSTANCE.getNormalInstance().getFloat(v2.MIN_ONLINE_ASSETS_FOR_BACKUP, 0.5f);
    }

    public static Uri getPackageNameUri(@NonNull Context context) {
        return Uri.parse("package:" + context.getPackageName());
    }

    public static String getPubDate(Context context, long j10) {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - j10;
        if (jCurrentTimeMillis < 60) {
            return context.getString(R$string.pub_date_sec);
        }
        int i10 = (int) (jCurrentTimeMillis / 60);
        if (i10 < 60) {
            return context.getString(R$string.pub_date_min_format, Integer.valueOf(i10));
        }
        int i11 = i10 / 60;
        if (i11 < 24) {
            return context.getString(R$string.pub_date_hour_format, Integer.valueOf(i11));
        }
        int i12 = i11 / 24;
        if (i12 < 7) {
            return context.getString(R$string.pub_date_day_format, Integer.valueOf(i12));
        }
        Date date = new Date(j10 * 1000);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return (calendar.get(1) == Calendar.getInstance().get(1) ? new SimpleDateFormat("dd-MM", Locale.getDefault()) : new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())).format(date);
    }

    public static String getQm(boolean z10, String str) {
        if (!z10) {
            return str;
        }
        return str.substring(0, 27) + str.substring(30);
    }

    public static String getTelegramInstall() {
        StringBuilder sb2 = new StringBuilder();
        WorldApplication worldApplicationInstance = WorldApplication.INSTANCE.instance();
        for (String str : m0.Companion.getInstance().getTelegramList()) {
            if (pro.xworld.usagewindow.b0.isPackageInstalled(worldApplicationInstance, str)) {
                String strSubstring = str.substring(str.lastIndexOf(v8.a.JWT_DELIMITER) + 1);
                if (str.equalsIgnoreCase("org.vidogram.messenger")) {
                    strSubstring = strSubstring + "1";
                }
                sb2.append(strSubstring);
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public static String getTwitterInstall() {
        return pro.xworld.usagewindow.b0.isPackageInstalled(WorldApplication.INSTANCE.instance(), C.TWITTER_PACKAGE_NAME) ? "x" : "";
    }

    public static String getVersionName(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static String humanOtherWalletNum(double d10, int i10) {
        if (d10 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        String plainString = Math.abs(d10 % 1.0d) > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? BigDecimal.valueOf(d10).toPlainString() : String.valueOf((int) d10);
        if (d10 >= 1000.0d) {
            int iIndexOf = plainString.indexOf(v8.a.JWT_DELIMITER);
            StringBuilder sb2 = new StringBuilder(plainString);
            if (iIndexOf < 4) {
                iIndexOf = plainString.length() > 3 ? plainString.length() : 0;
            }
            if (iIndexOf > 0) {
                for (int i11 = iIndexOf - 3; i11 > 0; i11 -= 3) {
                    sb2.insert(i11, ",");
                }
            }
            plainString = sb2.toString();
        }
        int iLastIndexOf = plainString.lastIndexOf(v8.a.JWT_DELIMITER);
        if (iLastIndexOf <= 0 || (plainString.length() - iLastIndexOf) - 1 <= i10) {
            return plainString;
        }
        int i12 = i10 + iLastIndexOf;
        int i13 = i12;
        while (true) {
            if (i13 < iLastIndexOf) {
                break;
            }
            if (plainString.charAt(i13) == '.') {
                i12 = i13;
                break;
            }
            if (plainString.charAt(i13) != '0') {
                i12 = i13 + 1;
                break;
            }
            i13--;
        }
        return plainString.substring(0, i12);
    }

    public static String humanReadableNum(int i10) {
        return i10 < 10000 ? String.valueOf(i10) : String.format("%.1fk", Float.valueOf(i10 / 1000.0f));
    }

    public static String humanVnWalletNum(double d10, int i10) {
        if (d10 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        String strReplace = (Math.abs(d10 % 1.0d) > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? BigDecimal.valueOf(d10).toPlainString() : String.valueOf((int) d10)).replace(v8.a.JWT_DELIMITER, ",");
        if (d10 >= 1000.0d) {
            int iIndexOf = strReplace.indexOf(",");
            StringBuilder sb2 = new StringBuilder(strReplace);
            if (iIndexOf < 4) {
                iIndexOf = strReplace.length() > 3 ? strReplace.length() : 0;
            }
            if (iIndexOf > 0) {
                for (int i11 = iIndexOf - 3; i11 > 0; i11 -= 3) {
                    sb2.insert(i11, v8.a.JWT_DELIMITER);
                }
            }
            strReplace = sb2.toString();
        }
        int iLastIndexOf = strReplace.lastIndexOf(",");
        if (iLastIndexOf <= 0 || (strReplace.length() - iLastIndexOf) - 1 <= i10) {
            return strReplace;
        }
        int i12 = i10 + iLastIndexOf;
        int i13 = i12;
        while (true) {
            if (i13 < iLastIndexOf) {
                break;
            }
            if (strReplace.charAt(i13) == ',') {
                i12 = i13;
                break;
            }
            if (strReplace.charAt(i13) != '0') {
                i12 = i13 + 1;
                break;
            }
            i13--;
        }
        return strReplace.substring(0, i12);
    }

    public static String humanWalletNum(double d10, int i10) {
        return isNormalDecimal() ? humanOtherWalletNum(d10, i10) : humanVnWalletNum(d10, i10);
    }

    public static boolean isNormalDecimal() {
        return ("vn".equalsIgnoreCase(pro.xworld.app.c.getCountryCode()) || "id".equalsIgnoreCase(pro.xworld.app.c.getCountryCode()) || "br".equalsIgnoreCase(pro.xworld.app.c.getCountryCode())) ? false : true;
    }

    public static void logoutAccount(Context context) {
        e();
        f(context);
        g();
    }

    public static void logoutWithClearData(Context context) {
        pro.xworld.app.b.getInstance(context.getApplicationContext()).clearUserData();
        pro.xworld.app.b.getInstance(context.getApplicationContext()).setUserWalletAddress(null);
        v2 v2Var = v2.INSTANCE;
        v2Var.getNormalInstance().remove(v2.WALLET_ADDRESS);
        v2Var.getNormalInstance().remove(v2.WALLET_BACKUP2GOOGLE);
        w1.remove(context, "wallet_created");
        v2Var.getNormalInstance().remove(v2.GOOGLE_ACCOUNT_NAME);
        v2Var.getNormalInstance().remove(v2.APP_INSTANCE_ID);
        logoutAccount(context);
    }

    public static String simNumanWalletNum(double d10) {
        if (d10 >= 1.0E7d) {
            return ((int) (d10 / 1000000.0d)) + "M";
        }
        if (d10 >= 1000000.0d) {
            return humanWalletNum(d10 / 1000000.0d, 1) + "M";
        }
        if (d10 >= 100000.0d) {
            return ((int) (d10 / 1000.0d)) + "K";
        }
        if (d10 < 1000.0d) {
            return d10 >= 100.0d ? String.valueOf((int) d10) : d10 >= 10.0d ? humanWalletNum(d10, 1) : d10 < 1.0E-6d ? humanWalletNum(d10, 10) : d10 < 1.0E-5d ? humanWalletNum(d10, 9) : d10 < 1.0E-4d ? humanWalletNum(d10, 8) : d10 < 0.001d ? humanWalletNum(d10, 7) : d10 < 0.01d ? humanWalletNum(d10, 6) : humanWalletNum(d10, 2);
        }
        return humanWalletNum(d10 / 1000.0d, 1) + "K";
    }

    public static void startNetworkSettingActivity(Context context) {
        new Intent();
        Intent intent = new Intent("android.settings.SETTINGS");
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        context.startActivity(intent);
    }

    public static Bitmap stringToBitmap(String str) {
        try {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0].split(";")[0].split("/")[1];
            byte[] bArrDecode = Base64.decode(strArrSplit[1], 2);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void tryLaunchMainApp(Context context) {
        if (WorldApplication.INSTANCE.instance().getAppLifecycle().isActivityExistsInStack(g0.giveMainClass())) {
            return;
        }
        try {
            Intent intent = new Intent(context, (Class<?>) WelcomeActivity.class);
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            context.startActivity(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
