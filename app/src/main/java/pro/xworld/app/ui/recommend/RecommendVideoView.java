package pro.xworld.app.ui.recommend;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.xiao.nicevideoplayer.NiceVideoPlayer;
import java.util.HashMap;
import java.util.Map;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.adapter.post.BaseListVideoView;
import pro.xworld.app.net.bean.CPLTask;
import pro.xworld.app.net.bean.PostMedia;
import pro.xworld.app.net.bean.ReadSource;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes8.dex */
public class RecommendVideoView extends BaseListVideoView {
    public static boolean sDefaultMute = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Map f40505z = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f40506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ReadSource f40507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CPLTask f40508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f40509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f40510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f40511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f40512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f40513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VideoPlayerController2 f40514m;
    public NiceVideoPlayer mVideoPlayer;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f40515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f40516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f40517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f40518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AudioManager f40519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f40520s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f40521t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public IMediaPlayer.OnPreparedListener f40522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public IMediaPlayer.OnCompletionListener f40523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public IMediaPlayer.OnErrorListener f40524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public IMediaPlayer.OnInfoListener f40525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public NiceVideoPlayer.VideoCallback f40526y;

    public class a implements IMediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) {
            RecommendVideoView.this.r();
        }
    }

    public class b implements IMediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            String unused = RecommendVideoView.this.f40506e;
            if (RecommendVideoView.this.f40517p > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - RecommendVideoView.this.f40517p;
                RecommendVideoView.this.f40517p = 0L;
                RecommendVideoView.this.q(jCurrentTimeMillis);
            }
            RecommendVideoView.this.mVideoPlayer.exitFullScreen();
            RecommendVideoView.j(RecommendVideoView.this);
        }
    }

    public class c implements IMediaPlayer.OnErrorListener {
        public c() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i10, int i11) {
            String unused = RecommendVideoView.this.f40506e;
            return false;
        }
    }

    public class d implements IMediaPlayer.OnInfoListener {
        public d() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i10, int i11) {
            NiceVideoPlayer niceVideoPlayer = RecommendVideoView.this.mVideoPlayer;
            if (niceVideoPlayer == null) {
                return false;
            }
            int currentState = niceVideoPlayer.getCurrentState();
            if (currentState == 3) {
                String unused = RecommendVideoView.this.f40506e;
                RecommendVideoView.this.f40517p = System.currentTimeMillis();
                if (RecommendVideoView.this.f40516o > 0) {
                    System.currentTimeMillis();
                    long unused2 = RecommendVideoView.this.f40516o;
                    String unused3 = RecommendVideoView.this.f40506e;
                    RecommendVideoView.this.f40516o = 0L;
                }
            } else if (currentState == 4) {
                String unused4 = RecommendVideoView.this.f40506e;
                if (RecommendVideoView.this.f40517p > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - RecommendVideoView.this.f40517p;
                    RecommendVideoView.this.f40517p = 0L;
                    if (jCurrentTimeMillis >= androidx.compose.material3.n.TooltipDuration) {
                        RecommendVideoView.this.q(jCurrentTimeMillis);
                    }
                }
            } else if (currentState == 6 || currentState == 5) {
                String unused5 = RecommendVideoView.this.f40506e;
            }
            return false;
        }
    }

    public class e implements NiceVideoPlayer.VideoCallback {
        public e() {
        }

        @Override // com.xiao.nicevideoplayer.NiceVideoPlayer.VideoCallback
        public void onEnterFullScreen() {
            String unused = RecommendVideoView.this.f40506e;
            RecommendVideoView.this.mVideoPlayer.setBackgroundColor(-16777216);
            RecommendVideoView.this.f40513l.setVisibility(4);
            RecommendVideoView.this.setMute(false);
        }

        @Override // com.xiao.nicevideoplayer.NiceVideoPlayer.VideoCallback
        public void onExitFullScreen() {
            String unused = RecommendVideoView.this.f40506e;
            RecommendVideoView.this.mVideoPlayer.setBackgroundColor(0);
            RecommendVideoView.this.f40513l.setVisibility(0);
            RecommendVideoView.this.o();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecommendVideoView.this.f40520s = !r2.f40520s;
            RecommendVideoView.sDefaultMute = RecommendVideoView.this.f40520s;
            RecommendVideoView.this.o();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecommendVideoView.j(RecommendVideoView.this);
        }
    }

    public interface h {
    }

    public class i extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f40534a;

        public i(Context context, Handler handler) {
            super(handler);
            this.f40534a = context;
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            super.onChange(z10);
            AudioManager audioManager = (AudioManager) this.f40534a.getSystemService("audio");
            if (audioManager == null) {
                return;
            }
            if (audioManager.getStreamVolume(3) > 0) {
                if (RecommendVideoView.this.f40520s) {
                    RecommendVideoView.this.f40520s = false;
                    RecommendVideoView.sDefaultMute = false;
                    RecommendVideoView.this.o();
                    return;
                }
                return;
            }
            if (RecommendVideoView.this.f40520s) {
                return;
            }
            RecommendVideoView.this.f40520s = true;
            RecommendVideoView.sDefaultMute = true;
            RecommendVideoView.this.o();
        }
    }

    public RecommendVideoView(@NonNull Context context, ReadSource readSource, CPLTask cPLTask, PostMedia postMedia) {
        super(context, postMedia);
        this.f40506e = RecommendVideoView.class.getSimpleName();
        this.f40520s = true;
        this.f40522u = new a();
        this.f40523v = new b();
        this.f40524w = new c();
        this.f40525x = new d();
        this.f40526y = new e();
        this.f40507f = readSource;
        this.f40508g = cPLTask;
        if (postMedia != null && !TextUtils.isEmpty(postMedia.getUrl())) {
            this.f40509h = postMedia.getUrl();
            this.f40518q = 0L;
        }
        if (postMedia != null) {
            this.f40510i = postMedia.getCover();
            this.f40511j = postMedia.getHeaders();
        }
        n();
        if (postMedia != null) {
            this.f40514m.setDuration(((long) postMedia.getDuration()) * 1000);
        }
    }

    public static /* synthetic */ h j(RecommendVideoView recommendVideoView) {
        recommendVideoView.getClass();
        return null;
    }

    private void n() {
        this.f40520s = sDefaultMute;
        this.f40512k = this;
        NiceVideoPlayer niceVideoPlayer = new NiceVideoPlayer(getContext().getApplicationContext());
        this.mVideoPlayer = niceVideoPlayer;
        niceVideoPlayer.setLooping(true);
        this.mVideoPlayer.setContext(getContext());
        this.f40512k.addView(this.mVideoPlayer, new FrameLayout.LayoutParams(-1, -1));
        if (URLUtil.isHttpsUrl(this.f40509h)) {
            this.mVideoPlayer.setPlayerType(NiceVideoPlayer.TYPE_NATIVE);
        } else {
            this.mVideoPlayer.setPlayerType(NiceVideoPlayer.TYPE_IJK);
        }
        this.mVideoPlayer.setBackgroundColor(0);
        this.mVideoPlayer.continueFromLastPosition(false);
        this.f40513l = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 85;
        layoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        layoutParams.rightMargin = (int) TypedValue.applyDimension(1, 18.0f, getResources().getDisplayMetrics());
        addView(this.f40513l, layoutParams);
        this.f40513l.setOnClickListener(new f());
        this.mVideoPlayer.setOnPreparedListener(this.f40522u);
        this.mVideoPlayer.setOnCompletionListener(this.f40523v);
        this.mVideoPlayer.setOnErrorListener(this.f40524w);
        this.mVideoPlayer.setOnInfoListener(this.f40525x);
        this.mVideoPlayer.setVideoCallback(this.f40526y);
        setOnClickListener(new g());
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        this.f40519r = audioManager;
        audioManager.requestAudioFocus(null, 3, 1);
        VideoPlayerController2 videoPlayerController2 = new VideoPlayerController2(getContext());
        this.f40514m = videoPlayerController2;
        videoPlayerController2.enableChangePosition(true);
        this.f40514m.enableChangeBrightness(false);
        this.f40514m.enableChangeVolumne(false);
        this.mVideoPlayer.setControllerWithoutAttach(this.f40514m);
        this.f40512k.addView(this.f40514m, new FrameLayout.LayoutParams(-1, -1));
        postInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.mVideoPlayer == null) {
            return;
        }
        if (this.f40520s) {
            setMute(true);
            this.f40513l.setImageResource(R$mipmap.ic_mute_on1);
        } else {
            setMute(false);
            this.f40513l.setImageResource(R$mipmap.ic_mute_off1);
        }
    }

    private void p() {
        if (this.f40521t != null) {
            return;
        }
        this.f40521t = new i(getContext(), new Handler());
        getContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f40521t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(long j10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer == null) {
            return;
        }
        int videoWidth = niceVideoPlayer.getVideoWidth();
        int videoHeight = this.mVideoPlayer.getVideoHeight();
        if (videoWidth == 0 || videoHeight == 0) {
            return;
        }
        float f10 = videoWidth / videoHeight;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f11 = width;
        float f12 = height;
        float f13 = f11 / f12;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mVideoPlayer.getLayoutParams();
        if (f10 > f13) {
            layoutParams.width = (int) (f10 * f12);
            layoutParams.height = height;
        } else {
            layoutParams.width = width;
            layoutParams.height = (int) (f11 / f10);
        }
        this.mVideoPlayer.setLayoutParams(layoutParams);
    }

    private void s() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer == null || this.f40508g == null) {
            return;
        }
        int currentPosition = (int) niceVideoPlayer.getCurrentPosition();
        if (this.mVideoPlayer.isCompleted()) {
            f40505z.remove(this.f40508g.getProductId());
        } else {
            f40505z.put(this.f40508g.getProductId(), Integer.valueOf(currentPosition));
        }
    }

    private void t() {
        if (this.f40521t == null) {
            return;
        }
        getContext().getContentResolver().unregisterContentObserver(this.f40521t);
        this.f40521t = null;
    }

    public String getPlayUrl() {
        return this.f40509h;
    }

    public NiceVideoPlayer getVideoPlayer() {
        return this.mVideoPlayer;
    }

    public boolean isAttached() {
        return this.mVideoPlayer != null;
    }

    public boolean isFullScreen() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        return niceVideoPlayer != null && niceVideoPlayer.isFullScreen();
    }

    public boolean isPaused() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        return niceVideoPlayer != null && niceVideoPlayer.isPaused();
    }

    public boolean isPlaying() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        return niceVideoPlayer != null && niceVideoPlayer.isPlaying();
    }

    public boolean isReleased() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        return niceVideoPlayer == null || niceVideoPlayer.isReleased();
    }

    @Override // pro.xworld.app.adapter.post.BaseListVideoView
    public void pausePlayer() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer != null) {
            niceVideoPlayer.pause();
            s();
        }
        VideoPlayerController2 videoPlayerController2 = this.f40514m;
        if (videoPlayerController2 != null) {
            videoPlayerController2.setPause();
        }
    }

    @Override // pro.xworld.app.adapter.post.BaseListVideoView, pro.xworld.app.widget.BaseListPlayView
    public void releaseMediaPlayer() {
        super.releaseMediaPlayer();
        s();
        if (this.f40517p > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f40517p;
            this.f40517p = 0L;
            q(jCurrentTimeMillis);
        }
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer != null) {
            niceVideoPlayer.release();
            this.mVideoPlayer = null;
        }
        AudioManager audioManager = this.f40519r;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
            this.f40519r = null;
        }
        t();
    }

    public void resumePlayer() {
        if (isShowPrompt()) {
            return;
        }
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer != null && (niceVideoPlayer.isPaused() || this.mVideoPlayer.isCompleted())) {
            setMute(this.f40520s);
            this.mVideoPlayer.restart();
        }
        VideoPlayerController2 videoPlayerController2 = this.f40514m;
        if (videoPlayerController2 != null) {
            videoPlayerController2.setRestart();
        }
    }

    @Override // pro.xworld.app.adapter.post.BaseListVideoView
    public void setFullScreenOrientation(int i10) {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer != null) {
            niceVideoPlayer.setFullScreenOrientation(i10);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.mVideoPlayer != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height);
            layoutParams2.gravity = 17;
            this.mVideoPlayer.setLayoutParams(layoutParams2);
        }
    }

    public void setMute(boolean z10) {
        AudioManager audioManager = this.f40519r;
        if (audioManager != null) {
            if (z10) {
                audioManager.adjustStreamVolume(3, -100, 0);
            } else {
                audioManager.adjustStreamVolume(3, 100, 0);
            }
        }
    }

    public void setOnVideoPlayerListener(h hVar) {
    }

    public void showPlayController() {
    }

    @Override // pro.xworld.app.adapter.post.BaseListVideoView
    public void showPlayer() {
        NiceVideoPlayer niceVideoPlayer = this.mVideoPlayer;
        if (niceVideoPlayer != null && niceVideoPlayer.isPaused()) {
            this.mVideoPlayer.restart();
            return;
        }
        if (this.mVideoPlayer == null || !URLUtil.isValidUrl(this.f40509h)) {
            return;
        }
        this.mVideoPlayer.setUp(this.f40509h, this.f40511j);
        Integer num = (Integer) f40505z.get(this.f40508g.getProductId());
        if (num == null || num.intValue() <= 0) {
            this.mVideoPlayer.start();
        } else {
            this.mVideoPlayer.start(num.intValue());
        }
        o();
        this.f40515n = System.currentTimeMillis();
        if (this.f40516o == 0) {
            this.f40516o = System.currentTimeMillis();
        }
        p();
    }

    public void switchMute(boolean z10) {
        this.f40520s = z10;
        o();
    }
}
