package org.apache.http.message;

import org.apache.http.t;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class e implements m {

    @Deprecated
    public static final e DEFAULT = new e();
    public static final e INSTANCE = new e();
    public static final String SEPARATORS = " ;,:@()<>\\\"/[]?={}\t";
    public static final String UNSAFE_CHARS = "\"\\";

    public static String formatElements(org.apache.http.e[] eVarArr, boolean z10, m mVar) {
        if (mVar == null) {
            mVar = INSTANCE;
        }
        return mVar.formatElements(null, eVarArr, z10).toString();
    }

    public static String formatHeaderElement(org.apache.http.e eVar, boolean z10, m mVar) {
        if (mVar == null) {
            mVar = INSTANCE;
        }
        return mVar.formatHeaderElement(null, eVar, z10).toString();
    }

    public static String formatNameValuePair(t tVar, boolean z10, m mVar) {
        if (mVar == null) {
            mVar = INSTANCE;
        }
        return mVar.formatNameValuePair(null, tVar, z10).toString();
    }

    public static String formatParameters(t[] tVarArr, boolean z10, m mVar) {
        if (mVar == null) {
            mVar = INSTANCE;
        }
        return mVar.formatParameters(null, tVarArr, z10).toString();
    }

    public void doFormatValue(CharArrayBuffer charArrayBuffer, String str, boolean z10) {
        if (!z10) {
            for (int i10 = 0; i10 < str.length() && !z10; i10++) {
                z10 = isSeparator(str.charAt(i10));
            }
        }
        if (z10) {
            charArrayBuffer.append('\"');
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (isUnsafe(cCharAt)) {
                charArrayBuffer.append('\\');
            }
            charArrayBuffer.append(cCharAt);
        }
        if (z10) {
            charArrayBuffer.append('\"');
        }
    }

    public int estimateElementsLen(org.apache.http.e[] eVarArr) {
        if (eVarArr == null || eVarArr.length < 1) {
            return 0;
        }
        int length = (eVarArr.length - 1) * 2;
        for (org.apache.http.e eVar : eVarArr) {
            length += estimateHeaderElementLen(eVar);
        }
        return length;
    }

    public int estimateHeaderElementLen(org.apache.http.e eVar) {
        if (eVar == null) {
            return 0;
        }
        int length = eVar.getName().length();
        String value = eVar.getValue();
        if (value != null) {
            length += value.length() + 3;
        }
        int parameterCount = eVar.getParameterCount();
        if (parameterCount > 0) {
            for (int i10 = 0; i10 < parameterCount; i10++) {
                length += estimateNameValuePairLen(eVar.getParameter(i10)) + 2;
            }
        }
        return length;
    }

    public int estimateNameValuePairLen(t tVar) {
        if (tVar == null) {
            return 0;
        }
        int length = tVar.getName().length();
        String value = tVar.getValue();
        return value != null ? length + value.length() + 3 : length;
    }

    public int estimateParametersLen(t[] tVarArr) {
        if (tVarArr == null || tVarArr.length < 1) {
            return 0;
        }
        int length = (tVarArr.length - 1) * 2;
        for (t tVar : tVarArr) {
            length += estimateNameValuePairLen(tVar);
        }
        return length;
    }

    public boolean isSeparator(char c10) {
        return SEPARATORS.indexOf(c10) >= 0;
    }

    public boolean isUnsafe(char c10) {
        return UNSAFE_CHARS.indexOf(c10) >= 0;
    }

    @Override // org.apache.http.message.m
    public CharArrayBuffer formatElements(CharArrayBuffer charArrayBuffer, org.apache.http.e[] eVarArr, boolean z10) {
        jf.a.notNull(eVarArr, "Header element array");
        int iEstimateElementsLen = estimateElementsLen(eVarArr);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(iEstimateElementsLen);
        } else {
            charArrayBuffer.ensureCapacity(iEstimateElementsLen);
        }
        for (int i10 = 0; i10 < eVarArr.length; i10++) {
            if (i10 > 0) {
                charArrayBuffer.append(", ");
            }
            formatHeaderElement(charArrayBuffer, eVarArr[i10], z10);
        }
        return charArrayBuffer;
    }

    @Override // org.apache.http.message.m
    public CharArrayBuffer formatHeaderElement(CharArrayBuffer charArrayBuffer, org.apache.http.e eVar, boolean z10) {
        jf.a.notNull(eVar, "Header element");
        int iEstimateHeaderElementLen = estimateHeaderElementLen(eVar);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(iEstimateHeaderElementLen);
        } else {
            charArrayBuffer.ensureCapacity(iEstimateHeaderElementLen);
        }
        charArrayBuffer.append(eVar.getName());
        String value = eVar.getValue();
        if (value != null) {
            charArrayBuffer.append('=');
            doFormatValue(charArrayBuffer, value, z10);
        }
        int parameterCount = eVar.getParameterCount();
        if (parameterCount > 0) {
            for (int i10 = 0; i10 < parameterCount; i10++) {
                charArrayBuffer.append("; ");
                formatNameValuePair(charArrayBuffer, eVar.getParameter(i10), z10);
            }
        }
        return charArrayBuffer;
    }

    @Override // org.apache.http.message.m
    public CharArrayBuffer formatNameValuePair(CharArrayBuffer charArrayBuffer, t tVar, boolean z10) {
        jf.a.notNull(tVar, "Name / value pair");
        int iEstimateNameValuePairLen = estimateNameValuePairLen(tVar);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(iEstimateNameValuePairLen);
        } else {
            charArrayBuffer.ensureCapacity(iEstimateNameValuePairLen);
        }
        charArrayBuffer.append(tVar.getName());
        String value = tVar.getValue();
        if (value != null) {
            charArrayBuffer.append('=');
            doFormatValue(charArrayBuffer, value, z10);
        }
        return charArrayBuffer;
    }

    @Override // org.apache.http.message.m
    public CharArrayBuffer formatParameters(CharArrayBuffer charArrayBuffer, t[] tVarArr, boolean z10) {
        jf.a.notNull(tVarArr, "Header parameter array");
        int iEstimateParametersLen = estimateParametersLen(tVarArr);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(iEstimateParametersLen);
        } else {
            charArrayBuffer.ensureCapacity(iEstimateParametersLen);
        }
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (i10 > 0) {
                charArrayBuffer.append("; ");
            }
            formatNameValuePair(charArrayBuffer, tVarArr[i10], z10);
        }
        return charArrayBuffer;
    }
}
