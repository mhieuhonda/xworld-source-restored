package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CompositeSignaturesConstants {
    public static final HashMap<u, CompositeName> ASN1IdentifierAlgorithmNameMap;
    public static final HashMap<u, CompositeName> ASN1IdentifierCompositeNameMap;
    public static final HashMap<CompositeName, u> compositeNameASN1IdentifierMap;
    public static final u[] supportedIdentifiers;

    public enum CompositeName {
        MLDSA44_RSA2048_PSS_SHA256("MLDSA44-RSA2048-PSS-SHA256"),
        MLDSA44_RSA2048_PKCS15_SHA256("MLDSA44-RSA2048-PKCS15-SHA256"),
        MLDSA44_Ed25519_SHA512("MLDSA44-Ed25519-SHA512"),
        MLDSA44_ECDSA_P256_SHA256("MLDSA44-ECDSA-P256-SHA256"),
        MLDSA44_ECDSA_brainpoolP256r1_SHA256("MLDSA44-ECDSA-brainpoolP256r1-SHA256"),
        MLDSA65_RSA3072_PSS_SHA512("MLDSA65-RSA3072-PSS-SHA512"),
        MLDSA65_RSA3072_PKCS15_SHA512("MLDSA65-RSA3072-PKCS15-SHA512"),
        MLDSA65_ECDSA_brainpoolP256r1_SHA512("MLDSA65-ECDSA-brainpoolP256r1-SHA512"),
        MLDSA65_ECDSA_P256_SHA512("MLDSA65-ECDSA-P256-SHA512"),
        MLDSA65_Ed25519_SHA512("MLDSA65-Ed25519-SHA512"),
        MLDSA87_ECDSA_P384_SHA512("MLDSA87-ECDSA-P384-SHA512"),
        MLDSA87_ECDSA_brainpoolP384r1_SHA512("MLDSA87-ECDSA-brainpoolP384r1-SHA512"),
        MLDSA87_Ed448_SHA512("MLDSA87-Ed448-SHA512"),
        Falcon512_ECDSA_P256_SHA256("Falcon512-ECDSA-P256-SHA256"),
        Falcon512_ECDSA_brainpoolP256r1_SHA256("Falcon512-ECDSA-brainpoolP256r1-SHA256"),
        Falcon512_Ed25519_SHA512("Falcon512-Ed25519-SHA512");


        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final String f35313id;

        CompositeName(String str) {
            this.f35313id = str;
        }

        public String getId() {
            return this.f35313id;
        }
    }

    static {
        u uVar = rg.a.id_MLDSA44_RSA2048_PSS_SHA256;
        u uVar2 = rg.a.id_MLDSA44_RSA2048_PKCS15_SHA256;
        u uVar3 = rg.a.id_MLDSA44_Ed25519_SHA512;
        u uVar4 = rg.a.id_MLDSA44_ECDSA_P256_SHA256;
        u uVar5 = rg.a.id_MLDSA44_ECDSA_brainpoolP256r1_SHA256;
        u uVar6 = rg.a.id_MLDSA65_RSA3072_PSS_SHA512;
        u uVar7 = rg.a.id_MLDSA65_RSA3072_PKCS15_SHA512;
        u uVar8 = rg.a.id_MLDSA65_ECDSA_P256_SHA512;
        u uVar9 = rg.a.id_MLDSA65_ECDSA_brainpoolP256r1_SHA512;
        u uVar10 = rg.a.id_MLDSA65_Ed25519_SHA512;
        u uVar11 = rg.a.id_MLDSA87_ECDSA_P384_SHA512;
        u uVar12 = rg.a.id_MLDSA87_ECDSA_brainpoolP384r1_SHA512;
        u uVar13 = rg.a.id_MLDSA87_Ed448_SHA512;
        u uVar14 = rg.a.id_Falcon512_ECDSA_P256_SHA256;
        u uVar15 = rg.a.id_Falcon512_ECDSA_brainpoolP256r1_SHA256;
        u uVar16 = rg.a.id_Falcon512_Ed25519_SHA512;
        supportedIdentifiers = new u[]{uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9, uVar10, uVar11, uVar12, uVar13, uVar14, uVar15, uVar16};
        HashMap<CompositeName, u> map = new HashMap<>();
        compositeNameASN1IdentifierMap = map;
        map.put(CompositeName.MLDSA44_RSA2048_PSS_SHA256, uVar);
        map.put(CompositeName.MLDSA44_RSA2048_PKCS15_SHA256, uVar2);
        map.put(CompositeName.MLDSA44_ECDSA_P256_SHA256, uVar4);
        map.put(CompositeName.MLDSA44_ECDSA_brainpoolP256r1_SHA256, uVar5);
        map.put(CompositeName.MLDSA44_Ed25519_SHA512, uVar3);
        map.put(CompositeName.MLDSA65_RSA3072_PSS_SHA512, uVar6);
        map.put(CompositeName.MLDSA65_RSA3072_PKCS15_SHA512, uVar7);
        map.put(CompositeName.MLDSA65_ECDSA_P256_SHA512, uVar8);
        map.put(CompositeName.MLDSA65_ECDSA_brainpoolP256r1_SHA512, uVar9);
        map.put(CompositeName.MLDSA65_Ed25519_SHA512, uVar10);
        map.put(CompositeName.MLDSA87_ECDSA_P384_SHA512, uVar11);
        map.put(CompositeName.MLDSA87_ECDSA_brainpoolP384r1_SHA512, uVar12);
        map.put(CompositeName.MLDSA87_Ed448_SHA512, uVar13);
        map.put(CompositeName.Falcon512_ECDSA_P256_SHA256, uVar14);
        map.put(CompositeName.Falcon512_ECDSA_brainpoolP256r1_SHA256, uVar15);
        map.put(CompositeName.Falcon512_Ed25519_SHA512, uVar16);
        ASN1IdentifierCompositeNameMap = new HashMap<>();
        for (Map.Entry<CompositeName, u> entry : map.entrySet()) {
            ASN1IdentifierCompositeNameMap.put(entry.getValue(), entry.getKey());
        }
        ASN1IdentifierAlgorithmNameMap = new HashMap<>();
        for (u uVar17 : supportedIdentifiers) {
            ASN1IdentifierAlgorithmNameMap.put(uVar17, ASN1IdentifierCompositeNameMap.get(uVar17));
        }
    }
}
