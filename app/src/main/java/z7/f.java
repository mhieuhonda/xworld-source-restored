package z7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b8.a f48104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b8.a f48105b;

    public f(@NotNull b8.a quotient, @NotNull b8.a remainder) {
        Intrinsics.checkNotNullParameter(quotient, "quotient");
        Intrinsics.checkNotNullParameter(remainder, "remainder");
        this.f48104a = quotient;
        this.f48105b = remainder;
    }

    public static /* synthetic */ f copy$default(f fVar, b8.a aVar, b8.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = fVar.f48104a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = fVar.f48105b;
        }
        return fVar.copy(aVar, aVar2);
    }

    @NotNull
    public final b8.a component1() {
        return this.f48104a;
    }

    @NotNull
    public final b8.a component2() {
        return this.f48105b;
    }

    @NotNull
    public final f copy(@NotNull b8.a quotient, @NotNull b8.a remainder) {
        Intrinsics.checkNotNullParameter(quotient, "quotient");
        Intrinsics.checkNotNullParameter(remainder, "remainder");
        return new f(quotient, remainder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f48104a, fVar.f48104a) && Intrinsics.areEqual(this.f48105b, fVar.f48105b);
    }

    @NotNull
    public final b8.a getQuotient() {
        return this.f48104a;
    }

    @NotNull
    public final b8.a getRemainder() {
        return this.f48105b;
    }

    public int hashCode() {
        return (this.f48104a.hashCode() * 31) + this.f48105b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModularQuotientAndRemainder(quotient=" + this.f48104a + ", remainder=" + this.f48105b + ')';
    }
}
