package c1;

import tech.sud.gip.asr.base.BaseRealSudASRImpl;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ d f16375Suddo;

    public c(d dVar) {
        this.f16375Suddo = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f16375Suddo;
        dVar.startASR(((BaseRealSudASRImpl) dVar).mLanguage);
        this.f16375Suddo.Sudbyte = null;
    }
}
