package androidx.compose.ui.text;

import androidx.compose.ui.text.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final List a(List list, int i10, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            c.b bVar = (c.b) obj;
            if (AnnotatedStringKt.intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            c.b bVar2 = (c.b) arrayList.get(i13);
            if (i10 > bVar2.getStart() || bVar2.getEnd() > i11) {
                throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
            }
            arrayList2.add(new c.b(bVar2.getItem(), bVar2.getStart() - i10, bVar2.getEnd() - i10));
        }
        return arrayList2;
    }
}
