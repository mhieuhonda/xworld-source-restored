package a4;

import androidx.compose.ui.graphics.t1;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    @NotNull
    t1 getCanvas();

    @NotNull
    o4.e getDensity();

    @NotNull
    LayoutDirection getLayoutDirection();

    /* JADX INFO: renamed from: getSize-NH-jbRc */
    long mo39getSizeNHjbRc();

    @NotNull
    l getTransform();

    void setCanvas(@NotNull t1 t1Var);

    void setDensity(@NotNull o4.e eVar);

    void setLayoutDirection(@NotNull LayoutDirection layoutDirection);

    /* JADX INFO: renamed from: setSize-uvyYCjk */
    void mo40setSizeuvyYCjk(long j10);
}
