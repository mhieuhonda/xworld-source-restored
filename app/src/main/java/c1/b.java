package c1;

import f1.l;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ d f16374Suddo;

    public b(d dVar) {
        this.f16374Suddo = dVar;
    }

    @Override // f1.l
    public final void Suddo() {
        SudLogger.d(this.f16374Suddo.f16376Suddo, "onRecognizeSuccess:");
        LogUtils.file("DoubaoRealSudASRImpl", "onRecognizeSuccess:");
    }

    @Override // f1.l
    public final void Sudif() {
        LogUtils.file("DoubaoRealSudASRImpl", "db asr onClosed");
        SudLogger.d(this.f16374Suddo.f16376Suddo, "db asr onClosed");
        this.f16374Suddo.stopASR(false);
    }

    @Override // f1.l
    public final void Suddo(String str, String str2, boolean z10) {
        LogUtils.file("DoubaoRealSudASRImpl", "onText:" + str);
        SudLogger.d(this.f16374Suddo.f16376Suddo, "onText: " + str);
        this.f16374Suddo.onRecognizingResult(str);
    }

    @Override // f1.l
    public final void Suddo(Throwable th2) {
        LogUtils.file("DoubaoRealSudASRImpl", "db asr onFailure:" + LogUtils.getErrorInfo(th2));
        SudLogger.d(this.f16374Suddo.f16376Suddo, "db asr onFailure:" + LogUtils.getErrorInfo(th2));
        d dVar = this.f16374Suddo;
        dVar.Sudcase = true;
        dVar.stopASR(false);
    }
}
