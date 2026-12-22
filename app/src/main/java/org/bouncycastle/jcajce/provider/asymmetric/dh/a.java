package org.bouncycastle.jcajce.provider.asymmetric.dh;

import eg.e;
import java.math.BigInteger;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static String a(BigInteger bigInteger, e eVar) {
        return new g(org.bouncycastle.util.a.concatenate(bigInteger.toByteArray(), eVar.getP().toByteArray(), eVar.getG().toByteArray())).toString();
    }

    public static String b(String str, BigInteger bigInteger, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strLineSeparator = Strings.lineSeparator();
        BigInteger bigIntegerModPow = eVar.getG().modPow(bigInteger, eVar.getP());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(a(bigIntegerModPow, eVar));
        stringBuffer.append("]");
        stringBuffer.append(strLineSeparator);
        stringBuffer.append("              Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strLineSeparator);
        return stringBuffer.toString();
    }

    public static String c(String str, BigInteger bigInteger, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strLineSeparator = Strings.lineSeparator();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(a(bigInteger, eVar));
        stringBuffer.append("]");
        stringBuffer.append(strLineSeparator);
        stringBuffer.append("             Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(strLineSeparator);
        return stringBuffer.toString();
    }
}
