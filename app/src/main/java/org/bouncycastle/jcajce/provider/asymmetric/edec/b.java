package org.bouncycastle.jcajce.provider.asymmetric.edec;

import eg.v0;
import eg.x;
import eg.x0;
import eg.z;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.d;
import org.bouncycastle.util.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static String a(byte[] bArr) {
        return new g(bArr).toString();
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !b(bArr, bArr);
        }
        int i10 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        return i10 == 0;
    }

    public static String c(String str, String str2, eg.b bVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strLineSeparator = Strings.lineSeparator();
        byte[] encoded = bVar instanceof x0 ? ((x0) bVar).getEncoded() : bVar instanceof z ? ((z) bVar).getEncoded() : bVar instanceof v0 ? ((v0) bVar).getEncoded() : ((x) bVar).getEncoded();
        stringBuffer.append(str2);
        stringBuffer.append(" ");
        stringBuffer.append(str);
        stringBuffer.append(" [");
        stringBuffer.append(a(encoded));
        stringBuffer.append("]");
        stringBuffer.append(strLineSeparator);
        stringBuffer.append("    public data: ");
        stringBuffer.append(d.toHexString(encoded));
        stringBuffer.append(strLineSeparator);
        return stringBuffer.toString();
    }
}
