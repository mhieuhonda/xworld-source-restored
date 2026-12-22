package org.bouncycastle.pqc.crypto.xmss;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map f36167a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f36168b = new HashMap();

    static {
        Map map = f36167a;
        org.bouncycastle.asn1.u uVar = of.b.id_sha256;
        map.put(n.SHA_256, uVar);
        Map map2 = f36167a;
        org.bouncycastle.asn1.u uVar2 = of.b.id_sha512;
        map2.put(n.SHA_512, uVar2);
        Map map3 = f36167a;
        org.bouncycastle.asn1.u uVar3 = of.b.id_shake128;
        map3.put(n.SHAKE128, uVar3);
        Map map4 = f36167a;
        org.bouncycastle.asn1.u uVar4 = of.b.id_shake256;
        map4.put(n.SHAKE256, uVar4);
        f36168b.put(uVar, n.SHA_256);
        f36168b.put(uVar2, n.SHA_512);
        f36168b.put(uVar3, n.SHAKE128);
        f36168b.put(uVar4, n.SHAKE256);
    }

    public static org.bouncycastle.crypto.o a(org.bouncycastle.asn1.u uVar) {
        if (uVar.equals((org.bouncycastle.asn1.y) of.b.id_sha256)) {
            return new org.bouncycastle.crypto.digests.h();
        }
        if (uVar.equals((org.bouncycastle.asn1.y) of.b.id_sha512)) {
            return new org.bouncycastle.crypto.digests.k();
        }
        if (uVar.equals((org.bouncycastle.asn1.y) of.b.id_shake128)) {
            return new org.bouncycastle.crypto.digests.m(128);
        }
        if (uVar.equals((org.bouncycastle.asn1.y) of.b.id_shake256)) {
            return new org.bouncycastle.crypto.digests.m(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + uVar);
    }

    public static String b(org.bouncycastle.asn1.u uVar) {
        String str = (String) f36168b.get(uVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + uVar);
    }

    public static org.bouncycastle.asn1.u c(String str) {
        org.bouncycastle.asn1.u uVar = (org.bouncycastle.asn1.u) f36167a.get(str);
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }
}
