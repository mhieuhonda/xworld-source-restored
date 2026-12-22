package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class AFb1kSDK {
    private byte[] AFInAppEventParameterName;
    public String AFInAppEventType;
    String AFKeystoreWrapper;
    public AFe1kSDK valueOf;
    public String values;

    public AFb1kSDK(String str, byte[] bArr, String str2, AFe1kSDK aFe1kSDK) {
        this.values = str;
        this.AFInAppEventParameterName = bArr;
        this.AFKeystoreWrapper = str2;
        this.valueOf = aFe1kSDK;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AFb1kSDK.class == obj.getClass()) {
            AFb1kSDK aFb1kSDK = (AFb1kSDK) obj;
            String str = this.AFKeystoreWrapper;
            if (str == null ? aFb1kSDK.AFKeystoreWrapper != null : !str.equals(aFb1kSDK.AFKeystoreWrapper)) {
                return false;
            }
            if (!Arrays.equals(this.AFInAppEventParameterName, aFb1kSDK.AFInAppEventParameterName)) {
                return false;
            }
            String str2 = this.values;
            if (str2 == null ? aFb1kSDK.values != null : !str2.equals(aFb1kSDK.values)) {
                return false;
            }
            String str3 = this.AFInAppEventType;
            if (str3 == null ? aFb1kSDK.AFInAppEventType != null : !str3.equals(aFb1kSDK.AFInAppEventType)) {
                return false;
            }
            if (this.valueOf == aFb1kSDK.valueOf) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.AFKeystoreWrapper;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + Arrays.hashCode(this.AFInAppEventParameterName)) * 31;
        String str2 = this.values;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.AFInAppEventType;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        AFe1kSDK aFe1kSDK = this.valueOf;
        return iHashCode3 + (aFe1kSDK != null ? aFe1kSDK.hashCode() : 0);
    }

    public final byte[] values() {
        return this.AFInAppEventParameterName;
    }

    public AFb1kSDK(char[] cArr) {
        Scanner scanner = new Scanner(new String(cArr));
        int i10 = 0;
        int i11 = 0;
        while (scanner.hasNextLine()) {
            String strNextLine = scanner.nextLine();
            if (strNextLine.startsWith("url=")) {
                this.values = strNextLine.substring(4).trim();
            } else if (strNextLine.startsWith("version=")) {
                this.AFKeystoreWrapper = strNextLine.substring(8).trim();
                Matcher matcher = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*))?$").matcher(this.AFKeystoreWrapper);
                if (matcher.matches()) {
                    i10 = Integer.parseInt(matcher.group(1));
                    i11 = Integer.parseInt(matcher.group(2));
                }
            } else if (strNextLine.startsWith("data=")) {
                String strTrim = strNextLine.substring(5).trim();
                this.AFInAppEventParameterName = (i10 > 4 || i11 >= 11) ? Base64.decode(strTrim, 2) : strTrim.getBytes(Charset.defaultCharset());
            } else if (strNextLine.startsWith("type=")) {
                String strTrim2 = strNextLine.substring(5).trim();
                try {
                    this.valueOf = AFe1kSDK.valueOf(strTrim2);
                } catch (Exception e10) {
                    AFLogger.afErrorLog("CACHE: Unknown task type: ".concat(String.valueOf(strTrim2)), e10);
                }
            }
        }
        scanner.close();
    }
}
