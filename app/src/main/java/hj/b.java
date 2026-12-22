package hj;

import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f25518a;

    public /* synthetic */ b(BigInteger bigInteger) {
        this.f25518a = bigInteger;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b m4863boximpl(BigInteger bigInteger) {
        return new b(bigInteger);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static BigInteger m4865constructorimpl(@NotNull BigInteger key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4867equalsimpl(BigInteger bigInteger, Object obj) {
        return (obj instanceof b) && Intrinsics.areEqual(bigInteger, ((b) obj).m4871unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4868equalsimpl0(BigInteger bigInteger, BigInteger bigInteger2) {
        return Intrinsics.areEqual(bigInteger, bigInteger2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4869hashCodeimpl(BigInteger bigInteger) {
        return bigInteger.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4870toStringimpl(BigInteger bigInteger) {
        return "PrivateKey(key=" + bigInteger + ')';
    }

    public boolean equals(Object obj) {
        return m4867equalsimpl(this.f25518a, obj);
    }

    @NotNull
    public final BigInteger getKey() {
        return this.f25518a;
    }

    public int hashCode() {
        return m4869hashCodeimpl(this.f25518a);
    }

    public String toString() {
        return m4870toStringimpl(this.f25518a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ BigInteger m4871unboximpl() {
        return this.f25518a;
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static BigInteger m4866constructorimpl(@NotNull byte[] privateKey) {
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        return m4865constructorimpl(gj.a.toBigInteger(privateKey));
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static BigInteger m4864constructorimpl(@NotNull String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        return m4865constructorimpl(gj.a.m4852hexToBigIntegerjorw2Fc(hex));
    }
}
