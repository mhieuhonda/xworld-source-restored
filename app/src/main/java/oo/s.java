package oo;

import tech.sud.gip.core.ISudFSMStateHandle;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements ISudFSMStateHandle {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final d1.a f34407Suddo;
    public final /* synthetic */ u Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final g1.c f34408Sudif;

    public s(u uVar, d1.a aVar, g1.c cVar) {
        this.Sudfor = uVar;
        this.f34407Suddo = aVar;
        this.f34408Sudif = cVar;
    }

    @Override // tech.sud.gip.core.ISudFSMStateHandle
    public final void failure(String str) {
        this.f34407Suddo.failure(str);
        g1.c cVar = this.f34408Sudif;
        long jCurrentTimeMillis = System.currentTimeMillis();
        cVar.Sudfor = jCurrentTimeMillis;
        cVar.Sudint = jCurrentTimeMillis - cVar.f24969Sudif;
        this.Sudfor.Suddo(this.f34408Sudif);
    }

    @Override // tech.sud.gip.core.ISudFSMStateHandle
    public final void success(String str) {
        this.f34407Suddo.success(str);
        g1.c cVar = this.f34408Sudif;
        long jCurrentTimeMillis = System.currentTimeMillis();
        cVar.Sudfor = jCurrentTimeMillis;
        cVar.Sudint = jCurrentTimeMillis - cVar.f24969Sudif;
        this.Sudfor.Suddo(this.f34408Sudif);
    }
}
