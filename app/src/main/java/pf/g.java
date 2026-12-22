package pf;

import java.math.BigInteger;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class g extends s {
    public static final int INTERNAL_ERROR = 2;
    public static final int MALFORMED_REQUEST = 1;
    public static final int SIG_REQUIRED = 5;
    public static final int SUCCESSFUL = 0;
    public static final int TRY_LATER = 3;
    public static final int UNAUTHORIZED = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.h f37547a;

    public g(int i10) {
        this(new org.bouncycastle.asn1.h(i10));
    }

    public static g getInstance(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(org.bouncycastle.asn1.h.getInstance(obj));
        }
        return null;
    }

    public int getIntValue() {
        return this.f37547a.intValueExact();
    }

    public BigInteger getValue() {
        return this.f37547a.getValue();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        return this.f37547a;
    }

    public g(org.bouncycastle.asn1.h hVar) {
        this.f37547a = hVar;
    }
}
