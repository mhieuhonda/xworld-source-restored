package androidx.compose.material3;

import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public static final int $stable = 0;

    @NotNull
    public static final b2 INSTANCE = new b2();

    public interface a {
        /* JADX INFO: renamed from: position-95KtPRI, reason: not valid java name */
        int mo1553position95KtPRI(@NotNull o4.s sVar, long j10, int i10, @NotNull LayoutDirection layoutDirection);
    }

    public interface b {
        /* JADX INFO: renamed from: position-JVtK1S4, reason: not valid java name */
        int mo1554positionJVtK1S4(@NotNull o4.s sVar, long j10, int i10);
    }

    public static /* synthetic */ b bottomToAnchorTop$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.bottomToAnchorTop(i10);
    }

    public static /* synthetic */ b bottomToWindowBottom$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.bottomToWindowBottom(i10);
    }

    public static /* synthetic */ b centerToAnchorTop$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.centerToAnchorTop(i10);
    }

    public static /* synthetic */ a endToAnchorEnd$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.endToAnchorEnd(i10);
    }

    public static /* synthetic */ a leftToWindowLeft$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.leftToWindowLeft(i10);
    }

    public static /* synthetic */ a rightToWindowRight$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.rightToWindowRight(i10);
    }

    public static /* synthetic */ a startToAnchorStart$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.startToAnchorStart(i10);
    }

    public static /* synthetic */ b topToAnchorBottom$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.topToAnchorBottom(i10);
    }

    public static /* synthetic */ b topToWindowTop$default(b2 b2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return b2Var.topToWindowTop(i10);
    }

    @NotNull
    public final b bottomToAnchorTop(int i10) {
        c.a aVar = androidx.compose.ui.c.Companion;
        return new e(aVar.getBottom(), aVar.getTop(), i10);
    }

    @NotNull
    public final b bottomToWindowBottom(int i10) {
        return new k4(androidx.compose.ui.c.Companion.getBottom(), i10);
    }

    @NotNull
    public final b centerToAnchorTop(int i10) {
        c.a aVar = androidx.compose.ui.c.Companion;
        return new e(aVar.getCenterVertically(), aVar.getTop(), i10);
    }

    @NotNull
    public final a endToAnchorEnd(int i10) {
        c.a aVar = androidx.compose.ui.c.Companion;
        return new d(aVar.getEnd(), aVar.getEnd(), i10);
    }

    @NotNull
    public final a leftToWindowLeft(int i10) {
        return new j4(androidx.compose.ui.a.INSTANCE.getLeft(), i10);
    }

    @NotNull
    public final a rightToWindowRight(int i10) {
        return new j4(androidx.compose.ui.a.INSTANCE.getRight(), i10);
    }

    @NotNull
    public final a startToAnchorStart(int i10) {
        c.a aVar = androidx.compose.ui.c.Companion;
        return new d(aVar.getStart(), aVar.getStart(), i10);
    }

    @NotNull
    public final b topToAnchorBottom(int i10) {
        c.a aVar = androidx.compose.ui.c.Companion;
        return new e(aVar.getTop(), aVar.getBottom(), i10);
    }

    @NotNull
    public final b topToWindowTop(int i10) {
        return new k4(androidx.compose.ui.c.Companion.getTop(), i10);
    }
}
