package p6;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.j;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f37457e = j.tagWithPrefix("NetworkMeteredCtrlr");

    public e(Context context, t6.a aVar) {
        super(androidx.work.impl.constraints.trackers.g.getInstance(context, aVar).getNetworkStateTracker());
    }

    @Override // p6.c
    public boolean a(r rVar) {
        return rVar.constraints.getRequiredNetworkType() == NetworkType.METERED;
    }

    @Override // p6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(o6.b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar.isConnected() && bVar.isMetered()) ? false : true;
        }
        j.get().debug(f37457e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar.isConnected();
    }
}
