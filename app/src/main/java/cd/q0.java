package cd;

import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.f f16662b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(@NotNull yc.b eSerializer) {
        super(eSerializer);
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        this.f16662b = new p0(eSerializer.getDescriptor());
    }

    @Override // cd.a
    public void checkCapacity(@NotNull HashSet<Object> hashSet, int i10) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
    }

    @Override // cd.w, cd.a, yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16662b;
    }

    @Override // cd.a
    @NotNull
    public Set<Object> toResult(@NotNull HashSet<Object> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
        return hashSet;
    }

    @Override // cd.a
    @NotNull
    public HashSet<Object> builder() {
        return new HashSet<>();
    }

    @Override // cd.a
    public int builderSize(@NotNull HashSet<Object> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
        return hashSet.size();
    }

    @Override // cd.w
    public void insert(@NotNull HashSet<Object> hashSet, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(hashSet, "<this>");
        hashSet.add(obj);
    }

    @Override // cd.a
    @NotNull
    public HashSet<Object> toBuilder(@NotNull Set<Object> set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        HashSet<Object> hashSet = set instanceof HashSet ? (HashSet) set : null;
        return hashSet == null ? new HashSet<>(set) : hashSet;
    }
}
