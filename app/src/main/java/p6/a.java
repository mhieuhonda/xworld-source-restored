package p6;

import android.content.Context;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class a extends c {
    public a(Context context, t6.a aVar) {
        super(androidx.work.impl.constraints.trackers.g.getInstance(context, aVar).getBatteryChargingTracker());
    }

    @Override // p6.c
    public boolean a(r rVar) {
        return rVar.constraints.requiresCharging();
    }

    @Override // p6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Boolean bool) {
        return !bool.booleanValue();
    }
}
