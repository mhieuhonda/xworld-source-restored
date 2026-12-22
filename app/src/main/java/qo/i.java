package qo;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ File f43583Suddo;

    public i(File file) {
        this.f43583Suddo = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f43583Suddo.delete()) {
            return;
        }
        Log.e("LogUtils", "delete " + this.f43583Suddo + " failed!");
    }
}
