package org.bouncycastle.asn1.x500.style;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.b2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements vf.e {
    public static Hashtable copyHashTable(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    public final int a(org.bouncycastle.asn1.f fVar) {
        return d.canonicalString(fVar).hashCode();
    }

    @Override // vf.e
    public boolean areEqual(vf.c cVar, vf.c cVar2) {
        if (cVar.size() != cVar2.size()) {
            return false;
        }
        vf.b[] rDNs = cVar.getRDNs();
        vf.b[] rDNs2 = cVar2.getRDNs();
        boolean z10 = (rDNs[0].getFirst() == null || rDNs2[0].getFirst() == null) ? false : !r0.getType().equals((y) r1.getType());
        for (int i10 = 0; i10 != rDNs.length; i10++) {
            if (!b(z10, rDNs[i10], rDNs2)) {
                return false;
            }
        }
        return true;
    }

    @Override // vf.e
    public abstract /* synthetic */ u attrNameToOID(String str);

    public final boolean b(boolean z10, vf.b bVar, vf.b[] bVarArr) {
        if (z10) {
            for (int length = bVarArr.length - 1; length >= 0; length--) {
                vf.b bVar2 = bVarArr[length];
                if (bVar2 != null && rdnAreEqual(bVar, bVar2)) {
                    bVarArr[length] = null;
                    return true;
                }
            }
        } else {
            for (int i10 = 0; i10 != bVarArr.length; i10++) {
                vf.b bVar3 = bVarArr[i10];
                if (bVar3 != null && rdnAreEqual(bVar, bVar3)) {
                    bVarArr[i10] = null;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vf.e
    public int calculateHashCode(vf.c cVar) {
        vf.b[] rDNs = cVar.getRDNs();
        int iHashCode = 0;
        for (int i10 = 0; i10 != rDNs.length; i10++) {
            if (rDNs[i10].isMultiValued()) {
                vf.a[] typesAndValues = rDNs[i10].getTypesAndValues();
                for (int i11 = 0; i11 != typesAndValues.length; i11++) {
                    iHashCode = (iHashCode ^ typesAndValues[i11].getType().hashCode()) ^ a(typesAndValues[i11].getValue());
                }
            } else {
                iHashCode = (iHashCode ^ rDNs[i10].getFirst().getType().hashCode()) ^ a(rDNs[i10].getFirst().getValue());
            }
        }
        return iHashCode;
    }

    public org.bouncycastle.asn1.f encodeStringValue(u uVar, String str) {
        return new b2(str);
    }

    @Override // vf.e
    public abstract /* synthetic */ vf.b[] fromString(String str);

    @Override // vf.e
    public abstract /* synthetic */ String[] oidToAttrNames(u uVar);

    @Override // vf.e
    public abstract /* synthetic */ String oidToDisplayName(u uVar);

    public boolean rdnAreEqual(vf.b bVar, vf.b bVar2) {
        return d.rDNAreEqual(bVar, bVar2);
    }

    @Override // vf.e
    public org.bouncycastle.asn1.f stringToValue(u uVar, String str) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return encodeStringValue(uVar, str);
        }
        try {
            return d.valueFromHexString(str, 1);
        } catch (IOException unused) {
            throw new ASN1ParsingException("can't recode value for oid " + uVar.getId());
        }
    }

    @Override // vf.e
    public abstract /* synthetic */ String toString(vf.c cVar);
}
