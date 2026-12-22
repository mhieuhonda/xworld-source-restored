package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.l;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z3.h f6397a = new z3.h(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final List a(List list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : f0.listOf(p0.first(list), p0.last(list));
    }

    public static final long b(SelectionManager selectionManager, long j10, l.a aVar) {
        float fCoerceIn;
        j anchorSelectable$foundation_release = selectionManager.getAnchorSelectable$foundation_release(aVar);
        if (anchorSelectable$foundation_release == null) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        androidx.compose.ui.layout.s containerLayoutCoordinates = selectionManager.getContainerLayoutCoordinates();
        if (containerLayoutCoordinates == null) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        androidx.compose.ui.layout.s layoutCoordinates = anchorSelectable$foundation_release.getLayoutCoordinates();
        if (layoutCoordinates == null) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        int offset = aVar.getOffset();
        if (offset > anchorSelectable$foundation_release.getLastVisibleOffset()) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        z3.f fVarM956getCurrentDragPosition_m7T9E = selectionManager.m956getCurrentDragPosition_m7T9E();
        Intrinsics.checkNotNull(fVarM956getCurrentDragPosition_m7T9E);
        float fM6847getXimpl = z3.f.m6847getXimpl(layoutCoordinates.mo2998localPositionOfR5De75A(containerLayoutCoordinates, fVarM956getCurrentDragPosition_m7T9E.m6857unboximpl()));
        long jMo997getRangeOfLineContainingjx7JFs = anchorSelectable$foundation_release.mo997getRangeOfLineContainingjx7JFs(offset);
        if (androidx.compose.ui.text.d0.m3322getCollapsedimpl(jMo997getRangeOfLineContainingjx7JFs)) {
            fCoerceIn = anchorSelectable$foundation_release.getLineLeft(offset);
        } else {
            float lineLeft = anchorSelectable$foundation_release.getLineLeft(androidx.compose.ui.text.d0.m3328getStartimpl(jMo997getRangeOfLineContainingjx7JFs));
            float lineRight = anchorSelectable$foundation_release.getLineRight(androidx.compose.ui.text.d0.m3323getEndimpl(jMo997getRangeOfLineContainingjx7JFs) - 1);
            fCoerceIn = kotlin.ranges.f.coerceIn(fM6847getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
        }
        if (fCoerceIn == -1.0f) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        if (Math.abs(fM6847getXimpl - fCoerceIn) > o4.u.m5762getWidthimpl(j10) / 2) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        float centerYForOffset = anchorSelectable$foundation_release.getCenterYForOffset(offset);
        return centerYForOffset == -1.0f ? z3.f.Companion.m6862getUnspecifiedF1C5BW0() : containerLayoutCoordinates.mo2998localPositionOfR5De75A(layoutCoordinates, z3.g.Offset(fCoerceIn, centerYForOffset));
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m1007calculateSelectionMagnifierCenterAndroidO0kMr_c(@NotNull SelectionManager selectionManager, long j10) {
        l selection = selectionManager.getSelection();
        if (selection == null) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        Handle draggingHandle = selectionManager.getDraggingHandle();
        int i10 = draggingHandle == null ? -1 : a.$EnumSwitchMapping$0[draggingHandle.ordinal()];
        if (i10 == -1) {
            return z3.f.Companion.m6862getUnspecifiedF1C5BW0();
        }
        if (i10 == 1) {
            return b(selectionManager, j10, selection.getStart());
        }
        if (i10 == 2) {
            return b(selectionManager, j10, selection.getEnd());
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("SelectionContainer does not support cursor");
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    public static final boolean m1008containsInclusiveUv8p0NA(@NotNull z3.h hVar, long j10) {
        float left = hVar.getLeft();
        float right = hVar.getRight();
        float fM6847getXimpl = z3.f.m6847getXimpl(j10);
        if (left > fM6847getXimpl || fM6847getXimpl > right) {
            return false;
        }
        float top = hVar.getTop();
        float bottom = hVar.getBottom();
        float fM6848getYimpl = z3.f.m6848getYimpl(j10);
        return top <= fM6848getYimpl && fM6848getYimpl <= bottom;
    }

    @NotNull
    public static final z3.h getSelectedRegionRect(@NotNull List<? extends Pair<? extends j, l>> list, @NotNull androidx.compose.ui.layout.s sVar) {
        int i10;
        androidx.compose.ui.layout.s layoutCoordinates;
        int[] iArr;
        if (list.isEmpty()) {
            return f6397a;
        }
        z3.h hVar = f6397a;
        float fComponent1 = hVar.component1();
        float fComponent2 = hVar.component2();
        float fComponent3 = hVar.component3();
        float fComponent4 = hVar.component4();
        int size = list.size();
        char c10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Pair<? extends j, l> pair = list.get(i11);
            j jVarComponent1 = pair.component1();
            l lVarComponent2 = pair.component2();
            int offset = lVarComponent2.getStart().getOffset();
            int offset2 = lVarComponent2.getEnd().getOffset();
            if (offset == offset2 || (layoutCoordinates = jVarComponent1.getLayoutCoordinates()) == null) {
                i10 = size;
            } else {
                int iMin = Math.min(offset, offset2);
                int iMax = Math.max(offset, offset2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c10] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c10] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                z3.h hVar2 = f6397a;
                float fComponent12 = hVar2.component1();
                float fComponent22 = hVar2.component2();
                float fComponent32 = hVar2.component3();
                float fComponent42 = hVar2.component4();
                int length = iArr.length;
                i10 = size;
                int i12 = 0;
                while (i12 < length) {
                    int i13 = i12;
                    z3.h boundingBox = jVarComponent1.getBoundingBox(iArr[i13]);
                    fComponent12 = Math.min(fComponent12, boundingBox.getLeft());
                    fComponent22 = Math.min(fComponent22, boundingBox.getTop());
                    fComponent32 = Math.max(fComponent32, boundingBox.getRight());
                    fComponent42 = Math.max(fComponent42, boundingBox.getBottom());
                    i12 = i13 + 1;
                }
                long jOffset = z3.g.Offset(fComponent12, fComponent22);
                long jOffset2 = z3.g.Offset(fComponent32, fComponent42);
                long jMo2998localPositionOfR5De75A = sVar.mo2998localPositionOfR5De75A(layoutCoordinates, jOffset);
                long jMo2998localPositionOfR5De75A2 = sVar.mo2998localPositionOfR5De75A(layoutCoordinates, jOffset2);
                fComponent1 = Math.min(fComponent1, z3.f.m6847getXimpl(jMo2998localPositionOfR5De75A));
                fComponent2 = Math.min(fComponent2, z3.f.m6848getYimpl(jMo2998localPositionOfR5De75A));
                fComponent3 = Math.max(fComponent3, z3.f.m6847getXimpl(jMo2998localPositionOfR5De75A2));
                fComponent4 = Math.max(fComponent4, z3.f.m6848getYimpl(jMo2998localPositionOfR5De75A2));
            }
            i11++;
            size = i10;
            c10 = 0;
        }
        return new z3.h(fComponent1, fComponent2, fComponent3, fComponent4);
    }

    public static final l merge(l lVar, l lVar2) {
        l lVarMerge;
        return (lVar == null || (lVarMerge = lVar.merge(lVar2)) == null) ? lVar2 : lVarMerge;
    }

    @NotNull
    public static final z3.h visibleBounds(@NotNull androidx.compose.ui.layout.s sVar) {
        z3.h hVarBoundsInWindow = androidx.compose.ui.layout.t.boundsInWindow(sVar);
        return z3.i.m6885Rect0a9Yr6o(sVar.mo3002windowToLocalMKHz9U(hVarBoundsInWindow.m6882getTopLeftF1C5BW0()), sVar.mo3002windowToLocalMKHz9U(hVarBoundsInWindow.m6876getBottomRightF1C5BW0()));
    }
}
