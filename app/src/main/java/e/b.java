package e;

import tech.sud.gip.core.ISudListenerReportStatsEvent;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ String f24281Suddo;
    public final /* synthetic */ String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ boolean f24282Sudif;
    public final /* synthetic */ int Sudint;

    public b(String str, boolean z10, String str2, int i10) {
        this.f24281Suddo = str;
        this.f24282Sudif = z10;
        this.Sudfor = str2;
        this.Sudint = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.c.f23804Sudif.Suddo(this.f24281Suddo, this.f24282Sudif);
        ISudListenerReportStatsEvent iSudListenerReportStatsEvent = c.f24284Sudif;
        if (iSudListenerReportStatsEvent != null) {
            iSudListenerReportStatsEvent.onReportStatsEvent(this.Sudfor, this.Sudint, this.f24281Suddo);
        }
    }
}
