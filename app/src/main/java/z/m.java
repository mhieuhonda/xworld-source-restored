package z;

import java.lang.ref.WeakReference;
import org.json.JSONObject;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class m implements to.d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ WeakReference f48054Suddo;
    public final /* synthetic */ String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ String f48055Sudif;

    public m(WeakReference weakReference, String str, String str2) {
        this.f48054Suddo = weakReference;
        this.f48055Sudif = str;
        this.Sudfor = str2;
    }

    @Override // to.d
    public final void onCompleted(String str) {
        i iVar = (i) this.f48054Suddo.get();
        if (iVar != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("request_id", this.f48055Sudif);
                jSONObject.put("event", this.Sudfor);
                str = jSONObject.toString();
            } catch (Exception e10) {
                LogUtils.file("SudAiManager", LogUtils.getErrorInfo(e10));
            }
            iVar.onCompleted(str);
        }
    }

    @Override // to.d
    public final void onFailure(int i10, String str) {
        i iVar = (i) this.f48054Suddo.get();
        if (iVar != null) {
            iVar.onCompleted(c.Suddo(i10, this.f48055Sudif, str));
        }
    }
}
