package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f1 {

    @NotNull
    public static final b Companion = new b(null);

    @NotNull
    public static final f1 EMPTY = new a();

    public static final class a extends f1 {
        public Void get(@NotNull d0 key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        public boolean isEmpty() {
            return true;
        }

        @NotNull
        public String toString() {
            return "Empty TypeSubstitution";
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        /* JADX INFO: renamed from: get, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ c1 mo5016get(d0 d0Var) {
            return (c1) get(d0Var);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public static final class c extends f1 {
        public c() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        public boolean approximateCapturedTypes() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        public boolean approximateContravariantCapturedTypes() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        @NotNull
        public kotlin.reflect.jvm.internal.impl.descriptors.annotations.e filterAnnotations(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.e annotations) {
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return f1.this.filterAnnotations(annotations);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        /* JADX INFO: renamed from: get */
        public c1 mo5016get(@NotNull d0 key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return f1.this.mo5016get(key);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        public boolean isEmpty() {
            return f1.this.isEmpty();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.f1
        @NotNull
        public d0 prepareTopLevelType(@NotNull d0 topLevelType, @NotNull Variance position) {
            Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
            Intrinsics.checkNotNullParameter(position, "position");
            return f1.this.prepareTopLevelType(topLevelType, position);
        }
    }

    public boolean approximateCapturedTypes() {
        return false;
    }

    public boolean approximateContravariantCapturedTypes() {
        return false;
    }

    @NotNull
    public final TypeSubstitutor buildSubstitutor() {
        TypeSubstitutor typeSubstitutorCreate = TypeSubstitutor.create(this);
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorCreate, "create(this)");
        return typeSubstitutorCreate;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.e filterAnnotations(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.e annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations;
    }

    /* JADX INFO: renamed from: get */
    public abstract c1 mo5016get(@NotNull d0 d0Var);

    public boolean isEmpty() {
        return false;
    }

    @NotNull
    public d0 prepareTopLevelType(@NotNull d0 topLevelType, @NotNull Variance position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return topLevelType;
    }

    @NotNull
    public final f1 replaceWithNonApproximating() {
        return new c();
    }
}
