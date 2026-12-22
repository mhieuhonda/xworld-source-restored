package d1;

import i.n;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import tech.sud.gip.core.ISudFSMStateHandle;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ISudFSMStateHandle {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final WeakReference f23819Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final String f23820Sudif;

    public a(String str, m1.a aVar) {
        this.f23820Sudif = str;
        this.f23819Suddo = new WeakReference(aVar);
    }

    @Override // tech.sud.gip.core.ISudFSMStateHandle
    public final void failure(String str) {
        n nVar = (n) this.f23819Suddo.get();
        StringBuilder sb2 = new StringBuilder("failure handle is null:");
        sb2.append(nVar == null);
        sb2.append("  state:");
        sb2.append(this.f23820Sudif);
        sb2.append("  dataJson:");
        sb2.append(str);
        LogUtils.file("SUDSudFSMStateHandleImpl", sb2.toString());
        if (nVar != null) {
            try {
                nVar.Sudif("fail", new JSONObject(str));
            } catch (Exception e10) {
                LogUtils.file("SUDSudFSMStateHandleImpl", "failure state：" + this.f23820Sudif + " 发生异常：" + LogUtils.getErrorInfo(e10));
            }
        }
    }

    @Override // tech.sud.gip.core.ISudFSMStateHandle
    public final void success(String str) {
        n nVar = (n) this.f23819Suddo.get();
        StringBuilder sb2 = new StringBuilder("success handle is null:");
        sb2.append(nVar == null);
        sb2.append("  state:");
        sb2.append(this.f23820Sudif);
        sb2.append("  dataJson:");
        sb2.append(str);
        LogUtils.file("SUDSudFSMStateHandleImpl", sb2.toString());
        if (nVar != null) {
            try {
                nVar.Sudif("success", new JSONObject(str));
            } catch (Exception e10) {
                LogUtils.file("SUDSudFSMStateHandleImpl", "success state：" + this.f23820Sudif + " 发生异常：" + LogUtils.getErrorInfo(e10));
            }
        }
    }
}
