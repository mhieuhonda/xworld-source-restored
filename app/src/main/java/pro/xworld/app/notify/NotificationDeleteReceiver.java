package pro.xworld.app.notify;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;

/* JADX INFO: loaded from: classes7.dex */
public class NotificationDeleteReceiver extends BroadcastReceiver {
    public static final String EXTRA_CLICK_ACTION = "click_action";
    public static final String EXTRA_NOTIC_ID = "notic_id";
    public static final String EXTRA_NOTIC_MSG = "notic_msg";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        intent.getIntExtra("notic_id", -1);
        NoticMsg noticMsg = intent.hasExtra("notic_msg") ? (NoticMsg) intent.getParcelableExtra("notic_msg") : null;
        if (noticMsg != null) {
            noticMsg.getMsgId();
        }
        intent.getStringExtra(EXTRA_CLICK_ACTION);
        if (noticMsg != null) {
            SAUtils.INSTANCE.reportPushAction(noticMsg.getMsgId(), 3);
        }
    }
}
