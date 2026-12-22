package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class o extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f32288a;

    public o(@NotNull f1 substitution) {
        Intrinsics.checkNotNullParameter(substitution, "substitution");
        this.f32288a = substitution;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    public boolean approximateCapturedTypes() {
        return this.f32288a.approximateCapturedTypes();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    public boolean approximateContravariantCapturedTypes() {
        return this.f32288a.approximateContravariantCapturedTypes();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.e filterAnnotations(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.e annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f32288a.filterAnnotations(annotations);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    /* JADX INFO: renamed from: get */
    public c1 mo5016get(@NotNull d0 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32288a.mo5016get(key);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    public boolean isEmpty() {
        return this.f32288a.isEmpty();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    @NotNull
    public d0 prepareTopLevelType(@NotNull d0 topLevelType, @NotNull Variance position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f32288a.prepareTopLevelType(topLevelType, position);
    }
}
