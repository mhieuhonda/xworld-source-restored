package tech.sud.runtime.component.c;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Vibrator;
import android.provider.Settings;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static void a(Activity activity, int i10, int i11) {
        if (activity == null) {
            return;
        }
        activity.setRequestedOrientation(i10 < i11 ? 0 : 1);
    }

    public static String b(Context context) {
        ClipData primaryClip;
        return (context == null || (primaryClip = ((ClipboardManager) context.getSystemService("clipboard")).getPrimaryClip()) == null) ? "" : primaryClip.getItemAt(0).getText().toString();
    }

    public static void a(Activity activity, String str) {
        if (activity == null) {
        }
        str.getClass();
        switch (str) {
            case "landscapeLeft":
                activity.setRequestedOrientation(8);
                break;
            case "landscape":
                activity.setRequestedOrientation(6);
                break;
            case "landscapeRight":
                activity.setRequestedOrientation(0);
                break;
            default:
                activity.setRequestedOrientation(1);
                break;
        }
    }

    public static void a(Activity activity, boolean z10) {
        if (activity == null) {
            return;
        }
        if (z10) {
            activity.getWindow().addFlags(128);
        } else {
            activity.getWindow().clearFlags(128);
        }
    }

    public static String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
            boolean z10 = intExtra == 2 || intExtra == 5;
            int iRound = Math.round((r6.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1) * 100) / r6.getIntExtra("scale", -1));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(FirebaseAnalytics.Param.LEVEL, "" + iRound);
            jSONObject.put("isCharging", z10);
            return jSONObject.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static boolean a(Context context, String str) {
        if (context == null) {
            return false;
        }
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("sud clip data", str));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r1
      0x000f: PHI (r1v2 float) = (r1v0 float), (r1v1 float) binds: [B:3:0x000d, B:6:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.app.Activity r3, float r4) {
        /*
            android.view.Window r3 = r3.getWindow()
            android.view.WindowManager$LayoutParams r0 = r3.getAttributes()
            r1 = 1008981770(0x3c23d70a, float:0.01)
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto L11
        Lf:
            r4 = r1
            goto L18
        L11:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L18
            goto Lf
        L18:
            r0.screenBrightness = r4
            r3.setAttributes(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.sud.runtime.component.c.c.a(android.app.Activity, float):void");
    }

    public static float a(Activity activity) {
        float f10 = 0.0f;
        if (activity == null) {
            return 0.0f;
        }
        try {
            float f11 = activity.getWindow().getAttributes().screenBrightness;
            if (f11 >= 0.0f) {
                return f11;
            }
            try {
                return Settings.System.getInt(activity.getContentResolver(), "screen_brightness", 0) / 255.0f;
            } catch (Exception e10) {
                e = e10;
                f10 = f11;
                e.printStackTrace();
                return f10;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static void a(Context context, int i10) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(i10);
    }
}
