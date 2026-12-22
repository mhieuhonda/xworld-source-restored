package B;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import b.c;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;

/* JADX INFO: loaded from: classes.dex */
public final class Sudif extends BroadcastReceiver {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ c f69Suddo;

    public Sudif(c cVar) {
        this.f69Suddo = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        if (intent == null || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        }
        c cVar = this.f69Suddo;
        c.Suddo(context);
        if (cVar.f16018Suddo.size() <= 0) {
            return;
        }
        cVar.f16018Suddo.get(0).getClass();
        throw new ClassCastException();
    }
}
