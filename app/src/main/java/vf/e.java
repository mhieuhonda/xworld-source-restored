package vf;

import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    boolean areEqual(c cVar, c cVar2);

    u attrNameToOID(String str);

    int calculateHashCode(c cVar);

    b[] fromString(String str);

    String[] oidToAttrNames(u uVar);

    String oidToDisplayName(u uVar);

    f stringToValue(u uVar, String str);

    String toString(c cVar);
}
