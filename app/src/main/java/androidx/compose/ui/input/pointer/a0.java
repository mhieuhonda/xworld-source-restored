package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.r f9155a = new androidx.collection.r(0, 1, null);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f9158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f9159d;

        public /* synthetic */ a(long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, j11, z10, i10);
        }

        public final boolean getDown() {
            return this.f9158c;
        }

        /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
        public final long m2835getPositionOnScreenF1C5BW0() {
            return this.f9157b;
        }

        /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
        public final int m2836getTypeT8wyACA() {
            return this.f9159d;
        }

        public final long getUptime() {
            return this.f9156a;
        }

        public a(long j10, long j11, boolean z10, int i10) {
            this.f9156a = j10;
            this.f9157b = j11;
            this.f9158c = z10;
            this.f9159d = i10;
        }
    }

    public final void clear() {
        this.f9155a.clear();
    }

    @NotNull
    public final i produce(@NotNull b0 b0Var, @NotNull n0 n0Var) {
        long uptime;
        boolean down;
        long jMo2881screenToLocalMKHz9U;
        androidx.collection.r rVar = new androidx.collection.r(b0Var.getPointers().size());
        List<c0> pointers = b0Var.getPointers();
        int size = pointers.size();
        for (int i10 = 0; i10 < size; i10++) {
            c0 c0Var = pointers.get(i10);
            a aVar = (a) this.f9155a.get(c0Var.m2845getIdJ3iCeTQ());
            if (aVar == null) {
                down = false;
                uptime = c0Var.getUptime();
                jMo2881screenToLocalMKHz9U = c0Var.m2847getPositionF1C5BW0();
            } else {
                uptime = aVar.getUptime();
                down = aVar.getDown();
                jMo2881screenToLocalMKHz9U = n0Var.mo2881screenToLocalMKHz9U(aVar.m2835getPositionOnScreenF1C5BW0());
            }
            rVar.put(c0Var.m2845getIdJ3iCeTQ(), new z(c0Var.m2845getIdJ3iCeTQ(), c0Var.getUptime(), c0Var.m2847getPositionF1C5BW0(), c0Var.getDown(), c0Var.getPressure(), uptime, jMo2881screenToLocalMKHz9U, down, false, c0Var.m2850getTypeT8wyACA(), c0Var.getHistorical(), c0Var.m2849getScrollDeltaF1C5BW0(), c0Var.m2846getOriginalEventPositionF1C5BW0(), null));
            if (c0Var.getDown()) {
                this.f9155a.put(c0Var.m2845getIdJ3iCeTQ(), new a(c0Var.getUptime(), c0Var.m2848getPositionOnScreenF1C5BW0(), c0Var.getDown(), c0Var.m2850getTypeT8wyACA(), null));
            } else {
                this.f9155a.remove(c0Var.m2845getIdJ3iCeTQ());
            }
        }
        return new i(rVar, b0Var);
    }
}
