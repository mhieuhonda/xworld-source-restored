package Suddo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import b0.b0;
import b0.c;
import b0.u0;
import com.facebook.internal.ServerProtocol;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;

/* JADX INFO: loaded from: classes.dex */
public final class Sudvoid extends BroadcastReceiver {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final c f75Suddo;

    public Sudvoid(c cVar) {
        this.f75Suddo = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
            if (intent.hasExtra(ServerProtocol.DIALOG_PARAM_STATE)) {
                c cVar = this.f75Suddo;
                boolean booleanExtra = intent.getBooleanExtra(ServerProtocol.DIALOG_PARAM_STATE, false);
                b0 b0Var = cVar.Sudcase;
                b0Var.sendMessage(b0Var.obtainMessage(10, booleanExtra ? 1 : 0, 0));
                return;
            }
            return;
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            StringBuilder sb2 = u0.f16066Suddo;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            c cVar2 = this.f75Suddo;
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            b0 b0Var2 = cVar2.Sudcase;
            b0Var2.sendMessage(b0Var2.obtainMessage(9, activeNetworkInfo));
        }
    }
}
