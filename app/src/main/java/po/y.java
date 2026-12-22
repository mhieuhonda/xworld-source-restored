package po;

import tech.sud.gip.core.ISudListenerGetMGList;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ int f37841Suddo;
    public final /* synthetic */ String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ String f37842Sudif;
    public final /* synthetic */ b Sudint;

    public y(b bVar, int i10, String str, String str2) {
        this.Sudint = bVar;
        this.f37841Suddo = i10;
        this.f37842Sudif = str;
        this.Sudfor = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISudListenerGetMGList iSudListenerGetMGList = this.Sudint.f37764Sudif;
        if (iSudListenerGetMGList != null) {
            int i10 = this.f37841Suddo;
            if (i10 == 0) {
                iSudListenerGetMGList.onSuccess(this.f37842Sudif);
            } else {
                iSudListenerGetMGList.onFailure(i10, this.Sudfor);
            }
        }
    }
}
