package androidx.compose.ui.layout;

import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s {
    int get(@NotNull a aVar);

    s getParentCoordinates();

    s getParentLayoutCoordinates();

    @NotNull
    Set<a> getProvidedAlignmentLines();

    /* JADX INFO: renamed from: getSize-YbymL2g */
    long mo2997getSizeYbymL2g();

    boolean isAttached();

    @NotNull
    z3.h localBoundingBoxOf(@NotNull s sVar, boolean z10);

    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    long mo2998localPositionOfR5De75A(@NotNull s sVar, long j10);

    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    long mo2999localToRootMKHz9U(long j10);

    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    long mo3000localToWindowMKHz9U(long j10);

    /* JADX INFO: renamed from: transformFrom-EL8BTi8 */
    void mo3001transformFromEL8BTi8(@NotNull s sVar, @NotNull float[] fArr);

    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    long mo3002windowToLocalMKHz9U(long j10);
}
