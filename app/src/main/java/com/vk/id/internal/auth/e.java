package com.vk.id.internal.auth;

import android.net.Uri;
import android.util.Base64;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.vk.id.OAuth;
import com.vk.id.auth.VKIDAuthParams;
import com.vk.silentauth.SilentAuthInfo;
import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VKIDAuthParams.Locale.values().length];
            try {
                iArr[VKIDAuthParams.Locale.RUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VKIDAuthParams.Locale.UKR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VKIDAuthParams.Locale.ENG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VKIDAuthParams.Locale.SPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VKIDAuthParams.Locale.GERMAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VKIDAuthParams.Locale.POL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VKIDAuthParams.Locale.FRA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VKIDAuthParams.Locale.TURKEY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VKIDAuthParams.Theme.values().length];
            try {
                iArr2[VKIDAuthParams.Theme.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VKIDAuthParams.Theme.Dark.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final Uri.Builder a(d dVar) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("app_id", dVar.getAppId()).appendQueryParameter(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, ru.ok.android.sdk.d.PARAM_CODE).appendQueryParameter("redirect_uri", dVar.getRedirectUri()).appendQueryParameter(ServerProtocol.DIALOG_PARAM_CODE_CHALLENGE_METHOD, dVar.getCodeChallengeMethod()).appendQueryParameter(ServerProtocol.DIALOG_PARAM_CODE_CHALLENGE, dVar.getCodeChallenge()).appendQueryParameter(ServerProtocol.DIALOG_PARAM_STATE, dVar.getState()).appendQueryParameter(SilentAuthInfo.KEY_UUID, dVar.getDeviceId());
        if (dVar.getOAuth() != null) {
            builderAppendQueryParameter.appendQueryParameter(NativeProtocol.WEB_DIALOG_ACTION, b(dVar.getOAuth()));
        }
        if (dVar.getLocale() != null) {
            builderAppendQueryParameter.appendQueryParameter("lang_id", dVar.getLocale());
        }
        if (dVar.getTheme() != null) {
            builderAppendQueryParameter.appendQueryParameter("scheme", dVar.getTheme());
        }
        if (dVar.getWebAuthPhoneScreen()) {
            builderAppendQueryParameter.appendQueryParameter("screen", "phone");
        }
        Intrinsics.checkNotNull(builderAppendQueryParameter);
        return builderAppendQueryParameter;
    }

    public static final String b(OAuth oAuth) throws IOException {
        String strEncodeToString = Base64.encodeToString(z.encodeToByteArray("{\"name\":\"sdk_oauth\",\"params\":{\"oauth\":\"" + oAuth.getServerName() + "\"}}"), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        StringBuilder sb2 = new StringBuilder();
        int length = strEncodeToString.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strEncodeToString.charAt(i10);
            if (cCharAt != '\n') {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final Uri basicCodeFlowUri(@NotNull String appPackage) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        return new Uri.Builder().scheme(appPackage).authority("vkcexternalauth-codeflow").build();
    }

    @NotNull
    public static final Uri toAuthUriBrowser(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Uri uriBuild = a(dVar).scheme("https").authority("id.vk.com").path("auth").build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @NotNull
    public static final Uri toAuthUriCodeFlow(@NotNull d dVar, @NotNull String appPackage) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        Uri uriBuild = a(dVar).scheme(appPackage).authority("vkcexternalauth-codeflow").build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @NotNull
    public static final String toQueryParam(@NotNull VKIDAuthParams.Locale locale) {
        int i10;
        Intrinsics.checkNotNullParameter(locale, "<this>");
        switch (a.$EnumSwitchMapping$0[locale.ordinal()]) {
            case 1:
                i10 = 0;
                break;
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 3;
                break;
            case 4:
                i10 = 4;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 15;
                break;
            case 7:
                i10 = 16;
                break;
            case 8:
                i10 = 82;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return String.valueOf(i10);
    }

    @NotNull
    public static final String toQueryParam(@NotNull VKIDAuthParams.Theme theme) {
        Intrinsics.checkNotNullParameter(theme, "<this>");
        int i10 = a.$EnumSwitchMapping$1[theme.ordinal()];
        if (i10 == 1) {
            return "bright_light";
        }
        if (i10 == 2) {
            return "space_gray";
        }
        throw new NoWhenBranchMatchedException();
    }
}
