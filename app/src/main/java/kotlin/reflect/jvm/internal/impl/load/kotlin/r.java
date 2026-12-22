package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f31457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.o f31458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DeserializedContainerAbiStability f31460d;

    public r(@NotNull p binaryClass, kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar, boolean z10, @NotNull DeserializedContainerAbiStability abiStability) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f31457a = binaryClass;
        this.f31458b = oVar;
        this.f31459c = z10;
        this.f31460d = abiStability;
    }

    @NotNull
    public final p getBinaryClass() {
        return this.f31457a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.e, kotlin.reflect.jvm.internal.impl.descriptors.s0
    @NotNull
    public t0 getContainingFile() {
        t0 NO_SOURCE_FILE = t0.NO_SOURCE_FILE;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.e
    @NotNull
    public String getPresentableString() {
        return "Class '" + this.f31457a.getClassId().asSingleFqName().asString() + '\'';
    }

    @NotNull
    public String toString() {
        return r.class.getSimpleName() + ": " + this.f31457a;
    }
}
