package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kc.c f32158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kc.g f32159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f32160c;

    public static final class a extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ProtoBuf$Class f32161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final a f32162e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.name.b f32163f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ProtoBuf$Class.Kind f32164g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f32165h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ProtoBuf$Class classProto, @NotNull kc.c nameResolver, @NotNull kc.g typeTable, s0 s0Var, a aVar) {
            super(nameResolver, typeTable, s0Var, null);
            Intrinsics.checkNotNullParameter(classProto, "classProto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f32161d = classProto;
            this.f32162e = aVar;
            this.f32163f = r.getClassId(nameResolver, classProto.getFqName());
            ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) kc.b.CLASS_KIND.get(classProto.getFlags());
            this.f32164g = kind == null ? ProtoBuf$Class.Kind.CLASS : kind;
            Boolean bool = kc.b.IS_INNER.get(classProto.getFlags());
            Intrinsics.checkNotNullExpressionValue(bool, "IS_INNER.get(classProto.flags)");
            this.f32165h = bool.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.t
        @NotNull
        public kotlin.reflect.jvm.internal.impl.name.c debugFqName() {
            kotlin.reflect.jvm.internal.impl.name.c cVarAsSingleFqName = this.f32163f.asSingleFqName();
            Intrinsics.checkNotNullExpressionValue(cVarAsSingleFqName, "classId.asSingleFqName()");
            return cVarAsSingleFqName;
        }

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b getClassId() {
            return this.f32163f;
        }

        @NotNull
        public final ProtoBuf$Class getClassProto() {
            return this.f32161d;
        }

        @NotNull
        public final ProtoBuf$Class.Kind getKind() {
            return this.f32164g;
        }

        public final a getOuterClass() {
            return this.f32162e;
        }

        public final boolean isInner() {
            return this.f32165h;
        }
    }

    public static final class b extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.name.c f32166d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull kc.c nameResolver, @NotNull kc.g typeTable, s0 s0Var) {
            super(nameResolver, typeTable, s0Var, null);
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f32166d = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.t
        @NotNull
        public kotlin.reflect.jvm.internal.impl.name.c debugFqName() {
            return this.f32166d;
        }
    }

    public /* synthetic */ t(kc.c cVar, kc.g gVar, s0 s0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, gVar, s0Var);
    }

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.name.c debugFqName();

    @NotNull
    public final kc.c getNameResolver() {
        return this.f32158a;
    }

    public final s0 getSource() {
        return this.f32160c;
    }

    @NotNull
    public final kc.g getTypeTable() {
        return this.f32159b;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + ": " + debugFqName();
    }

    public t(kc.c cVar, kc.g gVar, s0 s0Var) {
        this.f32158a = cVar;
        this.f32159b = gVar;
        this.f32160c = s0Var;
    }
}
