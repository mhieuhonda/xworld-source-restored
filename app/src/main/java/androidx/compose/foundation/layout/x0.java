package androidx.compose.foundation.layout;

import android.graphics.Insets;
import androidx.compose.foundation.layout.p1;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface x0 {

    @NotNull
    public static final a Companion = a.f5323a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5323a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f5324b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f5325c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f5326d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C0061a f5327e = new C0061a();

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.x0$a$a, reason: collision with other inner class name */
        public static final class C0061a implements x0 {
            @Override // androidx.compose.foundation.layout.x0
            @NotNull
            public Insets adjustInsets(@NotNull Insets insets, int i10) {
                return Insets.of(insets.left, insets.top, insets.right, i10);
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo679consumedOffsetsMKHz9U(long j10) {
                return z3.g.Offset(0.0f, z3.f.m6848getYimpl(j10));
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo680consumedVelocityQWom1Mo(long j10, float f10) {
                return o4.b0.Velocity(0.0f, o4.a0.m5560getYimpl(j10) + f10);
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float hideMotion(float f10, float f11) {
                return v0.a(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public float motionOf(float f10, float f11) {
                return -f11;
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float showMotion(float f10, float f11) {
                return v0.b(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public int valueOf(@NotNull Insets insets) {
                return insets.bottom;
            }
        }

        public static final class b implements x0 {
            @Override // androidx.compose.foundation.layout.x0
            @NotNull
            public Insets adjustInsets(@NotNull Insets insets, int i10) {
                return Insets.of(i10, insets.top, insets.right, insets.bottom);
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo679consumedOffsetsMKHz9U(long j10) {
                return z3.g.Offset(z3.f.m6847getXimpl(j10), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo680consumedVelocityQWom1Mo(long j10, float f10) {
                return o4.b0.Velocity(o4.a0.m5559getXimpl(j10) - f10, 0.0f);
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float hideMotion(float f10, float f11) {
                return v0.a(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public float motionOf(float f10, float f11) {
                return f10;
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float showMotion(float f10, float f11) {
                return v0.b(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public int valueOf(@NotNull Insets insets) {
                return insets.left;
            }
        }

        public static final class c implements x0 {
            @Override // androidx.compose.foundation.layout.x0
            @NotNull
            public Insets adjustInsets(@NotNull Insets insets, int i10) {
                return Insets.of(insets.left, insets.top, i10, insets.bottom);
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo679consumedOffsetsMKHz9U(long j10) {
                return z3.g.Offset(z3.f.m6847getXimpl(j10), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo680consumedVelocityQWom1Mo(long j10, float f10) {
                return o4.b0.Velocity(o4.a0.m5559getXimpl(j10) + f10, 0.0f);
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float hideMotion(float f10, float f11) {
                return v0.a(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public float motionOf(float f10, float f11) {
                return -f10;
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float showMotion(float f10, float f11) {
                return v0.b(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public int valueOf(@NotNull Insets insets) {
                return insets.right;
            }
        }

        public static final class d implements x0 {
            @Override // androidx.compose.foundation.layout.x0
            @NotNull
            public Insets adjustInsets(@NotNull Insets insets, int i10) {
                return Insets.of(insets.left, i10, insets.right, insets.bottom);
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo679consumedOffsetsMKHz9U(long j10) {
                return z3.g.Offset(0.0f, z3.f.m6848getYimpl(j10));
            }

            @Override // androidx.compose.foundation.layout.x0
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo680consumedVelocityQWom1Mo(long j10, float f10) {
                return o4.b0.Velocity(0.0f, o4.a0.m5560getYimpl(j10) - f10);
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float hideMotion(float f10, float f11) {
                return v0.a(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public float motionOf(float f10, float f11) {
                return f11;
            }

            @Override // androidx.compose.foundation.layout.x0
            public /* bridge */ /* synthetic */ float showMotion(float f10, float f11) {
                return v0.b(this, f10, f11);
            }

            @Override // androidx.compose.foundation.layout.x0
            public int valueOf(@NotNull Insets insets) {
                return insets.top;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: chooseCalculator-ni1skBw, reason: not valid java name */
        public final x0 m681chooseCalculatorni1skBw(int i10, @NotNull LayoutDirection layoutDirection) {
            p1.a aVar = p1.Companion;
            if (p1.m661equalsimpl0(i10, aVar.m674getLeftJoeWqyM())) {
                return f5324b;
            }
            if (p1.m661equalsimpl0(i10, aVar.m677getTopJoeWqyM())) {
                return f5325c;
            }
            if (p1.m661equalsimpl0(i10, aVar.m675getRightJoeWqyM())) {
                return f5326d;
            }
            if (p1.m661equalsimpl0(i10, aVar.m671getBottomJoeWqyM())) {
                return f5327e;
            }
            if (p1.m661equalsimpl0(i10, aVar.m676getStartJoeWqyM())) {
                return layoutDirection == LayoutDirection.Ltr ? f5324b : f5326d;
            }
            if (p1.m661equalsimpl0(i10, aVar.m672getEndJoeWqyM())) {
                return layoutDirection == LayoutDirection.Ltr ? f5326d : f5324b;
            }
            throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed");
        }
    }

    @NotNull
    Insets adjustInsets(@NotNull Insets insets, int i10);

    /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U, reason: not valid java name */
    long mo679consumedOffsetsMKHz9U(long j10);

    /* JADX INFO: renamed from: consumedVelocity-QWom1Mo, reason: not valid java name */
    long mo680consumedVelocityQWom1Mo(long j10, float f10);

    float hideMotion(float f10, float f11);

    float motionOf(float f10, float f11);

    float showMotion(float f10, float f11);

    int valueOf(@NotNull Insets insets);
}
