package cd;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c1 extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.f f16573b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(@NotNull yc.b eSerializer) {
        super(eSerializer);
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        this.f16573b = new b1(eSerializer.getDescriptor());
    }

    @Override // cd.a
    public void checkCapacity(@NotNull LinkedHashSet<Object> linkedHashSet, int i10) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
    }

    @Override // cd.w, cd.a, yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16573b;
    }

    @Override // cd.a
    @NotNull
    public Set<Object> toResult(@NotNull LinkedHashSet<Object> linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        return linkedHashSet;
    }

    @Override // cd.a
    @NotNull
    public LinkedHashSet<Object> builder() {
        return new LinkedHashSet<>();
    }

    @Override // cd.a
    public int builderSize(@NotNull LinkedHashSet<Object> linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    @Override // cd.w
    public void insert(@NotNull LinkedHashSet<Object> linkedHashSet, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        linkedHashSet.add(obj);
    }

    @Override // cd.a
    @NotNull
    public LinkedHashSet<Object> toBuilder(@NotNull Set<Object> set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        LinkedHashSet<Object> linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet<>(set) : linkedHashSet;
    }
}
