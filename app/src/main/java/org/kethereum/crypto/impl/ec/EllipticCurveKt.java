package org.kethereum.crypto.impl.ec;

import el.a;
import il.m;
import kotlin.Metadata;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lorg/spongycastle/asn1/x9/i;", "a", "Lkotlin/i;", "getCURVE_PARAMS", "()Lorg/spongycastle/asn1/x9/i;", "CURVE_PARAMS", "Lil/m;", "b", "Lil/m;", "getDOMAIN_PARAMS", "()Lil/m;", "DOMAIN_PARAMS", "crypto_impl_spongycastle"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class EllipticCurveKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f36371a = j.lazy(new Function0<org.spongycastle.asn1.x9.i>() { // from class: org.kethereum.crypto.impl.ec.EllipticCurveKt$CURVE_PARAMS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final org.spongycastle.asn1.x9.i invoke() {
            org.spongycastle.asn1.x9.i byName = a.getByName("secp256k1");
            Intrinsics.checkNotNull(byName);
            return byName;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f36372b;

    static {
        org.spongycastle.asn1.x9.i curve_params = getCURVE_PARAMS();
        f36372b = new m(curve_params.getCurve(), curve_params.getG(), curve_params.getN(), curve_params.getH());
    }

    @NotNull
    public static final org.spongycastle.asn1.x9.i getCURVE_PARAMS() {
        return (org.spongycastle.asn1.x9.i) f36371a.getValue();
    }

    @NotNull
    public static final m getDOMAIN_PARAMS() {
        return f36372b;
    }
}
