package i1;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public e1.b f25589Suddo;

    public final void Suddo(k0.e eVar, int i10, Exception exc, b bVar) {
        k0.a aVar = ((e) bVar).Sudnew;
        if (aVar != null) {
            synchronized (aVar) {
                SystemClock.uptimeMillis();
            }
        }
        e1.b bVar2 = this.f25589Suddo;
        if (bVar2 != null) {
            bVar2.Suddo(eVar, i10, exc);
        }
    }
}
