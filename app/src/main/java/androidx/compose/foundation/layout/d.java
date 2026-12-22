package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final int $stable = 0;

    public static final class a extends d {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Function1 f5237a;

        public a(@NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1) {
            super(null);
            this.f5237a = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = aVar.f5237a;
            }
            return aVar.copy(function1);
        }

        @Override // androidx.compose.foundation.layout.d
        public int calculateAlignmentLinePosition(@NotNull androidx.compose.ui.layout.h1 h1Var) {
            return ((Number) this.f5237a.invoke(h1Var)).intValue();
        }

        @NotNull
        public final Function1<androidx.compose.ui.layout.q0, Integer> component1() {
            return this.f5237a;
        }

        @NotNull
        public final a copy(@NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1) {
            return new a(function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f5237a, ((a) obj).f5237a);
        }

        @NotNull
        public final Function1<androidx.compose.ui.layout.q0, Integer> getLineProviderBlock() {
            return this.f5237a;
        }

        public int hashCode() {
            return this.f5237a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Block(lineProviderBlock=" + this.f5237a + ')';
        }
    }

    public static final class b extends d {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.compose.ui.layout.a f5238a;

        public b(@NotNull androidx.compose.ui.layout.a aVar) {
            super(null);
            this.f5238a = aVar;
        }

        public static /* synthetic */ b copy$default(b bVar, androidx.compose.ui.layout.a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aVar = bVar.f5238a;
            }
            return bVar.copy(aVar);
        }

        @Override // androidx.compose.foundation.layout.d
        public int calculateAlignmentLinePosition(@NotNull androidx.compose.ui.layout.h1 h1Var) {
            return h1Var.get(this.f5238a);
        }

        @NotNull
        public final androidx.compose.ui.layout.a component1() {
            return this.f5238a;
        }

        @NotNull
        public final b copy(@NotNull androidx.compose.ui.layout.a aVar) {
            return new b(aVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f5238a, ((b) obj).f5238a);
        }

        @NotNull
        public final androidx.compose.ui.layout.a getAlignmentLine() {
            return this.f5238a;
        }

        public int hashCode() {
            return this.f5238a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Value(alignmentLine=" + this.f5238a + ')';
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int calculateAlignmentLinePosition(@NotNull androidx.compose.ui.layout.h1 h1Var);

    public d() {
    }
}
