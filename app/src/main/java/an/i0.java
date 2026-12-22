package an;

import android.app.Activity;
import android.util.Base64;
import com.facebook.appevents.AppEventsConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f456a = true;

    @NotNull
    public static final String decode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            Intrinsics.checkNotNull(bArrDecode);
            return new String(bArrDecode, Charsets.UTF_8);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @NotNull
    public static final String encode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = str.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @NotNull
    public static final g0 getBiometric(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return new h0(activity, f456a);
    }

    public static final boolean getBiometricSupportQ() {
        return f456a;
    }

    public static final boolean notSupportBiometric(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return getBiometric(activity).checkBiometric() == 1;
    }

    public static final void setBiometricSupportQ(boolean z10) {
        f456a = z10;
    }

    public static final byte toHexByte(char c10) {
        return (byte) kotlin.text.e0.indexOf$default((CharSequence) "0123456789ABCDEF", c10, 0, false, 6, (Object) null);
    }

    @NotNull
    public static final byte[] toHexByteArray(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (toHexByte(charArray[i11 + 1]) | (toHexByte(charArray[i11]) << 4));
        }
        return bArr;
    }

    @NotNull
    public static final String toHexString(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                sb2.append(hexString);
            } else {
                sb2.append(hexString);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final void tryAuthenticate(@NotNull g0 g0Var, @NotNull Activity activity, @NotNull Function1<? super Cipher, Unit> onSuccess, @NotNull Function2<? super Integer, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        int iCheckBiometric = g0Var.checkBiometric();
        if (iCheckBiometric == 1) {
            Integer numValueOf = Integer.valueOf(iCheckBiometric);
            String string = activity.getResources().getString(R$string.finger_tip_not);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            onError.invoke(numValueOf, string);
            return;
        }
        if (iCheckBiometric == 11) {
            Integer numValueOf2 = Integer.valueOf(iCheckBiometric);
            String string2 = activity.getResources().getString(R$string.finger_tip_add);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            onError.invoke(numValueOf2, string2);
            return;
        }
        if (iCheckBiometric != 14) {
            g0Var.authenticate(onSuccess, onError);
            return;
        }
        Integer numValueOf3 = Integer.valueOf(iCheckBiometric);
        String string3 = activity.getResources().getString(R$string.finger_tip_lock);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        onError.invoke(numValueOf3, string3);
    }
}
