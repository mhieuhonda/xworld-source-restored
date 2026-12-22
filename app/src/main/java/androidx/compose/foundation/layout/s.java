package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final int $stable = 0;

    @NotNull
    public static final c Companion = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f5302a = b.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f5303b = f.INSTANCE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f5304c = d.INSTANCE;

    public static final class a extends s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.compose.foundation.layout.d f5305d;

        public a(@NotNull androidx.compose.foundation.layout.d dVar) {
            super(null);
            this.f5305d = dVar;
        }

        @Override // androidx.compose.foundation.layout.s
        public int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11) {
            int iCalculateAlignmentLinePosition = this.f5305d.calculateAlignmentLinePosition(h1Var);
            if (iCalculateAlignmentLinePosition == Integer.MIN_VALUE) {
                return 0;
            }
            int i12 = i11 - iCalculateAlignmentLinePosition;
            return layoutDirection == LayoutDirection.Rtl ? i10 - i12 : i12;
        }

        @Override // androidx.compose.foundation.layout.s
        @NotNull
        public Integer calculateAlignmentLinePosition$foundation_layout_release(@NotNull androidx.compose.ui.layout.h1 h1Var) {
            return Integer.valueOf(this.f5305d.calculateAlignmentLinePosition(h1Var));
        }

        @NotNull
        public final androidx.compose.foundation.layout.d getAlignmentLineProvider() {
            return this.f5305d;
        }

        @Override // androidx.compose.foundation.layout.s
        public boolean isRelative$foundation_layout_release() {
            return true;
        }
    }

    public static final class b extends s {

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.s
        public int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11) {
            return i10 / 2;
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getCenter$annotations() {
        }

        public static /* synthetic */ void getEnd$annotations() {
        }

        public static /* synthetic */ void getStart$annotations() {
        }

        @NotNull
        public final s AlignmentLine(@NotNull androidx.compose.ui.layout.a aVar) {
            return new a(new d.b(aVar));
        }

        @NotNull
        public final s Relative$foundation_layout_release(@NotNull androidx.compose.foundation.layout.d dVar) {
            return new a(dVar);
        }

        @NotNull
        public final s getCenter() {
            return s.f5302a;
        }

        @NotNull
        public final s getEnd() {
            return s.f5304c;
        }

        @NotNull
        public final s getStart() {
            return s.f5303b;
        }

        @NotNull
        public final s horizontal$foundation_layout_release(@NotNull c.b bVar) {
            return new e(bVar);
        }

        @NotNull
        public final s vertical$foundation_layout_release(@NotNull c.InterfaceC0137c interfaceC0137c) {
            return new g(interfaceC0137c);
        }

        public c() {
        }
    }

    public static final class d extends s {

        @NotNull
        public static final d INSTANCE = new d();

        public d() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.s
        public int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11) {
            if (layoutDirection == LayoutDirection.Ltr) {
                return i10;
            }
            return 0;
        }
    }

    public static final class e extends s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c.b f5306d;

        public e(@NotNull c.b bVar) {
            super(null);
            this.f5306d = bVar;
        }

        public static /* synthetic */ e copy$default(e eVar, c.b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bVar = eVar.f5306d;
            }
            return eVar.copy(bVar);
        }

        @Override // androidx.compose.foundation.layout.s
        public int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11) {
            return this.f5306d.align(0, i10, layoutDirection);
        }

        @NotNull
        public final c.b component1() {
            return this.f5306d;
        }

        @NotNull
        public final e copy(@NotNull c.b bVar) {
            return new e(bVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.areEqual(this.f5306d, ((e) obj).f5306d);
        }

        @NotNull
        public final c.b getHorizontal() {
            return this.f5306d;
        }

        public int hashCode() {
            return this.f5306d.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.f5306d + ')';
        }
    }

    public static final class f extends s {

        @NotNull
        public static final f INSTANCE = new f();

        public f() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.s
        public int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11) {
            if (layoutDirection == LayoutDirection.Ltr) {
                return 0;
            }
            return i10;
        }
    }

    public static final class g extends s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c.InterfaceC0137c f5307d;

        public g(@NotNull c.InterfaceC0137c interfaceC0137c) {
            super(null);
            this.f5307d = interfaceC0137c;
        }

        public static /* synthetic */ g copy$default(g gVar, c.InterfaceC0137c interfaceC0137c, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                interfaceC0137c = gVar.f5307d;
            }
            return gVar.copy(interfaceC0137c);
        }

        @Override // androidx.compose.foundation.layout.s
        public int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11) {
            return this.f5307d.align(0, i10);
        }

        @NotNull
        public final c.InterfaceC0137c component1() {
            return this.f5307d;
        }

        @NotNull
        public final g copy(@NotNull c.InterfaceC0137c interfaceC0137c) {
            return new g(interfaceC0137c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.areEqual(this.f5307d, ((g) obj).f5307d);
        }

        @NotNull
        public final c.InterfaceC0137c getVertical() {
            return this.f5307d;
        }

        public int hashCode() {
            return this.f5307d.hashCode();
        }

        @NotNull
        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.f5307d + ')';
        }
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int align$foundation_layout_release(int i10, @NotNull LayoutDirection layoutDirection, @NotNull androidx.compose.ui.layout.h1 h1Var, int i11);

    public Integer calculateAlignmentLinePosition$foundation_layout_release(@NotNull androidx.compose.ui.layout.h1 h1Var) {
        return null;
    }

    public boolean isRelative$foundation_layout_release() {
        return false;
    }

    public s() {
    }
}
