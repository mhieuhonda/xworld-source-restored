package hj;

import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f25519a;

    public /* synthetic */ c(BigInteger bigInteger) {
        this.f25519a = bigInteger;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c m4872boximpl(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static BigInteger m4874constructorimpl(@NotNull BigInteger key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4876equalsimpl(BigInteger bigInteger, Object obj) {
        return (obj instanceof c) && Intrinsics.areEqual(bigInteger, ((c) obj).m4880unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4877equalsimpl0(BigInteger bigInteger, BigInteger bigInteger2) {
        return Intrinsics.areEqual(bigInteger, bigInteger2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4878hashCodeimpl(BigInteger bigInteger) {
        return bigInteger.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4879toStringimpl(BigInteger arg0) {
        Intrinsics.checkNotNullParameter(arg0, "arg0");
        String string = arg0.toString();
        Intrinsics.checkNotNullExpressionValue(string, "key.toString()");
        return string;
    }

    public boolean equals(Object obj) {
        return m4876equalsimpl(this.f25519a, obj);
    }

    @NotNull
    public final BigInteger getKey() {
        return this.f25519a;
    }

    public int hashCode() {
        return m4878hashCodeimpl(this.f25519a);
    }

    @NotNull
    public String toString() {
        return m4879toStringimpl(this.f25519a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ BigInteger m4880unboximpl() {
        return this.f25519a;
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static BigInteger m4875constructorimpl(@NotNull byte[] publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return m4874constructorimpl(gj.a.toBigInteger(publicKey));
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static BigInteger m4873constructorimpl(@NotNull String publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return m4874constructorimpl(gj.a.m4852hexToBigIntegerjorw2Fc(publicKey));
    }
}
