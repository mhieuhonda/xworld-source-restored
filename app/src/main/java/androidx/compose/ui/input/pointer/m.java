package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    @NotNull
    public static final m INSTANCE = new m();

    /* JADX INFO: renamed from: toRawOffset-dBAh8RU, reason: not valid java name */
    public final long m2867toRawOffsetdBAh8RU(@NotNull MotionEvent motionEvent, int i10) {
        return z3.g.Offset(motionEvent.getRawX(i10), motionEvent.getRawY(i10));
    }
}
