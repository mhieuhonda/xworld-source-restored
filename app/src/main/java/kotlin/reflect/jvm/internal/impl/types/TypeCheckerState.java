package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class TypeCheckerState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uc.o f32215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f32216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f32217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayDeque f32220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Set f32221j;

    public enum LowerCapturedTypePolicy {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER
    }

    public interface a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$a$a, reason: collision with other inner class name */
        public static final class C0458a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f32222a;

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.a
            public void fork(@NotNull Function0<Boolean> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                if (this.f32222a) {
                    return;
                }
                this.f32222a = block.invoke().booleanValue();
            }

            public final boolean getResult() {
                return this.f32222a;
            }
        }

        void fork(@NotNull Function0<Boolean> function0);
    }

    public static abstract class b {

        public static abstract class a extends b {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b$b, reason: collision with other inner class name */
        public static final class C0459b extends b {

            @NotNull
            public static final C0459b INSTANCE = new C0459b();

            public C0459b() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
            @NotNull
            /* JADX INFO: renamed from: transformType */
            public uc.i mo5015transformType(@NotNull TypeCheckerState state, @NotNull uc.g type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.getTypeSystemContext().lowerBoundIfFlexible(type);
            }
        }

        public static final class c extends b {

            @NotNull
            public static final c INSTANCE = new c();

            public c() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
            /* JADX INFO: renamed from: transformType, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ uc.i mo5015transformType(TypeCheckerState typeCheckerState, uc.g gVar) {
                return (uc.i) transformType(typeCheckerState, gVar);
            }

            @NotNull
            public Void transformType(@NotNull TypeCheckerState state, @NotNull uc.g type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        public static final class d extends b {

            @NotNull
            public static final d INSTANCE = new d();

            public d() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
            @NotNull
            /* JADX INFO: renamed from: transformType */
            public uc.i mo5015transformType(@NotNull TypeCheckerState state, @NotNull uc.g type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.getTypeSystemContext().upperBoundIfFlexible(type);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: transformType */
        public abstract uc.i mo5015transformType(@NotNull TypeCheckerState typeCheckerState, @NotNull uc.g gVar);

        public b() {
        }
    }

    public TypeCheckerState(boolean z10, boolean z11, boolean z12, @NotNull uc.o typeSystemContext, @NotNull f kotlinTypePreparator, @NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f32212a = z10;
        this.f32213b = z11;
        this.f32214c = z12;
        this.f32215d = typeSystemContext;
        this.f32216e = kotlinTypePreparator;
        this.f32217f = kotlinTypeRefiner;
    }

    public static /* synthetic */ Boolean addSubtypeConstraint$default(TypeCheckerState typeCheckerState, uc.g gVar, uc.g gVar2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return typeCheckerState.addSubtypeConstraint(gVar, gVar2, z10);
    }

    public Boolean addSubtypeConstraint(@NotNull uc.g subType, @NotNull uc.g superType, boolean z10) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return null;
    }

    public final void clear() {
        ArrayDeque arrayDeque = this.f32220i;
        Intrinsics.checkNotNull(arrayDeque);
        arrayDeque.clear();
        Set set = this.f32221j;
        Intrinsics.checkNotNull(set);
        set.clear();
        this.f32219h = false;
    }

    public boolean customIsSubtypeOf(@NotNull uc.g subType, @NotNull uc.g superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return true;
    }

    @NotNull
    public LowerCapturedTypePolicy getLowerCapturedTypePolicy(@NotNull uc.i subType, @NotNull uc.b superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque<uc.i> getSupertypesDeque() {
        return this.f32220i;
    }

    public final Set<uc.i> getSupertypesSet() {
        return this.f32221j;
    }

    @NotNull
    public final uc.o getTypeSystemContext() {
        return this.f32215d;
    }

    public final void initialize() {
        this.f32219h = true;
        if (this.f32220i == null) {
            this.f32220i = new ArrayDeque(4);
        }
        if (this.f32221j == null) {
            this.f32221j = kotlin.reflect.jvm.internal.impl.utils.f.Companion.create();
        }
    }

    public final boolean isAllowedTypeVariable(@NotNull uc.g type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f32214c && this.f32215d.isTypeVariableType(type);
    }

    public final boolean isErrorTypeEqualsToAnything() {
        return this.f32212a;
    }

    public final boolean isStubTypeEqualsToAnything() {
        return this.f32213b;
    }

    @NotNull
    public final uc.g prepareType(@NotNull uc.g type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f32216e.prepareType(type);
    }

    @NotNull
    public final uc.g refineType(@NotNull uc.g type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f32217f.refineType(type);
    }

    public boolean runForkingPoint(@NotNull Function1<? super a, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        a.C0458a c0458a = new a.C0458a();
        block.invoke(c0458a);
        return c0458a.getResult();
    }
}
