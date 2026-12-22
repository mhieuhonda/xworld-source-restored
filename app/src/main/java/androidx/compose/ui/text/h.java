package androidx.compose.ui.text;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    public static final int findParagraphByIndex(@NotNull List<k> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            k kVar = list.get(i12);
            byte b10 = kVar.getStartIndex() > i10 ? (byte) 1 : kVar.getEndIndex() <= i10 ? (byte) -1 : (byte) 0;
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int findParagraphByLineIndex(@NotNull List<k> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            k kVar = list.get(i12);
            byte b10 = kVar.getStartLineIndex() > i10 ? (byte) 1 : kVar.getEndLineIndex() <= i10 ? (byte) -1 : (byte) 0;
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int findParagraphByY(@NotNull List<k> list, float f10) {
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            k kVar = list.get(i11);
            byte b10 = kVar.getTop() > f10 ? (byte) 1 : kVar.getBottom() <= f10 ? (byte) -1 : (byte) 0;
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: findParagraphsByRange-Sb-Bc2M, reason: not valid java name */
    public static final void m3460findParagraphsByRangeSbBc2M(@NotNull List<k> list, long j10, @NotNull Function1<? super k, Unit> function1) {
        int size = list.size();
        for (int iFindParagraphByIndex = findParagraphByIndex(list, d0.m3326getMinimpl(j10)); iFindParagraphByIndex < size; iFindParagraphByIndex++) {
            k kVar = list.get(iFindParagraphByIndex);
            if (kVar.getStartIndex() >= d0.m3325getMaximpl(j10)) {
                return;
            }
            if (kVar.getStartIndex() != kVar.getEndIndex()) {
                function1.invoke(kVar);
            }
        }
    }
}
