package ej;

import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f24531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f24532b;

    public c(@NotNull BigInteger r10, @NotNull BigInteger s10) {
        Intrinsics.checkNotNullParameter(r10, "r");
        Intrinsics.checkNotNullParameter(s10, "s");
        this.f24531a = r10;
        this.f24532b = s10;
    }

    public static /* synthetic */ c copy$default(c cVar, BigInteger bigInteger, BigInteger bigInteger2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bigInteger = cVar.f24531a;
        }
        if ((i10 & 2) != 0) {
            bigInteger2 = cVar.f24532b;
        }
        return cVar.copy(bigInteger, bigInteger2);
    }

    @NotNull
    public final BigInteger component1() {
        return this.f24531a;
    }

    @NotNull
    public final BigInteger component2() {
        return this.f24532b;
    }

    @NotNull
    public final c copy(@NotNull BigInteger r10, @NotNull BigInteger s10) {
        Intrinsics.checkNotNullParameter(r10, "r");
        Intrinsics.checkNotNullParameter(s10, "s");
        return new c(r10, s10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f24531a, cVar.f24531a) && Intrinsics.areEqual(this.f24532b, cVar.f24532b);
    }

    @NotNull
    public final BigInteger getR() {
        return this.f24531a;
    }

    @NotNull
    public final BigInteger getS() {
        return this.f24532b;
    }

    public int hashCode() {
        return (this.f24531a.hashCode() * 31) + this.f24532b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ECDSASignature(r=" + this.f24531a + ", s=" + this.f24532b + ')';
    }
}
