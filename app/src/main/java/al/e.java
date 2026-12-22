package al;

import org.spongycastle.asn1.f;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    boolean areEqual(c cVar, c cVar2);

    n attrNameToOID(String str);

    int calculateHashCode(c cVar);

    b[] fromString(String str);

    String[] oidToAttrNames(n nVar);

    String oidToDisplayName(n nVar);

    f stringToValue(n nVar, String str);

    String toString(c cVar);
}
