package com.alphawallet.app.util;

import android.content.Context;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.alphawallet.app.web3j.StructuredDataEncoder;
import com.alphawallet.token.entity.ProviderTypedData;
import he.f;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import um.j;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    public static CharSequence formatEIP721Message(StructuredDataEncoder structuredDataEncoder) {
        HashMap map = (HashMap) structuredDataEncoder.jsonMessageObject.getMessage();
        StyledStringBuilder styledStringBuilder = new StyledStringBuilder();
        for (String str : map.keySet()) {
            styledStringBuilder.startStyleGroup().append((CharSequence) str).append((CharSequence) ":").append((CharSequence) f.LINE_SEPARATOR_UNIX);
            styledStringBuilder.setStyle(new StyleSpan(1));
            Object obj = map.get(str);
            if (obj instanceof LinkedHashMap) {
                HashMap map2 = (HashMap) map.get(str);
                for (String str2 : map2.keySet()) {
                    String string = map2.get(str2).toString();
                    styledStringBuilder.startStyleGroup().append((CharSequence) " ").append((CharSequence) str2).append((CharSequence) ": ");
                    styledStringBuilder.setStyle(new StyleSpan(1));
                    styledStringBuilder.append((CharSequence) string).append((CharSequence) f.LINE_SEPARATOR_UNIX);
                }
            } else {
                styledStringBuilder.append((CharSequence) " ").append((CharSequence) obj.toString()).append((CharSequence) f.LINE_SEPARATOR_UNIX);
            }
        }
        styledStringBuilder.applyStyles();
        return styledStringBuilder;
    }

    public static CharSequence formatTypedMessage(ProviderTypedData[] providerTypedDataArr) {
        StyledStringBuilder styledStringBuilder = new StyledStringBuilder();
        int length = providerTypedDataArr.length;
        boolean z10 = true;
        int i10 = 0;
        while (i10 < length) {
            ProviderTypedData providerTypedData = providerTypedDataArr[i10];
            if (!z10) {
                styledStringBuilder.append((CharSequence) f.LINE_SEPARATOR_UNIX);
            }
            styledStringBuilder.startStyleGroup().append((CharSequence) providerTypedData.name).append((CharSequence) ":");
            styledStringBuilder.setStyle(new StyleSpan(1));
            styledStringBuilder.append((CharSequence) "\n  ").append((CharSequence) providerTypedData.value.toString());
            i10++;
            z10 = false;
        }
        styledStringBuilder.applyStyles();
        return styledStringBuilder;
    }

    public static String getDomainName(String str) {
        try {
            String host = new URI(str).getHost();
            return host.startsWith("www.") ? host.substring(4) : host;
        } catch (Exception unused) {
            return str != null ? str : "";
        }
    }

    public static String loadFile(Context context, int i10) {
        byte[] bArr = new byte[0];
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i10);
            bArr = new byte[inputStreamOpenRawResource.available()];
            if (inputStreamOpenRawResource.read(bArr) < 1) {
                throw new IOException("Nothing is read.");
            }
        } catch (Exception unused) {
        }
        try {
            return new String(bArr);
        } catch (Exception unused2) {
            return "";
        }
    }

    public static BigInteger stringToBigInteger(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigInteger.ZERO;
        }
        try {
            return j.containsHexPrefix(str) ? j.toBigInt(str) : new BigInteger(str);
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return BigInteger.ZERO;
        }
    }
}
