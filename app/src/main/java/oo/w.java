package oo;

import tech.sud.gip.core.ISudFSMMG;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34414Suddo;

    public w(u uVar) {
        this.f34414Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        try {
            ISudFSMMG iSudFSMMG = (ISudFSMMG) this.f34414Suddo.Sudfor.get();
            if (iSudFSMMG != null) {
                iSudFSMMG.onGameLog(str4);
            }
            aVar.success("{\"ret_code\":0, \"ret_msg\":\"success\"}");
        } catch (Exception unused) {
            aVar.failure("{\"ret_code\":-1, \"ret_msg\":\"json serialize fail\"}");
        }
    }
}
