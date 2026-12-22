package p6;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class d extends c {
    public d(Context context, t6.a aVar) {
        super(androidx.work.impl.constraints.trackers.g.getInstance(context, aVar).getNetworkStateTracker());
    }

    @Override // p6.c
    public boolean a(r rVar) {
        return rVar.constraints.getRequiredNetworkType() == NetworkType.CONNECTED;
    }

    @Override // p6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(o6.b bVar) {
        return Build.VERSION.SDK_INT >= 26 ? (bVar.isConnected() && bVar.isValidated()) ? false : true : !bVar.isConnected();
    }
}
