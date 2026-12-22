package org.bouncycastle.jcajce.provider.asymmetric.gost;

import eg.f0;
import java.math.BigInteger;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static String a(BigInteger bigInteger, f0 f0Var) {
        return new g(org.bouncycastle.util.a.concatenate(bigInteger.toByteArray(), f0Var.getP().toByteArray(), f0Var.getA().toByteArray())).toString();
    }

    public static String b(String str, BigInteger bigInteger, f0 f0Var) {
        StringBuffer stringBuffer = new StringBuffer();
        String strLineSeparator = Strings.lineSeparator();
        BigInteger bigIntegerModPow = f0Var.getA().modPow(bigInteger, f0Var.getP());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(a(bigIntegerModPow, f0Var));
        stringBuffer.append("]");
        stringBuffer.append(strLineSeparator);
        stringBuffer.append("                  Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strLineSeparator);
        return stringBuffer.toString();
    }

    public static String c(String str, BigInteger bigInteger, f0 f0Var) {
        StringBuffer stringBuffer = new StringBuffer();
        String strLineSeparator = Strings.lineSeparator();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(a(bigInteger, f0Var));
        stringBuffer.append("]");
        stringBuffer.append(strLineSeparator);
        stringBuffer.append("                 Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(strLineSeparator);
        return stringBuffer.toString();
    }
}
