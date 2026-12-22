package o0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ c f33978Suddo;

    public b(c cVar) {
        this.f33978Suddo = cVar;
    }

    public final void Suddo(SparseArray sparseArray, List list, HashMap map) {
        ArrayList arrayList;
        HashMap map2;
        SparseArray sparseArray2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        k kVar = this.f33978Suddo.f33980Sudif;
        synchronized (kVar) {
            try {
                SparseArray sparseArray3 = kVar.f33992Suddo;
                if ((sparseArray3 == null || sparseArray3.size() <= 0) && (((arrayList = kVar.Sudtry) == null || arrayList.size() <= 0) && (((map2 = kVar.f33993Sudif) == null || map2.size() <= 0) && (((sparseArray2 = kVar.Sudint) == null || sparseArray2.size() <= 0) && ((arrayList2 = kVar.Sudnew) == null || arrayList2.size() <= 0))))) {
                    if (sparseArray != null && kVar.f33992Suddo != null) {
                        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                            kVar.f33992Suddo.put(sparseArray.keyAt(i10), (g) sparseArray.valueAt(i10));
                        }
                        if (kVar.Sudnew != null) {
                            int size = sparseArray.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                kVar.Sudnew.add(Integer.valueOf(((g) sparseArray.valueAt(i11)).f33986Suddo));
                            }
                            Collections.sort(kVar.Sudnew);
                        }
                    }
                    if (list != null && (arrayList3 = kVar.Sudtry) != null) {
                        arrayList3.addAll(list);
                    }
                    if (map != null && kVar.f33993Sudif != null) {
                        for (String str : map.keySet()) {
                            kVar.f33993Sudif.put(str, (String) map.get(str));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.b.run():void");
    }
}
