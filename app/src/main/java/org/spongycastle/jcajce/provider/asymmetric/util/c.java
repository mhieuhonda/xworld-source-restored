package org.spongycastle.jcajce.provider.asymmetric.util;

import il.m;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.x9.i;
import org.spongycastle.jce.provider.BouncyCastleProvider;
import org.spongycastle.math.ec.d;
import org.spongycastle.math.field.g;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map f36872a = new HashMap();

    static {
        Enumeration names = el.a.getNames();
        while (names.hasMoreElements()) {
            String str = (String) names.nextElement();
            i byName = org.spongycastle.asn1.x9.d.getByName(str);
            if (byName != null) {
                f36872a.put(byName.getCurve(), el.a.getByName(str).getCurve());
            }
        }
        i byName2 = el.a.getByName("Curve25519");
        f36872a.put(new d.e(byName2.getCurve().getField().getCharacteristic(), byName2.getCurve().getA().toBigInteger(), byName2.getCurve().getB().toBigInteger()), byName2.getCurve());
    }

    public static EllipticCurve convertCurve(org.spongycastle.math.ec.d dVar, byte[] bArr) {
        return new EllipticCurve(convertField(dVar.getField()), dVar.getA().toBigInteger(), dVar.getB().toBigInteger(), null);
    }

    public static ECField convertField(org.spongycastle.math.field.b bVar) {
        if (org.spongycastle.math.ec.b.isFpField(bVar)) {
            return new ECFieldFp(bVar.getCharacteristic());
        }
        org.spongycastle.math.field.f minimalPolynomial = ((g) bVar).getMinimalPolynomial();
        int[] exponentsPresent = minimalPolynomial.getExponentsPresent();
        return new ECFieldF2m(minimalPolynomial.getDegree(), org.spongycastle.util.a.reverse(org.spongycastle.util.a.copyOfRange(exponentsPresent, 1, exponentsPresent.length - 1)));
    }

    public static org.spongycastle.math.ec.g convertPoint(ECParameterSpec eCParameterSpec, ECPoint eCPoint, boolean z10) {
        return convertPoint(convertCurve(eCParameterSpec.getCurve()), eCPoint, z10);
    }

    public static ECParameterSpec convertSpec(EllipticCurve ellipticCurve, sl.d dVar) {
        return dVar instanceof sl.b ? new sl.c(((sl.b) dVar).getName(), ellipticCurve, new ECPoint(dVar.getG().getAffineXCoord().toBigInteger(), dVar.getG().getAffineYCoord().toBigInteger()), dVar.getN(), dVar.getH()) : new ECParameterSpec(ellipticCurve, new ECPoint(dVar.getG().getAffineXCoord().toBigInteger(), dVar.getG().getAffineYCoord().toBigInteger()), dVar.getN(), dVar.getH().intValue());
    }

    public static ECParameterSpec convertToSpec(org.spongycastle.asn1.x9.g gVar, org.spongycastle.math.ec.d dVar) {
        if (!gVar.isNamedCurve()) {
            if (gVar.isImplicitlyCA()) {
                return null;
            }
            i iVar = i.getInstance(gVar.getParameters());
            EllipticCurve ellipticCurveConvertCurve = convertCurve(dVar, iVar.getSeed());
            return iVar.getH() != null ? new ECParameterSpec(ellipticCurveConvertCurve, new ECPoint(iVar.getG().getAffineXCoord().toBigInteger(), iVar.getG().getAffineYCoord().toBigInteger()), iVar.getN(), iVar.getH().intValue()) : new ECParameterSpec(ellipticCurveConvertCurve, new ECPoint(iVar.getG().getAffineXCoord().toBigInteger(), iVar.getG().getAffineYCoord().toBigInteger()), iVar.getN(), 1);
        }
        n nVar = (n) gVar.getParameters();
        i namedCurveByOid = d.getNamedCurveByOid(nVar);
        if (namedCurveByOid == null) {
            Map additionalECParameters = BouncyCastleProvider.CONFIGURATION.getAdditionalECParameters();
            if (!additionalECParameters.isEmpty()) {
                namedCurveByOid = (i) additionalECParameters.get(nVar);
            }
        }
        return new sl.c(d.getCurveName(nVar), convertCurve(dVar, namedCurveByOid.getSeed()), new ECPoint(namedCurveByOid.getG().getAffineXCoord().toBigInteger(), namedCurveByOid.getG().getAffineYCoord().toBigInteger()), namedCurveByOid.getN(), namedCurveByOid.getH());
    }

    public static org.spongycastle.math.ec.d getCurve(nl.b bVar, org.spongycastle.asn1.x9.g gVar) {
        Set acceptableNamedCurves = bVar.getAcceptableNamedCurves();
        if (!gVar.isNamedCurve()) {
            if (gVar.isImplicitlyCA()) {
                return bVar.getEcImplicitlyCa().getCurve();
            }
            if (acceptableNamedCurves.isEmpty()) {
                return i.getInstance(gVar.getParameters()).getCurve();
            }
            throw new IllegalStateException("encoded parameters not acceptable");
        }
        n nVar = n.getInstance(gVar.getParameters());
        if (!acceptableNamedCurves.isEmpty() && !acceptableNamedCurves.contains(nVar)) {
            throw new IllegalStateException("named curve not acceptable");
        }
        i namedCurveByOid = d.getNamedCurveByOid(nVar);
        if (namedCurveByOid == null) {
            namedCurveByOid = (i) bVar.getAdditionalECParameters().get(nVar);
        }
        return namedCurveByOid.getCurve();
    }

    public static m getDomainParameters(nl.b bVar, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return d.getDomainParameters(bVar, convertSpec(eCParameterSpec, false));
        }
        sl.d ecImplicitlyCa = bVar.getEcImplicitlyCa();
        return new m(ecImplicitlyCa.getCurve(), ecImplicitlyCa.getG(), ecImplicitlyCa.getN(), ecImplicitlyCa.getH(), ecImplicitlyCa.getSeed());
    }

    public static org.spongycastle.math.ec.g convertPoint(org.spongycastle.math.ec.d dVar, ECPoint eCPoint, boolean z10) {
        return dVar.createPoint(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static org.spongycastle.math.ec.d convertCurve(EllipticCurve ellipticCurve) {
        ECField field = ellipticCurve.getField();
        BigInteger a10 = ellipticCurve.getA();
        BigInteger b10 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            d.e eVar = new d.e(((ECFieldFp) field).getP(), a10, b10);
            return f36872a.containsKey(eVar) ? (org.spongycastle.math.ec.d) f36872a.get(eVar) : eVar;
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m10 = eCFieldF2m.getM();
        int[] iArrB = d.b(eCFieldF2m.getMidTermsOfReductionPolynomial());
        return new d.C0518d(m10, iArrB[0], iArrB[1], iArrB[2], a10, b10);
    }

    public static sl.d convertSpec(ECParameterSpec eCParameterSpec, boolean z10) {
        org.spongycastle.math.ec.d dVarConvertCurve = convertCurve(eCParameterSpec.getCurve());
        return new sl.d(dVarConvertCurve, convertPoint(dVarConvertCurve, eCParameterSpec.getGenerator(), z10), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed());
    }

    public static ECParameterSpec convertToSpec(i iVar) {
        return new ECParameterSpec(convertCurve(iVar.getCurve(), null), new ECPoint(iVar.getG().getAffineXCoord().toBigInteger(), iVar.getG().getAffineYCoord().toBigInteger()), iVar.getN(), iVar.getH().intValue());
    }
}
