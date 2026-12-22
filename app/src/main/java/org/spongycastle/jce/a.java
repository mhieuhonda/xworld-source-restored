package org.spongycastle.jce;

import il.m;
import java.util.Enumeration;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static Enumeration getNames() {
        return kk.b.getNames();
    }

    public static sl.b getParameterSpec(String str) {
        m byName = kk.b.getByName(str);
        if (byName == null) {
            try {
                byName = kk.b.getByOID(new n(str));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (byName == null) {
            return null;
        }
        return new sl.b(str, byName.getCurve(), byName.getG(), byName.getN(), byName.getH(), byName.getSeed());
    }
}
