package hj;

import java.math.BigInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f25516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f25517b;

    public /* synthetic */ a(BigInteger bigInteger, BigInteger bigInteger2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bigInteger, bigInteger2);
    }

    /* JADX INFO: renamed from: copy-hU7SZYE$default, reason: not valid java name */
    public static /* synthetic */ a m4857copyhU7SZYE$default(a aVar, BigInteger bigInteger, BigInteger bigInteger2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bigInteger = aVar.f25516a;
        }
        if ((i10 & 2) != 0) {
            bigInteger2 = aVar.f25517b;
        }
        return aVar.m4860copyhU7SZYE(bigInteger, bigInteger2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1-V6oYYD4, reason: not valid java name */
    public final BigInteger m4858component1V6oYYD4() {
        return this.f25516a;
    }

    @NotNull
    /* JADX INFO: renamed from: component2-ERNsaTg, reason: not valid java name */
    public final BigInteger m4859component2ERNsaTg() {
        return this.f25517b;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-hU7SZYE, reason: not valid java name */
    public final a m4860copyhU7SZYE(@NotNull BigInteger privateKey, @NotNull BigInteger publicKey) {
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return new a(privateKey, publicKey, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return b.m4868equalsimpl0(this.f25516a, aVar.f25516a) && c.m4877equalsimpl0(this.f25517b, aVar.f25517b);
    }

    @NotNull
    /* JADX INFO: renamed from: getPrivateKey-V6oYYD4, reason: not valid java name */
    public final BigInteger m4861getPrivateKeyV6oYYD4() {
        return this.f25516a;
    }

    @NotNull
    /* JADX INFO: renamed from: getPublicKey-ERNsaTg, reason: not valid java name */
    public final BigInteger m4862getPublicKeyERNsaTg() {
        return this.f25517b;
    }

    public int hashCode() {
        return (b.m4869hashCodeimpl(this.f25516a) * 31) + c.m4878hashCodeimpl(this.f25517b);
    }

    @NotNull
    public String toString() {
        return "ECKeyPair(privateKey=" + ((Object) b.m4870toStringimpl(this.f25516a)) + ", publicKey=" + ((Object) c.m4879toStringimpl(this.f25517b)) + ')';
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f25516a = bigInteger;
        this.f25517b = bigInteger2;
    }
}
