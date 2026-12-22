package an;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;
import pro.xworld.app.utils.y1;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 {

    @NotNull
    public static final j0 INSTANCE = new j0();

    public final String a() {
        return y1.isHuawei() ? "com.android.settings.fingerprint.FingerprintSettingsActivity" : y1.isXiaomi() ? "com.android.settings.NewFingerprintActivity" : y1.isVivo() ? "com.android.settings.Settings$FingerpintAndFaceSettingsActivity" : y1.isMeizu() ? "com.android.settings.Settings$SecurityDashboardActivity" : y1.isZte() ? "com.android.settings.ChooseLockGeneric" : y1.isOneplus() ? "com.android.settings.biometrics.fingerprint.FingerprintEnrollIntroduction" : y1.isNubia() ? "cn.nubia.settings.fingerprint.FingerprintSettings" : y1.isSony() ? "com.android.settings.Settings$FingerprintEnrollSuggestionActivity" : y1.isSamsung() ? "com.samsung.android.settings.biometrics.BiometricsDisclaimerActivity" : "com.android.settings.Settings";
    }

    public final void b(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        try {
            try {
                intent.setComponent(new ComponentName("com.coloros.fingerprint", "com.coloros.fingerprint.FingerLockActivity"));
                context.startActivity(intent);
            } catch (Exception unused) {
                intent.setComponent(new ComponentName("com.coloros.fingerprint", "com.coloros.fingerprint.FingerprintSettings"));
                context.startActivity(intent);
            }
        } catch (Exception unused2) {
            intent.setComponent(new ComponentName("com.android.settings", "com.coloros.settings.feature.fingerprint.ColorFingerprintSettings"));
            context.startActivity(intent);
        }
    }

    public final void c(Context context) {
        try {
            context.startActivity(new Intent("android.settings.SETTINGS"));
        } catch (Exception unused) {
            Toast.makeText(context, R$string.permission_fingerprint_toast, 1).show();
        }
    }

    public final void gotoFingerPrint(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (y1.isOppo()) {
                b(context);
                return;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.android.settings", a()));
            intent.setAction("android.intent.action.VIEW");
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            context.startActivity(intent);
        } catch (Exception unused) {
            c(context);
        }
    }
}
