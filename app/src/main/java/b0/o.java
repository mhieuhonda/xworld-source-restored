package b0;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class o extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final d f16053Suddo;

    public o(d dVar) {
        super(dVar, null);
        this.f16053Suddo = dVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = this.f16053Suddo;
        int i10 = dVar.Sudfinal;
        d dVar2 = ((o) obj).f16053Suddo;
        int i11 = dVar2.Sudfinal;
        return i10 == i11 ? dVar.f16034Suddo - dVar2.f16034Suddo : i0.Suddo(i11) - i0.Suddo(i10);
    }
}
