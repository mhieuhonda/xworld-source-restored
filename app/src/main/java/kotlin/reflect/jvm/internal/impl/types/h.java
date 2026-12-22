package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.e f32270a;

    public h(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.e annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.f32270a = annotations;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return Intrinsics.areEqual(((h) obj).f32270a, this.f32270a);
        }
        return false;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.e getAnnotations() {
        return this.f32270a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.u0
    @NotNull
    public kotlin.reflect.d getKey() {
        return Reflection.getOrCreateKotlinClass(h.class);
    }

    public int hashCode() {
        return this.f32270a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.u0
    @NotNull
    public h add(h hVar) {
        return hVar == null ? this : new h(kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.composeAnnotations(this.f32270a, hVar.f32270a));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.u0
    public h intersect(h hVar) {
        if (Intrinsics.areEqual(hVar, this)) {
            return this;
        }
        return null;
    }
}
