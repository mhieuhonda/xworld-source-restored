package pro.xworld.app.net.report.helper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.normal.NetHelper;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lpro/xworld/app/net/report/helper/WifiBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null || !NetHelper.INSTANCE.getInstance().checkWifi() || Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", action) || Intrinsics.areEqual("android.net.wifi.WIFI_STATE_CHANGED", action) || Intrinsics.areEqual("android.net.wifi.SCAN_RESULTS", action) || Intrinsics.areEqual("android.net.wifi.CONFIGURED_NETWORKS_CHANGE", action) || Intrinsics.areEqual("android.net.wifi.LINK_CONFIGURATION_CHANGED", action)) {
            return;
        }
        Intrinsics.areEqual("android.net.wifi.STATE_CHANGE", action);
    }
}
