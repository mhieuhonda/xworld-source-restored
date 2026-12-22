package androidx.compose.ui.node;

import androidx.compose.ui.graphics.m4;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class NodeMeasuringIntrinsics {
    public static final int $stable = 0;

    @NotNull
    public static final NodeMeasuringIntrinsics INSTANCE = new NodeMeasuringIntrinsics();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/node/NodeMeasuringIntrinsics$IntrinsicMinMax;", "", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum IntrinsicMinMax {
        Min,
        Max
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/node/NodeMeasuringIntrinsics$IntrinsicWidthHeight;", "", "(Ljava/lang/String;I)V", HttpHeaders.WIDTH, "Height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum IntrinsicWidthHeight {
        Width,
        Height
    }

    public static final class a implements androidx.compose.ui.layout.j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.compose.ui.layout.n f9591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IntrinsicMinMax f9592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IntrinsicWidthHeight f9593c;

        public a(@NotNull androidx.compose.ui.layout.n nVar, @NotNull IntrinsicMinMax intrinsicMinMax, @NotNull IntrinsicWidthHeight intrinsicWidthHeight) {
            this.f9591a = nVar;
            this.f9592b = intrinsicMinMax;
            this.f9593c = intrinsicWidthHeight;
        }

        @NotNull
        public final androidx.compose.ui.layout.n getMeasurable() {
            return this.f9591a;
        }

        @NotNull
        public final IntrinsicMinMax getMinMax() {
            return this.f9592b;
        }

        @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
        public Object getParentData() {
            return this.f9591a.getParentData();
        }

        @NotNull
        public final IntrinsicWidthHeight getWidthHeight() {
            return this.f9593c;
        }

        @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
        public int maxIntrinsicHeight(int i10) {
            return this.f9591a.maxIntrinsicHeight(i10);
        }

        @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
        public int maxIntrinsicWidth(int i10) {
            return this.f9591a.maxIntrinsicWidth(i10);
        }

        @Override // androidx.compose.ui.layout.j0
        @NotNull
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public androidx.compose.ui.layout.h1 mo2969measureBRTryo0(long j10) {
            if (this.f9593c == IntrinsicWidthHeight.Width) {
                return new b(this.f9592b == IntrinsicMinMax.Max ? this.f9591a.maxIntrinsicWidth(o4.b.m5581getMaxHeightimpl(j10)) : this.f9591a.minIntrinsicWidth(o4.b.m5581getMaxHeightimpl(j10)), o4.b.m5581getMaxHeightimpl(j10));
            }
            return new b(o4.b.m5582getMaxWidthimpl(j10), this.f9592b == IntrinsicMinMax.Max ? this.f9591a.maxIntrinsicHeight(o4.b.m5582getMaxWidthimpl(j10)) : this.f9591a.minIntrinsicHeight(o4.b.m5582getMaxWidthimpl(j10)));
        }

        @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
        public int minIntrinsicHeight(int i10) {
            return this.f9591a.minIntrinsicHeight(i10);
        }

        @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
        public int minIntrinsicWidth(int i10) {
            return this.f9591a.minIntrinsicWidth(i10);
        }
    }

    public static final class b extends androidx.compose.ui.layout.h1 {
        public b(int i10, int i11) {
            m3008setMeasuredSizeozmzZPI(o4.v.IntSize(i10, i11));
        }

        @Override // androidx.compose.ui.layout.h1, androidx.compose.ui.layout.q0
        public int get(@NotNull androidx.compose.ui.layout.a aVar) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.compose.ui.layout.h1, androidx.compose.ui.layout.q0, androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
        public /* bridge */ /* synthetic */ Object getParentData() {
            return androidx.compose.ui.layout.p0.a(this);
        }

        @Override // androidx.compose.ui.layout.h1
        /* JADX INFO: renamed from: placeAt-f8xVGno */
        public void mo2970placeAtf8xVGno(long j10, float f10, Function1<? super m4, Unit> function1) {
        }
    }

    public interface c {
        @NotNull
        /* JADX INFO: renamed from: measure-3p2s80s */
        androidx.compose.ui.layout.m0 mo2974measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10);
    }

    public final int maxHeight$ui_release(@NotNull c cVar, @NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return cVar.mo2974measure3p2s80s(new androidx.compose.ui.layout.q(pVar, pVar.getLayoutDirection()), new a(nVar, IntrinsicMinMax.Max, IntrinsicWidthHeight.Height), o4.c.Constraints$default(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int maxWidth$ui_release(@NotNull c cVar, @NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return cVar.mo2974measure3p2s80s(new androidx.compose.ui.layout.q(pVar, pVar.getLayoutDirection()), new a(nVar, IntrinsicMinMax.Max, IntrinsicWidthHeight.Width), o4.c.Constraints$default(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int minHeight$ui_release(@NotNull c cVar, @NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return cVar.mo2974measure3p2s80s(new androidx.compose.ui.layout.q(pVar, pVar.getLayoutDirection()), new a(nVar, IntrinsicMinMax.Min, IntrinsicWidthHeight.Height), o4.c.Constraints$default(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int minWidth$ui_release(@NotNull c cVar, @NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return cVar.mo2974measure3p2s80s(new androidx.compose.ui.layout.q(pVar, pVar.getLayoutDirection()), new a(nVar, IntrinsicMinMax.Min, IntrinsicWidthHeight.Width), o4.c.Constraints$default(0, 0, 0, i10, 7, null)).getWidth();
    }
}
