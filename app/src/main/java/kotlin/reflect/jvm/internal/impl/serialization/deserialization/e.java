package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kc.c f32110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProtoBuf$Class f32111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kc.a f32112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s0 f32113d;

    public e(@NotNull kc.c nameResolver, @NotNull ProtoBuf$Class classProto, @NotNull kc.a metadataVersion, @NotNull s0 sourceElement) {
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f32110a = nameResolver;
        this.f32111b = classProto;
        this.f32112c = metadataVersion;
        this.f32113d = sourceElement;
    }

    @NotNull
    public final kc.c component1() {
        return this.f32110a;
    }

    @NotNull
    public final ProtoBuf$Class component2() {
        return this.f32111b;
    }

    @NotNull
    public final kc.a component3() {
        return this.f32112c;
    }

    @NotNull
    public final s0 component4() {
        return this.f32113d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f32110a, eVar.f32110a) && Intrinsics.areEqual(this.f32111b, eVar.f32111b) && Intrinsics.areEqual(this.f32112c, eVar.f32112c) && Intrinsics.areEqual(this.f32113d, eVar.f32113d);
    }

    public int hashCode() {
        return (((((this.f32110a.hashCode() * 31) + this.f32111b.hashCode()) * 31) + this.f32112c.hashCode()) * 31) + this.f32113d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassData(nameResolver=" + this.f32110a + ", classProto=" + this.f32111b + ", metadataVersion=" + this.f32112c + ", sourceElement=" + this.f32113d + ')';
    }
}
