package g0;

import tech.sud.gip.base.ThreadUtils;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class n implements u0.a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ String f24946Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ q f24947Sudif;

    public n(q qVar, String str) {
        this.f24947Sudif = qVar;
        this.f24946Suddo = str;
    }

    public final void Suddo(Object obj) {
        LogUtils.file("SudDownloadTask", "processor onCompleted mgId:" + this.f24947Sudif.f24949Suddo.f24927Sudif);
        ThreadUtils.postUITask(new i(this, obj));
    }
}
