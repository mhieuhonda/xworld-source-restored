package qo;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ File f43575Suddo;

    public a(File file) {
        this.f43575Suddo = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f43575Suddo.delete()) {
            return;
        }
        Log.e("LogUtils", "delete " + this.f43575Suddo + " failed!");
    }
}
