package androidx.compose.foundation.gestures.snapping;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final float calculateDistanceToDesiredSnapPosition(int i10, int i11, int i12, int i13, int i14, int i15, @NotNull j jVar) {
        return i14 - jVar.position(i10, i13, i11, i12, i15);
    }
}
