package androidx.work;

import androidx.annotation.NonNull;
import androidx.work.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class OverwritingInputMerger extends h {
    @Override // androidx.work.h
    @NonNull
    public d merge(@NonNull List<d> list) {
        d.a aVar = new d.a();
        HashMap map = new HashMap();
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            map.putAll(it.next().getKeyValueMap());
        }
        aVar.putAll(map);
        return aVar.build();
    }
}
