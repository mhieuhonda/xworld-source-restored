package androidx.compose.ui.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    @NotNull
    public static final a Companion = a.f9371a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f9371a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f9372b = new C0147a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f9373c = new e();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f9374d = new C0148c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f9375e = new d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f9376f = new f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final g f9377g = new g(1.0f);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f9378h = new b();

        /* JADX INFO: renamed from: androidx.compose.ui.layout.c$a$a, reason: collision with other inner class name */
        public static final class C0147a implements c {
            @Override // androidx.compose.ui.layout.c
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
                float fB = androidx.compose.ui.layout.d.b(j10, j11);
                return m1.ScaleFactor(fB, fB);
            }
        }

        public static final class b implements c {
            @Override // androidx.compose.ui.layout.c
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
                return m1.ScaleFactor(androidx.compose.ui.layout.d.d(j10, j11), androidx.compose.ui.layout.d.a(j10, j11));
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.layout.c$a$c, reason: collision with other inner class name */
        public static final class C0148c implements c {
            @Override // androidx.compose.ui.layout.c
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
                float fA = androidx.compose.ui.layout.d.a(j10, j11);
                return m1.ScaleFactor(fA, fA);
            }
        }

        public static final class d implements c {
            @Override // androidx.compose.ui.layout.c
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
                float fD = androidx.compose.ui.layout.d.d(j10, j11);
                return m1.ScaleFactor(fD, fD);
            }
        }

        public static final class e implements c {
            @Override // androidx.compose.ui.layout.c
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
                float fC = androidx.compose.ui.layout.d.c(j10, j11);
                return m1.ScaleFactor(fC, fC);
            }
        }

        public static final class f implements c {
            @Override // androidx.compose.ui.layout.c
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
                if (z3.l.m6916getWidthimpl(j10) <= z3.l.m6916getWidthimpl(j11) && z3.l.m6913getHeightimpl(j10) <= z3.l.m6913getHeightimpl(j11)) {
                    return m1.ScaleFactor(1.0f, 1.0f);
                }
                float fC = androidx.compose.ui.layout.d.c(j10, j11);
                return m1.ScaleFactor(fC, fC);
            }
        }

        public static /* synthetic */ void getCrop$annotations() {
        }

        public static /* synthetic */ void getFillBounds$annotations() {
        }

        public static /* synthetic */ void getFillHeight$annotations() {
        }

        public static /* synthetic */ void getFillWidth$annotations() {
        }

        public static /* synthetic */ void getFit$annotations() {
        }

        public static /* synthetic */ void getInside$annotations() {
        }

        public static /* synthetic */ void getNone$annotations() {
        }

        @NotNull
        public final c getCrop() {
            return f9372b;
        }

        @NotNull
        public final c getFillBounds() {
            return f9378h;
        }

        @NotNull
        public final c getFillHeight() {
            return f9374d;
        }

        @NotNull
        public final c getFillWidth() {
            return f9375e;
        }

        @NotNull
        public final c getFit() {
            return f9373c;
        }

        @NotNull
        public final c getInside() {
            return f9376f;
        }

        @NotNull
        public final g getNone() {
            return f9377g;
        }
    }

    /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA, reason: not valid java name */
    long mo2992computeScaleFactorH7hwNQA(long j10, long j11);
}
