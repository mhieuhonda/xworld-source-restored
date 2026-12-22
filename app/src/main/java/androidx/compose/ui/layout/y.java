package androidx.compose.ui.layout;

import androidx.compose.ui.platform.n5;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface y {
    @NotNull
    s getCoordinates();

    @NotNull
    o4.e getDensity();

    int getHeight();

    @NotNull
    LayoutDirection getLayoutDirection();

    @NotNull
    List<r0> getModifierInfo();

    y getParentInfo();

    int getSemanticsId();

    @NotNull
    n5 getViewConfiguration();

    int getWidth();

    boolean isAttached();

    boolean isDeactivated();

    boolean isPlaced();
}
