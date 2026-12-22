package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32305b;

    public a(Object obj, Object obj2) {
        this.f32304a = obj;
        this.f32305b = obj2;
    }

    public final Object component1() {
        return this.f32304a;
    }

    public final Object component2() {
        return this.f32305b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f32304a, aVar.f32304a) && Intrinsics.areEqual(this.f32305b, aVar.f32305b);
    }

    public final Object getLower() {
        return this.f32304a;
    }

    public final Object getUpper() {
        return this.f32305b;
    }

    public int hashCode() {
        Object obj = this.f32304a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f32305b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApproximationBounds(lower=" + this.f32304a + ", upper=" + this.f32305b + ')';
    }
}
