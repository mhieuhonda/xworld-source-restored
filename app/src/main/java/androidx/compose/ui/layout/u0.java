package androidx.compose.ui.layout;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    public static final class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t0 f9415a;

        public a(t0 t0Var) {
            this.f9415a = t0Var;
        }

        @Override // androidx.compose.ui.layout.l0
        public int maxIntrinsicHeight(@NotNull p pVar, @NotNull List<? extends n> list, int i10) {
            return this.f9415a.maxIntrinsicHeight(pVar, androidx.compose.ui.node.r0.getChildrenOfVirtualChildren(pVar), i10);
        }

        @Override // androidx.compose.ui.layout.l0
        public int maxIntrinsicWidth(@NotNull p pVar, @NotNull List<? extends n> list, int i10) {
            return this.f9415a.maxIntrinsicWidth(pVar, androidx.compose.ui.node.r0.getChildrenOfVirtualChildren(pVar), i10);
        }

        @Override // androidx.compose.ui.layout.l0
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        public m0 mo183measure3p2s80s(@NotNull o0 o0Var, @NotNull List<? extends j0> list, long j10) {
            return this.f9415a.mo1313measure3p2s80s(o0Var, androidx.compose.ui.node.r0.getChildrenOfVirtualChildren(o0Var), j10);
        }

        @Override // androidx.compose.ui.layout.l0
        public int minIntrinsicHeight(@NotNull p pVar, @NotNull List<? extends n> list, int i10) {
            return this.f9415a.minIntrinsicHeight(pVar, androidx.compose.ui.node.r0.getChildrenOfVirtualChildren(pVar), i10);
        }

        @Override // androidx.compose.ui.layout.l0
        public int minIntrinsicWidth(@NotNull p pVar, @NotNull List<? extends n> list, int i10) {
            return this.f9415a.minIntrinsicWidth(pVar, androidx.compose.ui.node.r0.getChildrenOfVirtualChildren(pVar), i10);
        }
    }

    @NotNull
    public static final l0 createMeasurePolicy(@NotNull t0 t0Var) {
        return new a(t0Var);
    }
}
