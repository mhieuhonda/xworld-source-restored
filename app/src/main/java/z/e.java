package z;

import tech.sud.gip.core.ai.ISudListenerAiCommon;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ String f48045Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ ISudListenerAiCommon f48046Sudif;

    public e(String str, ISudListenerAiCommon iSudListenerAiCommon) {
        this.f48045Suddo = str;
        this.f48046Sudif = iSudListenerAiCommon;
    }

    @Override // z.i
    public final void onCompleted(String str) {
        LogUtils.file("SudAiModelImpl", "aiCommon param:" + this.f48045Suddo + " response:" + str);
        l.f48053Sudif.remove(this);
        this.f48046Sudif.onCompleted(str);
    }
}
