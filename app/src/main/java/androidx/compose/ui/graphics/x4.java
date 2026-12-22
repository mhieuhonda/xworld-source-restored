package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class x4 {

    public static final class a extends x4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c5 f9094a;

        public a(@NotNull c5 c5Var) {
            super(null);
            this.f9094a = c5Var;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f9094a, ((a) obj).f9094a);
        }

        @Override // androidx.compose.ui.graphics.x4
        @NotNull
        public z3.h getBounds() {
            return this.f9094a.getBounds();
        }

        @NotNull
        public final c5 getPath() {
            return this.f9094a;
        }

        public int hashCode() {
            return this.f9094a.hashCode();
        }
    }

    public static final class b extends x4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z3.h f9095a;

        public b(@NotNull z3.h hVar) {
            super(null);
            this.f9095a = hVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f9095a, ((b) obj).f9095a);
        }

        @Override // androidx.compose.ui.graphics.x4
        @NotNull
        public z3.h getBounds() {
            return this.f9095a;
        }

        @NotNull
        public final z3.h getRect() {
            return this.f9095a;
        }

        public int hashCode() {
            return this.f9095a.hashCode();
        }
    }

    public static final class c extends x4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z3.j f9096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c5 f9097b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull z3.j jVar) {
            super(0 == true ? 1 : 0);
            c5 c5VarPath = null;
            this.f9096a = jVar;
            if (!y4.a(jVar)) {
                c5VarPath = a1.Path();
                c5VarPath.addRoundRect(jVar);
            }
            this.f9097b = c5VarPath;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f9096a, ((c) obj).f9096a);
        }

        @Override // androidx.compose.ui.graphics.x4
        @NotNull
        public z3.h getBounds() {
            return z3.k.getBoundingRect(this.f9096a);
        }

        @NotNull
        public final z3.j getRoundRect() {
            return this.f9096a;
        }

        public final c5 getRoundRectPath$ui_graphics_release() {
            return this.f9097b;
        }

        public int hashCode() {
            return this.f9096a.hashCode();
        }
    }

    public /* synthetic */ x4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract z3.h getBounds();

    public x4() {
    }
}
