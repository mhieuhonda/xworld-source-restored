package z;

import org.json.JSONObject;
import tech.sud.gip.core.ai.ISudListenerAiSse;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g implements k {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ ISudListenerAiSse f48049Suddo;

    public g(ISudListenerAiSse iSudListenerAiSse) {
        this.f48049Suddo = iSudListenerAiSse;
    }

    @Override // z.k
    public final void Suddo(String str) {
        String strOptString;
        LogUtils.file("SudAiModelImpl", "aiSse onFailure:" + str);
        l.f48053Sudif.remove(this);
        int i10 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            i10 = jSONObject.getInt("ret_code");
            strOptString = jSONObject.optString("ret_msg");
        } catch (Exception e10) {
            LogUtils.file("SudAiModelImpl", LogUtils.getErrorInfo(e10));
            strOptString = null;
        }
        this.f48049Suddo.onFailure(i10, strOptString);
    }

    @Override // z.k
    public final void onCompleted() {
        LogUtils.file("SudAiModelImpl", "aiSse onCompleted");
        l.f48053Sudif.remove(this);
        this.f48049Suddo.onCompleted();
    }

    @Override // z.k
    public final void onSseLine(String str) {
        LogUtils.file("SudAiModelImpl", "aiSse onSseLine:" + str);
        this.f48049Suddo.onSseLine(str);
    }
}
