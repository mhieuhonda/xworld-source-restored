package z;

import java.lang.ref.WeakReference;
import org.json.JSONObject;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements to.d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ WeakReference f48042Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ String f48043Sudif;

    public b(WeakReference weakReference, String str) {
        this.f48042Suddo = weakReference;
        this.f48043Sudif = str;
    }

    @Override // to.d
    public final void onCompleted(String str) {
        i iVar = (i) this.f48042Suddo.get();
        if (iVar != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("request_id", this.f48043Sudif);
                str = jSONObject.toString();
            } catch (Exception e10) {
                LogUtils.file("SudAiManager", LogUtils.getErrorInfo(e10));
            }
            iVar.onCompleted(str);
        }
    }

    @Override // to.d
    public final void onFailure(int i10, String str) {
        i iVar = (i) this.f48042Suddo.get();
        if (iVar != null) {
            iVar.onCompleted(c.Suddo(i10, this.f48043Sudif, str));
        }
    }
}
