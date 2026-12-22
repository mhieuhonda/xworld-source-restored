package com.google.firebase.auth.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.api.Status;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.FirebaseError;
import com.google.zxing.client.android.Intents;
import fe.f1;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public final class zzao {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NonNull
    private static Status zza(String str, String str2) {
        int i10;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2130504259:
                if (str.equals("USER_CANCELLED")) {
                    b10 = 0;
                }
                break;
            case -2065866930:
                if (str.equals("INVALID_RECIPIENT_EMAIL")) {
                    b10 = 1;
                }
                break;
            case -2014808264:
                if (str.equals("WEB_CONTEXT_ALREADY_PRESENTED")) {
                    b10 = 2;
                }
                break;
            case -2005236790:
                if (str.equals("INTERNAL_SUCCESS_SIGN_OUT")) {
                    b10 = 3;
                }
                break;
            case -2001169389:
                if (str.equals("INVALID_IDP_RESPONSE")) {
                    b10 = 4;
                }
                break;
            case -1944433728:
                if (str.equals("DYNAMIC_LINK_NOT_ACTIVATED")) {
                    b10 = 5;
                }
                break;
            case -1800638118:
                if (str.equals("QUOTA_EXCEEDED")) {
                    b10 = 6;
                }
                break;
            case -1774756919:
                if (str.equals("WEB_NETWORK_REQUEST_FAILED")) {
                    b10 = 7;
                }
                break;
            case -1699246888:
                if (str.equals("INVALID_RECAPTCHA_VERSION")) {
                    b10 = 8;
                }
                break;
            case -1603818979:
                if (str.equals("RECAPTCHA_NOT_ENABLED")) {
                    b10 = 9;
                }
                break;
            case -1587614300:
                if (str.equals("EXPIRED_OOB_CODE")) {
                    b10 = 10;
                }
                break;
            case -1584641425:
                if (str.equals("UNAUTHORIZED_DOMAIN")) {
                    b10 = Ascii.VT;
                }
                break;
            case -1583894766:
                if (str.equals("INVALID_OOB_CODE")) {
                    b10 = Ascii.FF;
                }
                break;
            case -1458751677:
                if (str.equals("MISSING_EMAIL")) {
                    b10 = Ascii.CR;
                }
                break;
            case -1421414571:
                if (str.equals("INVALID_CODE")) {
                    b10 = Ascii.SO;
                }
                break;
            case -1368998244:
                if (str.equals("INVALID_HOSTING_LINK_DOMAIN")) {
                    b10 = Ascii.SI;
                }
                break;
            case -1345867105:
                if (str.equals("TOKEN_EXPIRED")) {
                    b10 = 16;
                }
                break;
            case -1340100504:
                if (str.equals("INVALID_TENANT_ID")) {
                    b10 = 17;
                }
                break;
            case -1242922234:
                if (str.equals("ALTERNATE_CLIENT_IDENTIFIER_REQUIRED")) {
                    b10 = Ascii.DC2;
                }
                break;
            case -1232010689:
                if (str.equals("INVALID_SESSION_INFO")) {
                    b10 = 19;
                }
                break;
            case -1202691903:
                if (str.equals("SECOND_FACTOR_EXISTS")) {
                    b10 = Ascii.DC4;
                }
                break;
            case -1112393964:
                if (str.equals("INVALID_EMAIL")) {
                    b10 = Ascii.NAK;
                }
                break;
            case -1063710844:
                if (str.equals("ADMIN_ONLY_OPERATION")) {
                    b10 = Ascii.SYN;
                }
                break;
            case -974503964:
                if (str.equals("MISSING_OR_INVALID_NONCE")) {
                    b10 = Ascii.ETB;
                }
                break;
            case -863830559:
                if (str.equals("INVALID_CERT_HASH")) {
                    b10 = Ascii.CAN;
                }
                break;
            case -828507413:
                if (str.equals("NO_SUCH_PROVIDER")) {
                    b10 = Ascii.EM;
                }
                break;
            case -749743758:
                if (str.equals("MFA_ENROLLMENT_NOT_FOUND")) {
                    b10 = Ascii.SUB;
                }
                break;
            case -736207500:
                if (str.equals("MISSING_PASSWORD")) {
                    b10 = Ascii.ESC;
                }
                break;
            case -646022241:
                if (str.equals("CREDENTIAL_TOO_OLD_LOGIN_AGAIN")) {
                    b10 = Ascii.FS;
                }
                break;
            case -595928767:
                if (str.equals(Intents.Scan.TIMEOUT)) {
                    b10 = Ascii.GS;
                }
                break;
            case -505579581:
                if (str.equals("INVALID_REQ_TYPE")) {
                    b10 = Ascii.RS;
                }
                break;
            case -406804866:
                if (str.equals("INVALID_LOGIN_CREDENTIALS")) {
                    b10 = Ascii.US;
                }
                break;
            case -380728810:
                if (str.equals("INVALID_RECAPTCHA_ACTION")) {
                    b10 = 32;
                }
                break;
            case -333672188:
                if (str.equals("OPERATION_NOT_ALLOWED")) {
                    b10 = 33;
                }
                break;
            case -294485423:
                if (str.equals("WEB_INTERNAL_ERROR")) {
                    b10 = 34;
                }
                break;
            case -217128228:
                if (str.equals("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                    b10 = 35;
                }
                break;
            case -122667194:
                if (str.equals("MISSING_MFA_ENROLLMENT_ID")) {
                    b10 = 36;
                }
                break;
            case -75433118:
                if (str.equals("USER_NOT_FOUND")) {
                    b10 = 37;
                }
                break;
            case -52772551:
                if (str.equals("CAPTCHA_CHECK_FAILED")) {
                    b10 = 38;
                }
                break;
            case -40686718:
                if (str.equals("WEAK_PASSWORD")) {
                    b10 = 39;
                }
                break;
            case 15352275:
                if (str.equals("EMAIL_NOT_FOUND")) {
                    b10 = 40;
                }
                break;
            case 210308040:
                if (str.equals("UNSUPPORTED_FIRST_FACTOR")) {
                    b10 = 41;
                }
                break;
            case 269327773:
                if (str.equals("INVALID_SENDER")) {
                    b10 = 42;
                }
                break;
            case 278802867:
                if (str.equals("MISSING_PHONE_NUMBER")) {
                    b10 = 43;
                }
                break;
            case 408411681:
                if (str.equals("INVALID_DYNAMIC_LINK_DOMAIN")) {
                    b10 = 44;
                }
                break;
            case 423563023:
                if (str.equals("MISSING_MFA_PENDING_CREDENTIAL")) {
                    b10 = 45;
                }
                break;
            case 429251986:
                if (str.equals("UNSUPPORTED_PASSTHROUGH_OPERATION")) {
                    b10 = 46;
                }
                break;
            case 483847807:
                if (str.equals("EMAIL_EXISTS")) {
                    b10 = 47;
                }
                break;
            case 491979549:
                if (str.equals("INVALID_ID_TOKEN")) {
                    b10 = 48;
                }
                break;
            case 492072102:
                if (str.equals("WEB_STORAGE_UNSUPPORTED")) {
                    b10 = 49;
                }
                break;
            case 492515765:
                if (str.equals("MISSING_CLIENT_TYPE")) {
                    b10 = 50;
                }
                break;
            case 530628231:
                if (str.equals("MISSING_RECAPTCHA_VERSION")) {
                    b10 = 51;
                }
                break;
            case 542728406:
                if (str.equals("PASSWORD_LOGIN_DISABLED")) {
                    b10 = 52;
                }
                break;
            case 582457886:
                if (str.equals("UNVERIFIED_EMAIL")) {
                    b10 = 53;
                }
                break;
            case 605031096:
                if (str.equals("REJECTED_CREDENTIAL")) {
                    b10 = 54;
                }
                break;
            case 745638750:
                if (str.equals("INVALID_MFA_PENDING_CREDENTIAL")) {
                    b10 = 55;
                }
                break;
            case 786916712:
                if (str.equals("INVALID_VERIFICATION_PROOF")) {
                    b10 = 56;
                }
                break;
            case 799258561:
                if (str.equals("INVALID_PROVIDER_ID")) {
                    b10 = 57;
                }
                break;
            case 819646646:
                if (str.equals("CREDENTIAL_MISMATCH")) {
                    b10 = 58;
                }
                break;
            case 844240628:
                if (str.equals("WEB_CONTEXT_CANCELED")) {
                    b10 = 59;
                }
                break;
            case 886186878:
                if (str.equals("REQUIRES_SECOND_FACTOR_AUTH")) {
                    b10 = 60;
                }
                break;
            case 895302372:
                if (str.equals("MISSING_CLIENT_IDENTIFIER")) {
                    b10 = 61;
                }
                break;
            case 922685102:
                if (str.equals("INVALID_MESSAGE_PAYLOAD")) {
                    b10 = 62;
                }
                break;
            case 989000548:
                if (str.equals("RESET_PASSWORD_EXCEED_LIMIT")) {
                    b10 = f1.REPLACEMENT_BYTE;
                }
                break;
            case 1034932393:
                if (str.equals("INVALID_PENDING_TOKEN")) {
                    b10 = SignedBytes.MAX_POWER_OF_TWO;
                }
                break;
            case 1072360691:
                if (str.equals("INVALID_CUSTOM_TOKEN")) {
                    b10 = 65;
                }
                break;
            case 1094975491:
                if (str.equals("INVALID_PASSWORD")) {
                    b10 = 66;
                }
                break;
            case 1107081238:
                if (str.equals("<<Network Error>>")) {
                    b10 = 67;
                }
                break;
            case 1113992697:
                if (str.equals("INVALID_RECAPTCHA_TOKEN")) {
                    b10 = 68;
                }
                break;
            case 1141576252:
                if (str.equals("SESSION_EXPIRED")) {
                    b10 = 69;
                }
                break;
            case 1199811910:
                if (str.equals("MISSING_CODE")) {
                    b10 = 70;
                }
                break;
            case 1226505451:
                if (str.equals("FEDERATED_USER_ID_ALREADY_LINKED")) {
                    b10 = 71;
                }
                break;
            case 1308491624:
                if (str.equals("MISSING_RECAPTCHA_TOKEN")) {
                    b10 = 72;
                }
                break;
            case 1388786705:
                if (str.equals("INVALID_IDENTIFIER")) {
                    b10 = 73;
                }
                break;
            case 1433767024:
                if (str.equals("USER_DISABLED")) {
                    b10 = 74;
                }
                break;
            case 1442968770:
                if (str.equals("INVALID_PHONE_NUMBER")) {
                    b10 = 75;
                }
                break;
            case 1494923453:
                if (str.equals("INVALID_APP_CREDENTIAL")) {
                    b10 = 76;
                }
                break;
            case 1497901284:
                if (str.equals("TOO_MANY_ATTEMPTS_TRY_LATER")) {
                    b10 = 77;
                }
                break;
            case 1803454477:
                if (str.equals("MISSING_CONTINUE_URI")) {
                    b10 = 78;
                }
                break;
            case 1898790704:
                if (str.equals("MISSING_SESSION_INFO")) {
                    b10 = 79;
                }
                break;
            case 2063209097:
                if (str.equals("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                    b10 = 80;
                }
                break;
            case 2082564316:
                if (str.equals("UNSUPPORTED_TENANT_OPERATION")) {
                    b10 = 81;
                }
                break;
        }
        switch (b10) {
            case 0:
                i10 = 18001;
                break;
            case 1:
                i10 = 17033;
                break;
            case 2:
                i10 = 17057;
                break;
            case 3:
                i10 = 17091;
                break;
            case 4:
            case 31:
            case 64:
                i10 = FirebaseError.ERROR_INVALID_CREDENTIAL;
                break;
            case 5:
                i10 = 17068;
                break;
            case 6:
                i10 = 17052;
                break;
            case 7:
                i10 = 17061;
                break;
            case 8:
                i10 = 17206;
                break;
            case 9:
                i10 = 17200;
                break;
            case 10:
                i10 = 17029;
                break;
            case 11:
                i10 = 17038;
                break;
            case 12:
                i10 = 17030;
                break;
            case 13:
                i10 = 17034;
                break;
            case 14:
                i10 = 17044;
                break;
            case 15:
                i10 = 17214;
                break;
            case 16:
                i10 = FirebaseError.ERROR_USER_TOKEN_EXPIRED;
                break;
            case 17:
                i10 = 17079;
                break;
            case 18:
                i10 = 18002;
                break;
            case 19:
                i10 = 17046;
                break;
            case 20:
                i10 = 17087;
                break;
            case 21:
            case 73:
                i10 = FirebaseError.ERROR_INVALID_EMAIL;
                break;
            case 22:
                i10 = 17085;
                break;
            case 23:
                i10 = 17094;
                break;
            case 24:
                i10 = 17064;
                break;
            case 25:
                i10 = FirebaseError.ERROR_NO_SUCH_PROVIDER;
                break;
            case 26:
                i10 = 17084;
                break;
            case 27:
                i10 = 17035;
                break;
            case 28:
                i10 = FirebaseError.ERROR_REQUIRES_RECENT_LOGIN;
                break;
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case ConstraintLayout.b.a.GUIDELINE_USE_RTL /* 67 */:
                i10 = FirebaseError.ERROR_NETWORK_REQUEST_FAILED;
                break;
            case 30:
                i10 = 17207;
                break;
            case 32:
                i10 = 17203;
                break;
            case 33:
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                i10 = FirebaseError.ERROR_OPERATION_NOT_ALLOWED;
                break;
            case 34:
                i10 = 17062;
                break;
            case 35:
                i10 = 17088;
                break;
            case 36:
                i10 = 17082;
                break;
            case 37:
            case 40:
                i10 = FirebaseError.ERROR_USER_NOT_FOUND;
                break;
            case 38:
                i10 = 17056;
                break;
            case 39:
                i10 = FirebaseError.ERROR_WEAK_PASSWORD;
                break;
            case 41:
                i10 = 17089;
                break;
            case 42:
                i10 = 17032;
                break;
            case 43:
                i10 = 17041;
                break;
            case 44:
                i10 = 17074;
                break;
            case 45:
                i10 = 17081;
                break;
            case 46:
                i10 = 17095;
                break;
            case 47:
                i10 = FirebaseError.ERROR_EMAIL_ALREADY_IN_USE;
                break;
            case 48:
                i10 = FirebaseError.ERROR_INVALID_USER_TOKEN;
                break;
            case ConstraintLayout.b.a.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                i10 = 17065;
                break;
            case 50:
                i10 = 17204;
                break;
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_TAG /* 51 */:
                i10 = 17205;
                break;
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                i10 = 17086;
                break;
            case ConstraintLayout.b.a.LAYOUT_MARGIN_BASELINE /* 54 */:
                i10 = 17075;
                break;
            case ConstraintLayout.b.a.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                i10 = 17083;
                break;
            case 56:
                i10 = 17049;
                break;
            case 57:
                i10 = 17071;
                break;
            case 58:
                i10 = FirebaseError.ERROR_CUSTOM_TOKEN_MISMATCH;
                break;
            case 59:
                i10 = 17058;
                break;
            case 60:
                i10 = 17078;
                break;
            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                i10 = 17093;
                break;
            case 62:
                i10 = 17031;
                break;
            case 63:
            case IjkMediaMeta.FF_PROFILE_H264_MAIN /* 77 */:
                i10 = FirebaseError.ERROR_TOO_MANY_REQUESTS;
                break;
            case 65:
                i10 = FirebaseError.ERROR_INVALID_CUSTOM_TOKEN;
                break;
            case 66:
                i10 = FirebaseError.ERROR_WRONG_PASSWORD;
                break;
            case 68:
                i10 = 17202;
                break;
            case 69:
                i10 = 17051;
                break;
            case 70:
                i10 = 17043;
                break;
            case 71:
                i10 = FirebaseError.ERROR_CREDENTIAL_ALREADY_IN_USE;
                break;
            case 72:
                i10 = 17201;
                break;
            case 74:
                i10 = FirebaseError.ERROR_USER_DISABLED;
                break;
            case 75:
                i10 = 17042;
                break;
            case 76:
                i10 = FirebaseError.ERROR_APP_NOT_AUTHORIZED;
                break;
            case 78:
                i10 = 17040;
                break;
            case 79:
                i10 = 17045;
                break;
            case 80:
                i10 = 17090;
                break;
            case 81:
                i10 = 17073;
                break;
            default:
                i10 = 17499;
                break;
        }
        if (i10 != 17499) {
            return new Status(i10, str2);
        }
        if (str2 == null) {
            return new Status(i10, str);
        }
        return new Status(i10, str + ":" + str2);
    }

    @NonNull
    public static Status zza(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(FirebaseError.ERROR_INTERNAL_ERROR);
        }
        String[] strArrSplit = str.split(":", 2);
        strArrSplit[0] = strArrSplit[0].trim();
        if (strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            strArrSplit[1] = str2.trim();
        }
        List listAsList = Arrays.asList(strArrSplit);
        if (listAsList.size() > 1) {
            return zza((String) listAsList.get(0), (String) listAsList.get(1));
        }
        return zza((String) listAsList.get(0), null);
    }
}
