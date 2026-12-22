package d0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ b f23817Suddo;

    public h(b bVar) {
        this.f23817Suddo = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f23817Suddo;
        try {
            bVar.Sudfor();
        } catch (IOException e10) {
            bVar.Sudfinal = e10;
            int i10 = bVar.Sudelse.f29824Sudif;
            e10.toString();
        }
    }
}
