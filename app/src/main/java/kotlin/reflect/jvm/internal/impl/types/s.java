package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends f1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f32297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f32298b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f1 create(@NotNull f1 first, @NotNull f1 second) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            return first.isEmpty() ? second : second.isEmpty() ? first : new s(first, second, null);
        }

        public a() {
        }
    }

    public /* synthetic */ s(f1 f1Var, f1 f1Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f1Var, f1Var2);
    }

    @NotNull
    public static final f1 create(@NotNull f1 f1Var, @NotNull f1 f1Var2) {
        return Companion.create(f1Var, f1Var2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    public boolean approximateCapturedTypes() {
        return this.f32297a.approximateCapturedTypes() || this.f32298b.approximateCapturedTypes();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    public boolean approximateContravariantCapturedTypes() {
        return this.f32297a.approximateContravariantCapturedTypes() || this.f32298b.approximateContravariantCapturedTypes();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.e filterAnnotations(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.e annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.f32298b.filterAnnotations(this.f32297a.filterAnnotations(annotations));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    /* JADX INFO: renamed from: get */
    public c1 mo5016get(@NotNull d0 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        c1 c1VarMo5016get = this.f32297a.mo5016get(key);
        return c1VarMo5016get == null ? this.f32298b.mo5016get(key) : c1VarMo5016get;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    public boolean isEmpty() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.f1
    @NotNull
    public d0 prepareTopLevelType(@NotNull d0 topLevelType, @NotNull Variance position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.f32298b.prepareTopLevelType(this.f32297a.prepareTopLevelType(topLevelType, position), position);
    }

    public s(f1 f1Var, f1 f1Var2) {
        this.f32297a = f1Var;
        this.f32298b = f1Var2;
    }
}
