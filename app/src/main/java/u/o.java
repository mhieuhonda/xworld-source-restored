package u;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final m f46626Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Handler f46627Sudif;

    public o() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f46627Sudif = handler;
        this.f46626Suddo = new m(handler);
    }
}
