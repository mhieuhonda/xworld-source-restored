package org.bouncycastle.asn1.x500.style;

import com.facebook.appevents.UserDataStore;
import com.facebook.share.internal.ShareConstants;
import java.util.Hashtable;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.v1;
import org.bouncycastle.asn1.y;
import wf.n0;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {
    public static final u BUSINESS_CATEGORY;
    public static final u C;
    public static final u CN;
    public static final u COUNTRY_OF_CITIZENSHIP;
    public static final u COUNTRY_OF_RESIDENCE;
    public static final u DATE_OF_BIRTH;
    public static final u DC;
    public static final u DESCRIPTION;
    public static final u DMD_NAME;
    public static final u DN_QUALIFIER;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final u f35100E;
    public static final u EmailAddress;
    public static final u GENDER;
    public static final u GENERATION;
    public static final u GIVENNAME;
    public static final u INITIALS;
    public static final vf.e INSTANCE;
    public static final u JURISDICTION_C;
    public static final u JURISDICTION_L;
    public static final u JURISDICTION_ST;
    public static final u L;
    public static final u NAME;
    public static final u NAME_AT_BIRTH;
    public static final u O;
    public static final u ORGANIZATION_IDENTIFIER;
    public static final u OU;
    public static final u PLACE_OF_BIRTH;
    public static final u POSTAL_ADDRESS;
    public static final u POSTAL_CODE;
    public static final u PSEUDONYM;
    public static final u ROLE;
    public static final u SERIALNUMBER;
    public static final u SN;
    public static final u ST;
    public static final u STREET;
    public static final u SURNAME;
    public static final u T;
    public static final u TELEPHONE_NUMBER;
    public static final u UID;
    public static final u UNIQUE_IDENTIFIER;
    public static final u UnstructuredAddress;
    public static final u UnstructuredName;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f35101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f35102b;
    protected final Hashtable defaultSymbols = a.copyHashTable(f35101a);
    protected final Hashtable defaultLookUp = a.copyHashTable(f35102b);

    static {
        u uVarIntern = new u("2.5.4.6").intern();
        C = uVarIntern;
        u uVarIntern2 = new u("2.5.4.10").intern();
        O = uVarIntern2;
        u uVarIntern3 = new u("2.5.4.11").intern();
        OU = uVarIntern3;
        u uVarIntern4 = new u("2.5.4.12").intern();
        T = uVarIntern4;
        u uVarIntern5 = new u("2.5.4.3").intern();
        CN = uVarIntern5;
        SN = new u("2.5.4.5").intern();
        u uVarIntern6 = new u("2.5.4.9").intern();
        STREET = uVarIntern6;
        u uVarIntern7 = new u("2.5.4.5").intern();
        SERIALNUMBER = uVarIntern7;
        u uVarIntern8 = new u("2.5.4.7").intern();
        L = uVarIntern8;
        u uVarIntern9 = new u("2.5.4.8").intern();
        ST = uVarIntern9;
        u uVarIntern10 = new u("2.5.4.4").intern();
        SURNAME = uVarIntern10;
        u uVarIntern11 = new u("2.5.4.42").intern();
        GIVENNAME = uVarIntern11;
        u uVarIntern12 = new u("2.5.4.43").intern();
        INITIALS = uVarIntern12;
        u uVarIntern13 = new u("2.5.4.44").intern();
        GENERATION = uVarIntern13;
        u uVarIntern14 = new u("2.5.4.45").intern();
        UNIQUE_IDENTIFIER = uVarIntern14;
        u uVarIntern15 = new u("2.5.4.13").intern();
        DESCRIPTION = uVarIntern15;
        u uVarIntern16 = new u("2.5.4.15").intern();
        BUSINESS_CATEGORY = uVarIntern16;
        u uVarIntern17 = new u("2.5.4.17").intern();
        POSTAL_CODE = uVarIntern17;
        u uVarIntern18 = new u("2.5.4.46").intern();
        DN_QUALIFIER = uVarIntern18;
        u uVarIntern19 = new u("2.5.4.65").intern();
        PSEUDONYM = uVarIntern19;
        u uVarIntern20 = new u("2.5.4.72").intern();
        ROLE = uVarIntern20;
        u uVarIntern21 = new u("1.3.6.1.5.5.7.9.1").intern();
        DATE_OF_BIRTH = uVarIntern21;
        u uVarIntern22 = new u("1.3.6.1.5.5.7.9.2").intern();
        PLACE_OF_BIRTH = uVarIntern22;
        u uVarIntern23 = new u("1.3.6.1.5.5.7.9.3").intern();
        GENDER = uVarIntern23;
        u uVarIntern24 = new u("1.3.6.1.5.5.7.9.4").intern();
        COUNTRY_OF_CITIZENSHIP = uVarIntern24;
        u uVarIntern25 = new u("1.3.6.1.5.5.7.9.5").intern();
        COUNTRY_OF_RESIDENCE = uVarIntern25;
        u uVarIntern26 = new u("1.3.36.8.3.14").intern();
        NAME_AT_BIRTH = uVarIntern26;
        u uVarIntern27 = new u("2.5.4.16").intern();
        POSTAL_ADDRESS = uVarIntern27;
        DMD_NAME = new u("2.5.4.54").intern();
        u uVar = n0.id_at_telephoneNumber;
        TELEPHONE_NUMBER = uVar;
        u uVar2 = n0.id_at_name;
        NAME = uVar2;
        u uVar3 = n0.id_at_organizationIdentifier;
        ORGANIZATION_IDENTIFIER = uVar3;
        u uVar4 = qf.c.pkcs_9_at_emailAddress;
        EmailAddress = uVar4;
        u uVar5 = qf.c.pkcs_9_at_unstructuredName;
        UnstructuredName = uVar5;
        u uVar6 = qf.c.pkcs_9_at_unstructuredAddress;
        UnstructuredAddress = uVar6;
        f35100E = uVar4;
        u uVar7 = new u("0.9.2342.19200300.100.1.25");
        DC = uVar7;
        u uVar8 = new u("0.9.2342.19200300.100.1.1");
        UID = uVar8;
        u uVar9 = new u("1.3.6.1.4.1.311.60.2.1.3");
        JURISDICTION_C = uVar9;
        u uVar10 = new u("1.3.6.1.4.1.311.60.2.1.2");
        JURISDICTION_ST = uVar10;
        u uVar11 = new u("1.3.6.1.4.1.311.60.2.1.1");
        JURISDICTION_L = uVar11;
        Hashtable hashtable = new Hashtable();
        f35101a = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f35102b = hashtable2;
        hashtable.put(uVarIntern, "C");
        hashtable.put(uVarIntern2, "O");
        hashtable.put(uVarIntern4, o5.a.GPS_DIRECTION_TRUE);
        hashtable.put(uVarIntern3, "OU");
        hashtable.put(uVarIntern5, "CN");
        hashtable.put(uVarIntern8, "L");
        hashtable.put(uVarIntern9, "ST");
        hashtable.put(uVarIntern7, "SERIALNUMBER");
        hashtable.put(uVar4, o5.a.LONGITUDE_EAST);
        hashtable.put(uVar7, "DC");
        hashtable.put(uVar8, "UID");
        hashtable.put(uVarIntern6, "STREET");
        hashtable.put(uVarIntern10, "SURNAME");
        hashtable.put(uVarIntern11, "GIVENNAME");
        hashtable.put(uVarIntern12, "INITIALS");
        hashtable.put(uVarIntern13, "GENERATION");
        hashtable.put(uVarIntern15, ShareConstants.DESCRIPTION);
        hashtable.put(uVarIntern20, "ROLE");
        hashtable.put(uVar6, "unstructuredAddress");
        hashtable.put(uVar5, "unstructuredName");
        hashtable.put(uVarIntern14, "UniqueIdentifier");
        hashtable.put(uVarIntern18, "DN");
        hashtable.put(uVarIntern19, "Pseudonym");
        hashtable.put(uVarIntern27, "PostalAddress");
        hashtable.put(uVarIntern26, "NameAtBirth");
        hashtable.put(uVarIntern24, "CountryOfCitizenship");
        hashtable.put(uVarIntern25, "CountryOfResidence");
        hashtable.put(uVarIntern23, "Gender");
        hashtable.put(uVarIntern22, "PlaceOfBirth");
        hashtable.put(uVarIntern21, "DateOfBirth");
        hashtable.put(uVarIntern17, "PostalCode");
        hashtable.put(uVarIntern16, "BusinessCategory");
        hashtable.put(uVar, "TelephoneNumber");
        hashtable.put(uVar2, "Name");
        hashtable.put(uVar3, "organizationIdentifier");
        hashtable.put(uVar9, "jurisdictionCountry");
        hashtable.put(uVar10, "jurisdictionState");
        hashtable.put(uVar11, "jurisdictionLocality");
        hashtable2.put("c", uVarIntern);
        hashtable2.put("o", uVarIntern2);
        hashtable2.put("t", uVarIntern4);
        hashtable2.put("ou", uVarIntern3);
        hashtable2.put("cn", uVarIntern5);
        hashtable2.put("l", uVarIntern8);
        hashtable2.put(UserDataStore.STATE, uVarIntern9);
        hashtable2.put("sn", uVarIntern10);
        hashtable2.put("serialnumber", uVarIntern7);
        hashtable2.put("street", uVarIntern6);
        hashtable2.put("emailaddress", uVar4);
        hashtable2.put("dc", uVar7);
        hashtable2.put("e", uVar4);
        hashtable2.put("uid", uVar8);
        hashtable2.put("surname", uVarIntern10);
        hashtable2.put("givenname", uVarIntern11);
        hashtable2.put("initials", uVarIntern12);
        hashtable2.put("generation", uVarIntern13);
        hashtable2.put("description", uVarIntern15);
        hashtable2.put("role", uVarIntern20);
        hashtable2.put("unstructuredaddress", uVar6);
        hashtable2.put("unstructuredname", uVar5);
        hashtable2.put("uniqueidentifier", uVarIntern14);
        hashtable2.put("dn", uVarIntern18);
        hashtable2.put("pseudonym", uVarIntern19);
        hashtable2.put("postaladdress", uVarIntern27);
        hashtable2.put("nameatbirth", uVarIntern26);
        hashtable2.put("countryofcitizenship", uVarIntern24);
        hashtable2.put("countryofresidence", uVarIntern25);
        hashtable2.put("gender", uVarIntern23);
        hashtable2.put("placeofbirth", uVarIntern22);
        hashtable2.put("dateofbirth", uVarIntern21);
        hashtable2.put("postalcode", uVarIntern17);
        hashtable2.put("businesscategory", uVarIntern16);
        hashtable2.put("telephonenumber", uVar);
        hashtable2.put("name", uVar2);
        hashtable2.put("organizationidentifier", uVar3);
        hashtable2.put("jurisdictionCountry", uVar9);
        hashtable2.put("jurisdictionState", uVar10);
        hashtable2.put("jurisdictionLocality", uVar11);
        INSTANCE = new c();
    }

    @Override // org.bouncycastle.asn1.x500.style.a, vf.e
    public u attrNameToOID(String str) {
        return d.decodeAttrName(str, this.defaultLookUp);
    }

    @Override // org.bouncycastle.asn1.x500.style.a
    public org.bouncycastle.asn1.f encodeStringValue(u uVar, String str) {
        return (uVar.equals((y) EmailAddress) || uVar.equals((y) DC)) ? new p1(str) : uVar.equals((y) DATE_OF_BIRTH) ? new l(str) : (uVar.equals((y) C) || uVar.equals((y) SERIALNUMBER) || uVar.equals((y) DN_QUALIFIER) || uVar.equals((y) TELEPHONE_NUMBER) || uVar.equals((y) JURISDICTION_C)) ? new v1(str) : super.encodeStringValue(uVar, str);
    }

    @Override // org.bouncycastle.asn1.x500.style.a, vf.e
    public vf.b[] fromString(String str) {
        return d.rDNsFromString(str, this);
    }

    @Override // org.bouncycastle.asn1.x500.style.a, vf.e
    public String[] oidToAttrNames(u uVar) {
        return d.findAttrNamesForOID(uVar, this.defaultLookUp);
    }

    @Override // org.bouncycastle.asn1.x500.style.a, vf.e
    public String oidToDisplayName(u uVar) {
        return (String) this.defaultSymbols.get(uVar);
    }

    @Override // org.bouncycastle.asn1.x500.style.a, vf.e
    public String toString(vf.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        for (vf.b bVar : cVar.getRDNs()) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(kotlinx.serialization.json.internal.b.COMMA);
            }
            d.appendRDN(stringBuffer, bVar, this.defaultSymbols);
        }
        return stringBuffer.toString();
    }
}
