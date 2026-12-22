package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.l1;
import kotlin.collections.n1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.j0;
import kotlin.reflect.jvm.internal.impl.types.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TypeUsage f31273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JavaTypeFlexibility f31274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f31277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f31278i;

    public /* synthetic */ a(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z10, boolean z11, Set set, j0 j0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i10 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : j0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z10, boolean z11, Set set, j0 j0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            typeUsage = aVar.f31273d;
        }
        if ((i10 & 2) != 0) {
            javaTypeFlexibility = aVar.f31274e;
        }
        if ((i10 & 4) != 0) {
            z10 = aVar.f31275f;
        }
        if ((i10 & 8) != 0) {
            z11 = aVar.f31276g;
        }
        if ((i10 & 16) != 0) {
            set = aVar.f31277h;
        }
        if ((i10 & 32) != 0) {
            j0Var = aVar.f31278i;
        }
        Set set2 = set;
        j0 j0Var2 = j0Var;
        return aVar.copy(typeUsage, javaTypeFlexibility, z10, z11, set2, j0Var2);
    }

    @NotNull
    public final a copy(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z10, boolean z11, Set<? extends x0> set, j0 j0Var) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z10, z11, set, j0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(aVar.getDefaultType(), getDefaultType()) && aVar.getHowThisTypeIsUsed() == getHowThisTypeIsUsed() && aVar.f31274e == this.f31274e && aVar.f31275f == this.f31275f && aVar.f31276g == this.f31276g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    public j0 getDefaultType() {
        return this.f31278i;
    }

    @NotNull
    public final JavaTypeFlexibility getFlexibility() {
        return this.f31274e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    @NotNull
    public TypeUsage getHowThisTypeIsUsed() {
        return this.f31273d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    public Set<x0> getVisitedTypeParameters() {
        return this.f31277h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    public int hashCode() {
        j0 defaultType = getDefaultType();
        int iHashCode = defaultType != null ? defaultType.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + getHowThisTypeIsUsed().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f31274e.hashCode();
        int i10 = iHashCode3 + (iHashCode3 * 31) + (this.f31275f ? 1 : 0);
        return i10 + (i10 * 31) + (this.f31276g ? 1 : 0);
    }

    public final boolean isForAnnotationParameter() {
        return this.f31276g;
    }

    public final boolean isRaw() {
        return this.f31275f;
    }

    @NotNull
    public final a markIsRaw(boolean z10) {
        return copy$default(this, null, null, z10, false, null, null, 59, null);
    }

    @NotNull
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f31273d + ", flexibility=" + this.f31274e + ", isRaw=" + this.f31275f + ", isForAnnotationParameter=" + this.f31276g + ", visitedTypeParameters=" + this.f31277h + ", defaultType=" + this.f31278i + ')';
    }

    @NotNull
    public a withDefaultType(j0 j0Var) {
        return copy$default(this, null, null, false, false, null, j0Var, 31, null);
    }

    @NotNull
    public final a withFlexibility(@NotNull JavaTypeFlexibility flexibility) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return copy$default(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    @NotNull
    public a withNewVisitedTypeParameter(@NotNull x0 typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return copy$default(this, null, null, false, false, getVisitedTypeParameters() != null ? n1.plus(getVisitedTypeParameters(), typeParameter) : l1.setOf(typeParameter), null, 47, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z10, boolean z11, Set<? extends x0> set, j0 j0Var) {
        super(howThisTypeIsUsed, set, j0Var);
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        this.f31273d = howThisTypeIsUsed;
        this.f31274e = flexibility;
        this.f31275f = z10;
        this.f31276g = z11;
        this.f31277h = set;
        this.f31278i = j0Var;
    }
}
