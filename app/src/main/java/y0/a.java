package y0;

import androidx.core.view.a1;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class a extends TimerTask {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final ArrayList f47797Suddo = new ArrayList();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ c f47798Sudif;

    public a(c cVar) {
        this.f47798Sudif = cVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f47797Suddo.clear();
        try {
            this.f47797Suddo.addAll(this.f47798Sudif.c());
            long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (this.f47798Sudif.f47803e * ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED));
            ArrayList arrayList = this.f47797Suddo;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                b bVar = (b) obj;
                if (bVar instanceof e) {
                    e eVar = (e) bVar;
                    if (eVar.Sudlong < jCurrentTimeMillis) {
                        eVar.Sudif(a1.TYPE_CELL, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection", false);
                    } else if (eVar.Sudint == 3) {
                        if (eVar.Sudvoid == null) {
                            eVar.Sudvoid = new c0.e();
                        }
                        eVar.Suddo(Collections.singletonList(eVar.Sudvoid));
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.f47797Suddo.clear();
    }
}
