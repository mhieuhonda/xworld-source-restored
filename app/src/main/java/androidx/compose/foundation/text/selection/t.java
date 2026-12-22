package androidx.compose.foundation.text.selection;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f6383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f6384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SemanticsPropertyKey f6385c = new SemanticsPropertyKey("SelectionHandleInfo", null, 2, null);

    static {
        float f10 = 25;
        f6383a = o4.i.m5602constructorimpl(f10);
        f6384b = o4.i.m5602constructorimpl(f10);
    }

    /* JADX INFO: renamed from: getAdjustedCoordinates-k-4lQ0M, reason: not valid java name */
    public static final long m1004getAdjustedCoordinatesk4lQ0M(long j10) {
        return z3.g.Offset(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10) - 1.0f);
    }

    public static final float getHandleHeight() {
        return f6384b;
    }

    public static final float getHandleWidth() {
        return f6383a;
    }

    @NotNull
    public static final SemanticsPropertyKey getSelectionHandleInfoKey() {
        return f6385c;
    }
}
