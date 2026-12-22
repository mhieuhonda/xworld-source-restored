package org.spongycastle.asn1.x500.style;

import bl.g0;
import com.facebook.appevents.UserDataStore;
import java.util.Hashtable;
import org.spongycastle.asn1.c1;
import org.spongycastle.asn1.f;
import org.spongycastle.asn1.i;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.w0;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a {
    public static final n BUSINESS_CATEGORY;
    public static final n C;
    public static final n CN;
    public static final n COUNTRY_OF_CITIZENSHIP;
    public static final n COUNTRY_OF_RESIDENCE;
    public static final n DATE_OF_BIRTH;
    public static final n DC;
    public static final n DMD_NAME;
    public static final n DN_QUALIFIER;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final n f36672E;
    public static final n EmailAddress;
    public static final n GENDER;
    public static final n GENERATION;
    public static final n GIVENNAME;
    public static final n INITIALS;
    public static final al.e INSTANCE;
    public static final n L;
    public static final n NAME;
    public static final n NAME_AT_BIRTH;
    public static final n O;
    public static final n ORGANIZATION_IDENTIFIER;
    public static final n OU;
    public static final n PLACE_OF_BIRTH;
    public static final n POSTAL_ADDRESS;
    public static final n POSTAL_CODE;
    public static final n PSEUDONYM;
    public static final n SERIALNUMBER;
    public static final n SN;
    public static final n ST;
    public static final n STREET;
    public static final n SURNAME;
    public static final n T;
    public static final n TELEPHONE_NUMBER;
    public static final n UID;
    public static final n UNIQUE_IDENTIFIER;
    public static final n UnstructuredAddress;
    public static final n UnstructuredName;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f36673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f36674b;
    protected final Hashtable defaultSymbols = a.copyHashTable(f36673a);
    protected final Hashtable defaultLookUp = a.copyHashTable(f36674b);

    static {
        n nVarIntern = new n("2.5.4.6").intern();
        C = nVarIntern;
        n nVarIntern2 = new n("2.5.4.10").intern();
        O = nVarIntern2;
        n nVarIntern3 = new n("2.5.4.11").intern();
        OU = nVarIntern3;
        n nVarIntern4 = new n("2.5.4.12").intern();
        T = nVarIntern4;
        n nVarIntern5 = new n("2.5.4.3").intern();
        CN = nVarIntern5;
        n nVarIntern6 = new n("2.5.4.5").intern();
        SN = nVarIntern6;
        n nVarIntern7 = new n("2.5.4.9").intern();
        STREET = nVarIntern7;
        SERIALNUMBER = nVarIntern6;
        n nVarIntern8 = new n("2.5.4.7").intern();
        L = nVarIntern8;
        n nVarIntern9 = new n("2.5.4.8").intern();
        ST = nVarIntern9;
        n nVarIntern10 = new n("2.5.4.4").intern();
        SURNAME = nVarIntern10;
        n nVarIntern11 = new n("2.5.4.42").intern();
        GIVENNAME = nVarIntern11;
        n nVarIntern12 = new n("2.5.4.43").intern();
        INITIALS = nVarIntern12;
        n nVarIntern13 = new n("2.5.4.44").intern();
        GENERATION = nVarIntern13;
        n nVarIntern14 = new n("2.5.4.45").intern();
        UNIQUE_IDENTIFIER = nVarIntern14;
        n nVarIntern15 = new n("2.5.4.15").intern();
        BUSINESS_CATEGORY = nVarIntern15;
        n nVarIntern16 = new n("2.5.4.17").intern();
        POSTAL_CODE = nVarIntern16;
        n nVarIntern17 = new n("2.5.4.46").intern();
        DN_QUALIFIER = nVarIntern17;
        n nVarIntern18 = new n("2.5.4.65").intern();
        PSEUDONYM = nVarIntern18;
        n nVarIntern19 = new n("1.3.6.1.5.5.7.9.1").intern();
        DATE_OF_BIRTH = nVarIntern19;
        n nVarIntern20 = new n("1.3.6.1.5.5.7.9.2").intern();
        PLACE_OF_BIRTH = nVarIntern20;
        n nVarIntern21 = new n("1.3.6.1.5.5.7.9.3").intern();
        GENDER = nVarIntern21;
        n nVarIntern22 = new n("1.3.6.1.5.5.7.9.4").intern();
        COUNTRY_OF_CITIZENSHIP = nVarIntern22;
        n nVarIntern23 = new n("1.3.6.1.5.5.7.9.5").intern();
        COUNTRY_OF_RESIDENCE = nVarIntern23;
        n nVarIntern24 = new n("1.3.36.8.3.14").intern();
        NAME_AT_BIRTH = nVarIntern24;
        n nVarIntern25 = new n("2.5.4.16").intern();
        POSTAL_ADDRESS = nVarIntern25;
        DMD_NAME = new n("2.5.4.54").intern();
        n nVar = g0.id_at_telephoneNumber;
        TELEPHONE_NUMBER = nVar;
        n nVar2 = g0.id_at_name;
        NAME = nVar2;
        n nVar3 = g0.id_at_organizationIdentifier;
        ORGANIZATION_IDENTIFIER = nVar3;
        n nVar4 = uk.c.pkcs_9_at_emailAddress;
        EmailAddress = nVar4;
        n nVar5 = uk.c.pkcs_9_at_unstructuredName;
        UnstructuredName = nVar5;
        n nVar6 = uk.c.pkcs_9_at_unstructuredAddress;
        UnstructuredAddress = nVar6;
        f36672E = nVar4;
        n nVar7 = new n("0.9.2342.19200300.100.1.25");
        DC = nVar7;
        n nVar8 = new n("0.9.2342.19200300.100.1.1");
        UID = nVar8;
        Hashtable hashtable = new Hashtable();
        f36673a = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f36674b = hashtable2;
        hashtable.put(nVarIntern, "C");
        hashtable.put(nVarIntern2, "O");
        hashtable.put(nVarIntern4, o5.a.GPS_DIRECTION_TRUE);
        hashtable.put(nVarIntern3, "OU");
        hashtable.put(nVarIntern5, "CN");
        hashtable.put(nVarIntern8, "L");
        hashtable.put(nVarIntern9, "ST");
        hashtable.put(nVarIntern6, "SERIALNUMBER");
        hashtable.put(nVar4, o5.a.LONGITUDE_EAST);
        hashtable.put(nVar7, "DC");
        hashtable.put(nVar8, "UID");
        hashtable.put(nVarIntern7, "STREET");
        hashtable.put(nVarIntern10, "SURNAME");
        hashtable.put(nVarIntern11, "GIVENNAME");
        hashtable.put(nVarIntern12, "INITIALS");
        hashtable.put(nVarIntern13, "GENERATION");
        hashtable.put(nVar6, "unstructuredAddress");
        hashtable.put(nVar5, "unstructuredName");
        hashtable.put(nVarIntern14, "UniqueIdentifier");
        hashtable.put(nVarIntern17, "DN");
        hashtable.put(nVarIntern18, "Pseudonym");
        hashtable.put(nVarIntern25, "PostalAddress");
        hashtable.put(nVarIntern24, "NameAtBirth");
        hashtable.put(nVarIntern22, "CountryOfCitizenship");
        hashtable.put(nVarIntern23, "CountryOfResidence");
        hashtable.put(nVarIntern21, "Gender");
        hashtable.put(nVarIntern20, "PlaceOfBirth");
        hashtable.put(nVarIntern19, "DateOfBirth");
        hashtable.put(nVarIntern16, "PostalCode");
        hashtable.put(nVarIntern15, "BusinessCategory");
        hashtable.put(nVar, "TelephoneNumber");
        hashtable.put(nVar2, "Name");
        hashtable.put(nVar3, "organizationIdentifier");
        hashtable2.put("c", nVarIntern);
        hashtable2.put("o", nVarIntern2);
        hashtable2.put("t", nVarIntern4);
        hashtable2.put("ou", nVarIntern3);
        hashtable2.put("cn", nVarIntern5);
        hashtable2.put("l", nVarIntern8);
        hashtable2.put(UserDataStore.STATE, nVarIntern9);
        hashtable2.put("sn", nVarIntern6);
        hashtable2.put("serialnumber", nVarIntern6);
        hashtable2.put("street", nVarIntern7);
        hashtable2.put("emailaddress", nVar4);
        hashtable2.put("dc", nVar7);
        hashtable2.put("e", nVar4);
        hashtable2.put("uid", nVar8);
        hashtable2.put("surname", nVarIntern10);
        hashtable2.put("givenname", nVarIntern11);
        hashtable2.put("initials", nVarIntern12);
        hashtable2.put("generation", nVarIntern13);
        hashtable2.put("unstructuredaddress", nVar6);
        hashtable2.put("unstructuredname", nVar5);
        hashtable2.put("uniqueidentifier", nVarIntern14);
        hashtable2.put("dn", nVarIntern17);
        hashtable2.put("pseudonym", nVarIntern18);
        hashtable2.put("postaladdress", nVarIntern25);
        hashtable2.put("nameofbirth", nVarIntern24);
        hashtable2.put("countryofcitizenship", nVarIntern22);
        hashtable2.put("countryofresidence", nVarIntern23);
        hashtable2.put("gender", nVarIntern21);
        hashtable2.put("placeofbirth", nVarIntern20);
        hashtable2.put("dateofbirth", nVarIntern19);
        hashtable2.put("postalcode", nVarIntern16);
        hashtable2.put("businesscategory", nVarIntern15);
        hashtable2.put("telephonenumber", nVar);
        hashtable2.put("name", nVar2);
        hashtable2.put("organizationidentifier", nVar3);
        INSTANCE = new b();
    }

    @Override // org.spongycastle.asn1.x500.style.a, al.e
    public n attrNameToOID(String str) {
        return c.decodeAttrName(str, this.defaultLookUp);
    }

    @Override // org.spongycastle.asn1.x500.style.a
    public f encodeStringValue(n nVar, String str) {
        return (nVar.equals(EmailAddress) || nVar.equals(DC)) ? new w0(str) : nVar.equals(DATE_OF_BIRTH) ? new i(str) : (nVar.equals(C) || nVar.equals(SN) || nVar.equals(DN_QUALIFIER) || nVar.equals(TELEPHONE_NUMBER)) ? new c1(str) : super.encodeStringValue(nVar, str);
    }

    @Override // org.spongycastle.asn1.x500.style.a, al.e
    public al.b[] fromString(String str) {
        return c.rDNsFromString(str, this);
    }

    @Override // org.spongycastle.asn1.x500.style.a, al.e
    public String[] oidToAttrNames(n nVar) {
        return c.findAttrNamesForOID(nVar, this.defaultLookUp);
    }

    @Override // org.spongycastle.asn1.x500.style.a, al.e
    public String oidToDisplayName(n nVar) {
        return (String) f36673a.get(nVar);
    }

    @Override // org.spongycastle.asn1.x500.style.a, al.e
    public String toString(al.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        for (al.b bVar : cVar.getRDNs()) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(kotlinx.serialization.json.internal.b.COMMA);
            }
            c.appendRDN(stringBuffer, bVar, this.defaultSymbols);
        }
        return stringBuffer.toString();
    }
}
