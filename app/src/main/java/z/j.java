package z;

import tech.sud.gip.core.ai.ISudListenerLoadModel;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ISudListenerLoadModel {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ ISudListenerLoadModel f48051Suddo;

    public j(ISudListenerLoadModel iSudListenerLoadModel) {
        this.f48051Suddo = iSudListenerLoadModel;
    }

    @Override // tech.sud.gip.core.ai.ISudListenerLoadModel
    public final void onCompleted(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("loadModel onCompleted fileData size:");
        sb2.append(bArr == null ? 0 : bArr.length);
        LogUtils.file("SudAiModelImpl", sb2.toString());
        l.f48053Sudif.remove(this);
        this.f48051Suddo.onCompleted(bArr);
    }

    @Override // tech.sud.gip.core.ai.ISudListenerLoadModel
    public final void onFailure(int i10, String str) {
        LogUtils.file("SudAiModelImpl", "loadModel onFailure retCode:" + i10 + " retMsg:" + str);
        l.f48053Sudif.remove(this);
        this.f48051Suddo.onFailure(i10, str);
    }
}
