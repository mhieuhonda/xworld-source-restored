package androidx.compose.foundation.text.selection;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface j {
    void appendSelectableInfoToBuilder(@NotNull v vVar);

    @NotNull
    z3.h getBoundingBox(int i10);

    float getCenterYForOffset(int i10);

    /* JADX INFO: renamed from: getHandlePosition-dBAh8RU */
    long mo996getHandlePositiondBAh8RU(@NotNull l lVar, boolean z10);

    int getLastVisibleOffset();

    androidx.compose.ui.layout.s getLayoutCoordinates();

    float getLineLeft(int i10);

    float getLineRight(int i10);

    /* JADX INFO: renamed from: getRangeOfLineContaining--jx7JFs */
    long mo997getRangeOfLineContainingjx7JFs(int i10);

    l getSelectAllSelection();

    long getSelectableId();

    @NotNull
    androidx.compose.ui.text.c getText();
}
