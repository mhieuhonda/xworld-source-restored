package po;

import tech.sud.gip.core.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ int f37769Suddo;
    public final /* synthetic */ String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ GameInfo f37770Sudif;
    public final /* synthetic */ h Sudint;

    public f(h hVar, int i10, GameInfo gameInfo, String str) {
        this.Sudint = hVar;
        this.f37769Suddo = i10;
        this.f37770Sudif = gameInfo;
        this.Sudfor = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0.h hVar = this.Sudint.Sudnew;
        int i10 = this.f37769Suddo;
        if (i10 == 0) {
            hVar.onSuccess(this.f37770Sudif);
        } else {
            hVar.onFailure(i10, this.Sudfor);
        }
    }
}
