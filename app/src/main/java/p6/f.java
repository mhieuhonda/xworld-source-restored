package p6;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.j;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class f extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f37458e = j.tagWithPrefix("NetworkNotRoamingCtrlr");

    public f(Context context, t6.a aVar) {
        super(androidx.work.impl.constraints.trackers.g.getInstance(context, aVar).getNetworkStateTracker());
    }

    @Override // p6.c
    public boolean a(r rVar) {
        return rVar.constraints.getRequiredNetworkType() == NetworkType.NOT_ROAMING;
    }

    @Override // p6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(o6.b bVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            return (bVar.isConnected() && bVar.isNotRoaming()) ? false : true;
        }
        j.get().debug(f37458e, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
        return !bVar.isConnected();
    }
}
