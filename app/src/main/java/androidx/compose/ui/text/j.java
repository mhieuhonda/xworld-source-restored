package androidx.compose.ui.text;

import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.t1;
import androidx.compose.ui.graphics.x5;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface j {
    /* JADX INFO: renamed from: fillBoundingBoxes-8ffj60Q */
    void mo3264fillBoundingBoxes8ffj60Q(long j10, @NotNull float[] fArr, int i10);

    @NotNull
    ResolvedTextDirection getBidiRunDirection(int i10);

    @NotNull
    z3.h getBoundingBox(int i10);

    @NotNull
    z3.h getCursorRect(int i10);

    boolean getDidExceedMaxLines();

    float getFirstBaseline();

    float getHeight();

    float getHorizontalPosition(int i10, boolean z10);

    float getLastBaseline();

    float getLineBottom(int i10);

    int getLineCount();

    int getLineEnd(int i10, boolean z10);

    int getLineForOffset(int i10);

    int getLineForVerticalPosition(float f10);

    float getLineHeight(int i10);

    float getLineLeft(int i10);

    float getLineRight(int i10);

    int getLineStart(int i10);

    float getLineTop(int i10);

    float getLineWidth(int i10);

    float getMaxIntrinsicWidth();

    float getMinIntrinsicWidth();

    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M */
    int mo3266getOffsetForPositionk4lQ0M(long j10);

    @NotNull
    ResolvedTextDirection getParagraphDirection(int i10);

    @NotNull
    c5 getPathForRange(int i10, int i11);

    @NotNull
    List<z3.h> getPlaceholderRects();

    float getWidth();

    /* JADX INFO: renamed from: getWordBoundary--jx7JFs */
    long mo3267getWordBoundaryjx7JFs(int i10);

    boolean isLineEllipsized(int i10);

    /* JADX INFO: renamed from: paint-LG529CI */
    void mo3268paintLG529CI(@NotNull t1 t1Var, long j10, x5 x5Var, androidx.compose.ui.text.style.j jVar, a4.j jVar2, int i10);

    /* JADX INFO: renamed from: paint-RPmYEkk */
    void mo3269paintRPmYEkk(@NotNull t1 t1Var, long j10, x5 x5Var, androidx.compose.ui.text.style.j jVar);

    /* JADX INFO: renamed from: paint-hn5TExg */
    void mo3270painthn5TExg(@NotNull t1 t1Var, @NotNull q1 q1Var, float f10, x5 x5Var, androidx.compose.ui.text.style.j jVar, a4.j jVar2, int i10);
}
