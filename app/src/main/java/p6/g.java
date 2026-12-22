package p6;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class g extends c {
    public g(@NonNull Context context, @NonNull t6.a aVar) {
        super(androidx.work.impl.constraints.trackers.g.getInstance(context, aVar).getNetworkStateTracker());
    }

    @Override // p6.c
    public boolean a(r rVar) {
        if (rVar.constraints.getRequiredNetworkType() != NetworkType.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && rVar.constraints.getRequiredNetworkType() == NetworkType.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    @Override // p6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(o6.b bVar) {
        return !bVar.isConnected() || bVar.isMetered();
    }
}
