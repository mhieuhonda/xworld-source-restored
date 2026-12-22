package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o5 {
    @NotNull
    /* JADX INFO: renamed from: BlurEffect-3YTHUZs, reason: not valid java name */
    public static final p1 m2662BlurEffect3YTHUZs(float f10, float f11, int i10) {
        return new p1(null, f10, f11, i10, null);
    }

    /* JADX INFO: renamed from: BlurEffect-3YTHUZs$default, reason: not valid java name */
    public static /* synthetic */ p1 m2663BlurEffect3YTHUZs$default(float f10, float f11, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = f6.Companion.m2480getClamp3opZhB0();
        }
        return m2662BlurEffect3YTHUZs(f10, f11, i10);
    }

    @NotNull
    public static final w4 OffsetEffect(float f10, float f11) {
        return new w4(null, z3.g.Offset(f10, f11), null);
    }
}
