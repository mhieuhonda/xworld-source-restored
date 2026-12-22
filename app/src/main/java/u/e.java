package u;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ ArrayList f46613Suddo;

    public e(ArrayList arrayList) {
        this.f46613Suddo = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f46613Suddo;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            k0.e eVar = (k0.e) obj;
            eVar.Sudcatch.Sudif(eVar, 3, (Exception) null);
        }
    }
}
