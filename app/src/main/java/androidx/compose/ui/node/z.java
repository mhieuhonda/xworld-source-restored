package androidx.compose.ui.node;

import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class z {

    public static final class a implements NodeMeasuringIntrinsics.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a0 f9698a;

        public a(a0 a0Var) {
            this.f9698a = a0Var;
        }

        @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.c
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.m0 mo2974measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
            return this.f9698a.mo214measure3p2s80s(o0Var, j0Var, j10);
        }
    }

    public static final class b implements NodeMeasuringIntrinsics.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a0 f9699a;

        public b(a0 a0Var) {
            this.f9699a = a0Var;
        }

        @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.c
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.m0 mo2974measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
            return this.f9699a.mo214measure3p2s80s(o0Var, j0Var, j10);
        }
    }

    public static final class c implements NodeMeasuringIntrinsics.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a0 f9700a;

        public c(a0 a0Var) {
            this.f9700a = a0Var;
        }

        @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.c
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.m0 mo2974measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
            return this.f9700a.mo214measure3p2s80s(o0Var, j0Var, j10);
        }
    }

    public static final class d implements NodeMeasuringIntrinsics.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a0 f9701a;

        public d(a0 a0Var) {
            this.f9701a = a0Var;
        }

        @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.c
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.m0 mo2974measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
            return this.f9701a.mo214measure3p2s80s(o0Var, j0Var, j10);
        }
    }

    public static int a(a0 a0Var, androidx.compose.ui.layout.p pVar, androidx.compose.ui.layout.n nVar, int i10) {
        return NodeMeasuringIntrinsics.INSTANCE.maxHeight$ui_release(new a(a0Var), pVar, nVar, i10);
    }

    public static int b(a0 a0Var, androidx.compose.ui.layout.p pVar, androidx.compose.ui.layout.n nVar, int i10) {
        return NodeMeasuringIntrinsics.INSTANCE.maxWidth$ui_release(new b(a0Var), pVar, nVar, i10);
    }

    public static int c(a0 a0Var, androidx.compose.ui.layout.p pVar, androidx.compose.ui.layout.n nVar, int i10) {
        return NodeMeasuringIntrinsics.INSTANCE.minHeight$ui_release(new c(a0Var), pVar, nVar, i10);
    }

    public static int d(a0 a0Var, androidx.compose.ui.layout.p pVar, androidx.compose.ui.layout.n nVar, int i10) {
        return NodeMeasuringIntrinsics.INSTANCE.minWidth$ui_release(new d(a0Var), pVar, nVar, i10);
    }
}
