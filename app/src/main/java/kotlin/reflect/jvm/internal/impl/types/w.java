package kotlin.reflect.jvm.internal.impl.types;

import java.util.Set;
import kotlin.collections.n1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeUsage f32309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f32310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f32311c;

    public w(@NotNull TypeUsage howThisTypeIsUsed, Set<? extends kotlin.reflect.jvm.internal.impl.descriptors.x0> set, j0 j0Var) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f32309a = howThisTypeIsUsed;
        this.f32310b = set;
        this.f32311c = j0Var;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(wVar.getDefaultType(), getDefaultType()) && wVar.getHowThisTypeIsUsed() == getHowThisTypeIsUsed();
    }

    public j0 getDefaultType() {
        return this.f32311c;
    }

    @NotNull
    public TypeUsage getHowThisTypeIsUsed() {
        return this.f32309a;
    }

    public Set<kotlin.reflect.jvm.internal.impl.descriptors.x0> getVisitedTypeParameters() {
        return this.f32310b;
    }

    public int hashCode() {
        j0 defaultType = getDefaultType();
        int iHashCode = defaultType != null ? defaultType.hashCode() : 0;
        return iHashCode + (iHashCode * 31) + getHowThisTypeIsUsed().hashCode();
    }

    @NotNull
    public w withNewVisitedTypeParameter(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.x0 typeParameter) {
        Set of2;
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        TypeUsage howThisTypeIsUsed = getHowThisTypeIsUsed();
        Set<kotlin.reflect.jvm.internal.impl.descriptors.x0> visitedTypeParameters = getVisitedTypeParameters();
        if (visitedTypeParameters == null || (of2 = n1.plus(visitedTypeParameters, typeParameter)) == null) {
            of2 = kotlin.collections.l1.setOf(typeParameter);
        }
        return new w(howThisTypeIsUsed, of2, getDefaultType());
    }
}
