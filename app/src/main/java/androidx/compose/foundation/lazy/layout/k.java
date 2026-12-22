package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    @NotNull
    public static final List<Integer> calculateLazyLayoutPinnedIndices(@NotNull n nVar, @NotNull w wVar, @NotNull g gVar) {
        if (!gVar.hasIntervals() && wVar.isEmpty()) {
            return f0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        IntRange intRange = gVar.hasIntervals() ? new IntRange(gVar.getStart(), Math.min(gVar.getEnd(), nVar.getItemCount() - 1)) : IntRange.INSTANCE.getEMPTY();
        int size = wVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            w.a aVar = (w.a) wVar.get(i10);
            int iFindIndexByKey = o.findIndexByKey(nVar, aVar.getKey(), aVar.getIndex());
            int first = intRange.getFirst();
            if ((iFindIndexByKey > intRange.getLast() || first > iFindIndexByKey) && iFindIndexByKey >= 0 && iFindIndexByKey < nVar.getItemCount()) {
                arrayList.add(Integer.valueOf(iFindIndexByKey));
            }
        }
        int first2 = intRange.getFirst();
        int last = intRange.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
