package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final int getMainAxisViewportSize(@NotNull l lVar) {
        return lVar.getOrientation() == Orientation.Vertical ? o4.u.m5761getHeightimpl(lVar.mo802getViewportSizeYbymL2g()) : o4.u.m5762getWidthimpl(lVar.mo802getViewportSizeYbymL2g());
    }

    public static /* synthetic */ void getMainAxisViewportSize$annotations(l lVar) {
    }
}
