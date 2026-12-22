package pro.xworld.app.adapter.post;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import androidx.annotation.NonNull;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import pro.xworld.app.net.bean.PostMedia;
import pro.xworld.app.utils.g1;
import pro.xworld.app.widget.BaseListPlayView;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseListVideoView extends BaseListPlayView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PostMedia f37868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f37869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BroadcastReceiver f37870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37871d;
    protected boolean mPlayMobile;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                BaseListVideoView baseListVideoView = BaseListVideoView.this;
                if (baseListVideoView.mPlayMobile || g1.isWifiNetwork(baseListVideoView.getContext())) {
                    return;
                }
                BaseListVideoView.this.pausePlayer();
            }
        }
    }

    public BaseListVideoView(@NonNull Context context, PostMedia postMedia) {
        super(context);
        this.f37870c = new a();
        this.f37871d = false;
        this.mPlayMobile = false;
        this.f37868a = postMedia;
    }

    public final void a() {
        PostMedia postMedia = this.f37868a;
        if (postMedia == null || !postMedia.isVideo()) {
            return;
        }
        showPlayer();
    }

    public boolean isShowPrompt() {
        return this.f37869b != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f37871d) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        getContext().registerReceiver(this.f37870c, intentFilter);
        this.f37871d = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f37871d) {
            this.f37871d = false;
            getContext().unregisterReceiver(this.f37870c);
        }
    }

    public abstract void pausePlayer();

    public void postInit() {
        a();
    }

    @Override // pro.xworld.app.widget.BaseListPlayView
    public void releaseMediaPlayer() {
        if (this.f37871d) {
            this.f37871d = false;
            getContext().unregisterReceiver(this.f37870c);
        }
    }

    public void setFullScreenOrientation(int i10) {
    }

    public abstract void showPlayer();
}
