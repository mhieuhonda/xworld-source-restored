package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    public static final ub.n a(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMaxHeight() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMaxHeight();
    }

    public static final ub.n b(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMaxWidth() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMaxWidth();
    }

    public static final ub.n c(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMinHeight() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMinHeight();
    }

    public static final ub.n d(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMinWidth() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMinWidth();
    }

    public static final int e(List list, Function2 function2, Function2 function22, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.n nVar = (androidx.compose.ui.layout.n) list.get(i12);
            float weight = getWeight(getRowColumnParentData(nVar));
            if (weight == 0.0f) {
                int iMin2 = Math.min(((Number) function2.invoke(nVar, Integer.MAX_VALUE)).intValue(), i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, ((Number) function22.invoke(nVar, Integer.valueOf(iMin2))).intValue());
            } else if (weight > 0.0f) {
                f10 += weight;
            }
        }
        int iRoundToInt = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : vb.d.roundToInt(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.n nVar2 = (androidx.compose.ui.layout.n) list.get(i13);
            float weight2 = getWeight(getRowColumnParentData(nVar2));
            if (weight2 > 0.0f) {
                iMax = Math.max(iMax, ((Number) function22.invoke(nVar2, Integer.valueOf(iRoundToInt != Integer.MAX_VALUE ? vb.d.roundToInt(iRoundToInt * weight2) : Integer.MAX_VALUE))).intValue());
            }
        }
        return iMax;
    }

    public static final int f(List list, Function2 function2, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.n nVar = (androidx.compose.ui.layout.n) list.get(i13);
            float weight = getWeight(getRowColumnParentData(nVar));
            int iIntValue = ((Number) function2.invoke(nVar, Integer.valueOf(i10))).intValue();
            if (weight == 0.0f) {
                i12 += iIntValue;
            } else if (weight > 0.0f) {
                f10 += weight;
                iMax = Math.max(iMax, vb.d.roundToInt(iIntValue / weight));
            }
        }
        return vb.d.roundToInt(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public static final int g(List list, Function2 function2, Function2 function22, int i10, int i11, LayoutOrientation layoutOrientation, LayoutOrientation layoutOrientation2) {
        return layoutOrientation == layoutOrientation2 ? f(list, function2, i10, i11) : e(list, function22, function2, i10, i11);
    }

    public static final s getCrossAxisAlignment(p0 p0Var) {
        if (p0Var != null) {
            return p0Var.getCrossAxisAlignment();
        }
        return null;
    }

    public static final boolean getFill(p0 p0Var) {
        if (p0Var != null) {
            return p0Var.getFill();
        }
        return true;
    }

    public static final p0 getRowColumnParentData(@NotNull androidx.compose.ui.layout.n nVar) {
        Object parentData = nVar.getParentData();
        if (parentData instanceof p0) {
            return (p0) parentData;
        }
        return null;
    }

    public static final float getWeight(p0 p0Var) {
        if (p0Var != null) {
            return p0Var.getWeight();
        }
        return 0.0f;
    }

    public static final boolean isRelative(p0 p0Var) {
        s crossAxisAlignment = getCrossAxisAlignment(p0Var);
        if (crossAxisAlignment != null) {
            return crossAxisAlignment.isRelative$foundation_layout_release();
        }
        return false;
    }
}
