package b0;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public long Sudbyte;
    public long Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public long f16058Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final s f16059Suddo;
    public long Sudelse;
    public long Sudfor;
    public int Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final g0 f16060Sudif;
    public long Sudint;
    public int Sudlong;
    public long Sudnew;
    public int Sudthis;
    public long Sudtry;

    public q0(s sVar) {
        this.f16059Suddo = sVar;
        HandlerThread handlerThread = new HandlerThread("SudPicasso-Stats", 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        StringBuilder sb2 = u0.f16066Suddo;
        x xVar = new x(looper);
        xVar.sendMessageDelayed(xVar.obtainMessage(), 1000L);
        this.f16060Sudif = new g0(handlerThread.getLooper(), this);
    }

    public final w Suddo() {
        return new w(this.f16059Suddo.Suddo(), this.f16059Suddo.Sudif(), this.Sudfor, this.Sudint, this.Sudnew, this.Sudtry, this.Sudbyte, this.Sudcase, this.f16058Sudchar, this.Sudelse, this.Sudgoto, this.Sudlong, this.Sudthis, System.currentTimeMillis());
    }
}
