package pro.xworld.app.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.xiao.nicevideoplayer.ChangeClarityDialog;
import com.xiao.nicevideoplayer.Clarity;
import com.xiao.nicevideoplayer.INiceVideoPlayer;
import com.xiao.nicevideoplayer.NiceUtil;
import com.xiao.nicevideoplayer.NiceVideoPlayerController;
import com.xiao.nicevideoplayer.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$mipmap;

/* JADX INFO: loaded from: classes8.dex */
public class VideoPlayerController extends NiceVideoPlayerController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, ChangeClarityDialog.OnClarityChangedListener {
    public View A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public TextView f43169B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public CountDownTimer f43170D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public List f43171E;
    public int F;
    public ChangeClarityDialog G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f43172H;
    public boolean I;
    public boolean J;
    public int K;
    public int L;
    public BroadcastReceiver M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f43174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f43175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f43176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f43177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f43178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f43179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f43180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f43181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f43182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f43183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f43184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SeekBar f43185m;
    public LinearLayout mTop;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f43186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f43187o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LinearLayout f43188p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f43189q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f43190r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f43191s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ProgressBar f43192t;
    protected TextView tvLink;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinearLayout f43193u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ProgressBar f43194v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LinearLayout f43195w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ProgressBar f43196x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LinearLayout f43197y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f43198z;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            VideoPlayerController.this.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            int intExtra = intent.getIntExtra("status", 1);
            if (intExtra == 2) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_charging);
                return;
            }
            if (intExtra == 5) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_full);
                return;
            }
            int intExtra2 = (int) ((intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, 0) / intent.getIntExtra("scale", 0)) * 100.0f);
            if (intExtra2 <= 10) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_10);
                return;
            }
            if (intExtra2 <= 20) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_20);
                return;
            }
            if (intExtra2 <= 50) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_50);
            } else if (intExtra2 <= 80) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_80);
            } else if (intExtra2 <= 100) {
                VideoPlayerController.this.f43180h.setImageResource(R.drawable.battery_100);
            }
        }
    }

    public class c extends CountDownTimer {
        public c(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            VideoPlayerController.this.setTopBottomVisible(false);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }

    public interface d {
    }

    public VideoPlayerController(Context context) {
        super(context);
        this.f43172H = 1.0f;
        this.K = R$mipmap.ic_player_zoomin;
        this.L = R$mipmap.ic_player_zoomout;
        this.M = new b();
        this.f43173a = context;
        b();
    }

    private void b() {
        LayoutInflater.from(this.f43173a).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.f43175c = (ImageView) findViewById(R$id.center_start);
        this.f43174b = (ImageView) findViewById(R$id.image);
        this.f43176d = findViewById(R$id.control_layout);
        this.mTop = (LinearLayout) findViewById(R$id.top);
        this.f43177e = (ImageView) findViewById(R$id.back);
        this.f43178f = (TextView) findViewById(R$id.title);
        this.f43179g = (LinearLayout) findViewById(R$id.battery_time);
        this.f43180h = (ImageView) findViewById(R$id.battery);
        this.f43181i = (TextView) findViewById(R$id.time);
        this.f43182j = (LinearLayout) findViewById(R$id.bottom);
        this.f43183k = (TextView) findViewById(R$id.position);
        this.f43184l = (TextView) findViewById(R$id.duration);
        this.f43185m = (SeekBar) findViewById(R$id.seek);
        this.f43187o = (ImageView) findViewById(R$id.full_screen);
        this.f43186n = (TextView) findViewById(R$id.clarity);
        this.f43188p = (LinearLayout) findViewById(R$id.loading);
        this.f43189q = (TextView) findViewById(R$id.load_text);
        this.f43190r = (LinearLayout) findViewById(R$id.change_position);
        this.f43191s = (TextView) findViewById(R$id.change_position_current);
        this.f43192t = (ProgressBar) findViewById(R$id.change_position_progress);
        this.f43193u = (LinearLayout) findViewById(R$id.change_brightness);
        this.f43194v = (ProgressBar) findViewById(R$id.change_brightness_progress);
        this.f43195w = (LinearLayout) findViewById(R$id.change_volume);
        this.f43196x = (ProgressBar) findViewById(R$id.change_volume_progress);
        this.f43197y = (LinearLayout) findViewById(R$id.error);
        this.f43198z = (TextView) findViewById(R$id.retry);
        this.A = findViewById(R$id.completed);
        this.f43169B = (TextView) findViewById(R$id.tv_replay);
        this.tvLink = (TextView) findViewById(R$id.tv_link);
        this.f43175c.setOnClickListener(this);
        this.f43177e.setOnClickListener(this);
        this.f43187o.setOnClickListener(this);
        this.f43186n.setOnClickListener(this);
        this.f43198z.setOnClickListener(this);
        this.f43169B.setOnClickListener(this);
        this.tvLink.setOnClickListener(this);
        this.f43185m.setOnSeekBarChangeListener(this);
        this.f43185m.setOnTouchListener(new a());
        setOnClickListener(this);
    }

    public final void c() {
        VideoPlayerController videoPlayerController;
        cancelDismissTopBottomTimer();
        if (this.f43170D == null) {
            videoPlayerController = this;
            videoPlayerController.f43170D = videoPlayerController.new c(3000L, 3000L);
        } else {
            videoPlayerController = this;
        }
        videoPlayerController.f43170D.start();
    }

    public void cancelDismissTopBottomTimer() {
        CountDownTimer countDownTimer = this.f43170D;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void d() {
        if (this.mNiceVideoPlayer.isFullScreen()) {
            this.f43187o.setImageResource(this.L);
        } else {
            this.f43187o.setImageResource(this.K);
        }
    }

    public void enableBatteryTime(boolean z10) {
        this.J = z10;
    }

    public int getLayoutResId() {
        return R$layout.video_palyer_controller;
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void hideChangeBrightness() {
        this.f43193u.setVisibility(8);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void hideChangePosition() {
        this.f43190r.setVisibility(8);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void hideChangeVolume() {
        this.f43195w.setVisibility(8);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public ImageView imageView() {
        return this.f43174b;
    }

    @Override // com.xiao.nicevideoplayer.ChangeClarityDialog.OnClarityChangedListener
    public void onClarityChanged(int i10) {
        Clarity clarity = (Clarity) this.f43171E.get(i10);
        this.f43186n.setText(clarity.grade);
        long currentPosition = this.mNiceVideoPlayer.getCurrentPosition();
        this.mNiceVideoPlayer.releasePlayer();
        this.mNiceVideoPlayer.setUp(clarity.videoUrl, (Map<String, String>) null);
        this.mNiceVideoPlayer.start(currentPosition);
    }

    @Override // com.xiao.nicevideoplayer.ChangeClarityDialog.OnClarityChangedListener
    public void onClarityNotChanged() {
        setTopBottomVisible(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f43175c) {
            if (this.mNiceVideoPlayer.isPlaying() || this.mNiceVideoPlayer.isBufferingPlaying()) {
                this.mNiceVideoPlayer.pause();
                return;
            } else {
                if (this.mNiceVideoPlayer.isPaused() || this.mNiceVideoPlayer.isBufferingPaused()) {
                    this.mNiceVideoPlayer.restart();
                    return;
                }
                return;
            }
        }
        if (view == this.f43177e) {
            if (this.mNiceVideoPlayer.isFullScreen()) {
                this.mNiceVideoPlayer.exitFullScreen();
                return;
            } else {
                if (this.mNiceVideoPlayer.isTinyWindow()) {
                    this.mNiceVideoPlayer.exitTinyWindow();
                    return;
                }
                return;
            }
        }
        if (view == this.f43187o) {
            if (this.mNiceVideoPlayer.isNormal() || this.mNiceVideoPlayer.isTinyWindow()) {
                this.mNiceVideoPlayer.enterFullScreen();
                return;
            } else {
                if (this.mNiceVideoPlayer.isFullScreen()) {
                    this.mNiceVideoPlayer.exitFullScreen();
                    return;
                }
                return;
            }
        }
        if (view == this.f43186n) {
            setTopBottomVisible(false);
            this.G.show();
            return;
        }
        TextView textView = this.f43198z;
        if (view == textView) {
            this.mNiceVideoPlayer.seekTo(0L);
            this.mNiceVideoPlayer.restart();
            return;
        }
        if (view == this.f43169B) {
            textView.performClick();
            return;
        }
        if (view != this.tvLink && view == this) {
            if (this.mNiceVideoPlayer.isPlaying() || this.mNiceVideoPlayer.isPaused() || this.mNiceVideoPlayer.isBufferingPlaying() || this.mNiceVideoPlayer.isBufferingPaused()) {
                setTopBottomVisible(!this.C);
            }
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void onPlayModeChanged(int i10) {
        switch (i10) {
            case 10:
                this.f43177e.setVisibility(8);
                this.f43187o.setImageResource(this.L);
                this.f43187o.setVisibility(0);
                this.f43186n.setVisibility(8);
                this.f43179g.setVisibility(8);
                if (this.I) {
                    try {
                        this.f43173a.unregisterReceiver(this.M);
                    } catch (IllegalArgumentException e10) {
                        e10.printStackTrace();
                    }
                    this.I = false;
                }
                break;
            case 11:
                this.f43177e.setVisibility(0);
                this.f43187o.setImageResource(this.K);
                List list = this.f43171E;
                if (list != null && list.size() > 1) {
                    this.f43186n.setVisibility(0);
                }
                if (this.J) {
                    this.f43179g.setVisibility(0);
                }
                if (!this.I) {
                    this.f43173a.registerReceiver(this.M, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    this.I = true;
                }
                break;
            case 12:
                this.f43177e.setVisibility(0);
                this.f43186n.setVisibility(8);
                break;
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void onPlayStateChanged(int i10) {
        switch (i10) {
            case -1:
                cancelUpdateProgressTimer();
                setTopBottomVisible(false);
                this.mTop.setVisibility(0);
                this.f43197y.setVisibility(0);
                break;
            case 1:
                this.f43188p.setVisibility(0);
                setTopBottomVisible(false);
                this.f43197y.setVisibility(8);
                this.A.setVisibility(8);
                this.mTop.setVisibility(8);
                this.f43182j.setVisibility(8);
                this.f43175c.setVisibility(8);
                break;
            case 2:
                startUpdateProgressTimer();
                break;
            case 3:
                this.f43174b.setVisibility(8);
                this.f43188p.setVisibility(8);
                c();
                break;
            case 4:
                this.f43188p.setVisibility(8);
                this.f43175c.setImageResource(R$mipmap.ic_player_center_start);
                cancelDismissTopBottomTimer();
                break;
            case 5:
                this.f43188p.setVisibility(0);
                setTopBottomVisible(false);
                break;
            case 6:
                this.f43188p.setVisibility(0);
                this.f43175c.setImageResource(R$mipmap.ic_player_center_start);
                setTopBottomVisible(false);
                break;
            case 7:
                cancelUpdateProgressTimer();
                setTopBottomVisible(false);
                this.A.setVisibility(0);
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.mNiceVideoPlayer.isBufferingPaused() || this.mNiceVideoPlayer.isPaused()) {
            this.mNiceVideoPlayer.restart();
        }
        this.mNiceVideoPlayer.seekTo((long) ((this.mNiceVideoPlayer.getDuration() * ((long) seekBar.getProgress())) / 100.0f));
        c();
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void reset() {
        this.C = false;
        cancelUpdateProgressTimer();
        cancelDismissTopBottomTimer();
        this.f43185m.setProgress(0);
        this.f43185m.setSecondaryProgress(0);
        this.f43175c.setVisibility(0);
        this.f43174b.setVisibility(0);
        this.f43182j.setVisibility(8);
        this.f43187o.setImageResource(this.L);
        this.mTop.setVisibility(0);
        this.f43177e.setVisibility(8);
        this.f43188p.setVisibility(8);
        this.f43197y.setVisibility(8);
        this.A.setVisibility(8);
    }

    public void setClarity(List<Clarity> list, int i10) {
        if (list == null || list.size() <= 1) {
            return;
        }
        this.f43171E = list;
        this.F = i10;
        ArrayList arrayList = new ArrayList();
        for (Clarity clarity : list) {
            arrayList.add(clarity.grade + " " + clarity.f23791p);
        }
        this.f43186n.setText(list.get(i10).grade);
        ChangeClarityDialog changeClarityDialog = new ChangeClarityDialog(this.f43173a);
        this.G = changeClarityDialog;
        changeClarityDialog.setClarityGrade(arrayList, i10);
        this.G.setOnClarityCheckedListener(this);
        INiceVideoPlayer iNiceVideoPlayer = this.mNiceVideoPlayer;
        if (iNiceVideoPlayer != null) {
            iNiceVideoPlayer.setUp(list.get(i10).videoUrl, (Map<String, String>) null);
        }
    }

    public void setComplete() {
        setTopBottomVisible(false);
        this.A.setVisibility(0);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setImage(int i10) {
        this.f43174b.setImageResource(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setLenght(long j10) {
    }

    public void setLinkText(String str) {
        this.tvLink.setText(str);
    }

    public void setLinkVisibility(int i10) {
        this.tvLink.setVisibility(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setNiceVideoPlayer(INiceVideoPlayer iNiceVideoPlayer) {
        super.setNiceVideoPlayer(iNiceVideoPlayer);
        List list = this.f43171E;
        if (list == null || list.size() <= 1) {
            return;
        }
        this.mNiceVideoPlayer.setUp(((Clarity) this.f43171E.get(this.F)).videoUrl, (Map<String, String>) null);
    }

    public void setOnPlayerControllerListener(d dVar) {
    }

    public void setScaleButtonImageResource(int i10, int i11) {
        this.K = i10;
        this.L = i11;
        d();
    }

    public void setScaleVisibility(int i10) {
        this.f43187o.setVisibility(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setTitle(String str) {
        this.f43178f.setText(str);
    }

    public void setTopBottomVisible(boolean z10) {
        this.f43176d.setVisibility(z10 ? 0 : 8);
        this.mTop.setVisibility(z10 ? 0 : 8);
        this.f43182j.setVisibility(z10 ? 0 : 8);
        this.f43175c.setVisibility(z10 ? 0 : 8);
        this.C = z10;
        if (!z10) {
            cancelDismissTopBottomTimer();
        } else {
            if (this.mNiceVideoPlayer.isPaused() || this.mNiceVideoPlayer.isBufferingPaused()) {
                return;
            }
            c();
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void showChangeBrightness(int i10) {
        this.f43193u.setVisibility(0);
        this.f43194v.setProgress(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void showChangePosition(long j10, int i10) {
        this.f43190r.setVisibility(0);
        long j11 = (long) ((j10 * ((long) i10)) / 100.0f);
        this.f43191s.setText(NiceUtil.formatTime(j11));
        this.f43192t.setProgress(i10);
        this.f43185m.setProgress(i10);
        this.f43183k.setText(NiceUtil.formatTime(j11));
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void showChangeVolume(int i10) {
        this.f43195w.setVisibility(0);
        this.f43196x.setProgress(i10);
    }

    public void updatePlayState(int i10) {
        onPlayStateChanged(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void updateProgress() {
        long currentPosition = this.mNiceVideoPlayer.getCurrentPosition();
        long duration = this.mNiceVideoPlayer.getDuration();
        this.f43185m.setSecondaryProgress(this.mNiceVideoPlayer.getBufferPercentage());
        this.f43185m.setProgress((int) ((currentPosition * 100.0f) / duration));
        this.f43183k.setText(NiceUtil.formatTime(currentPosition));
        this.f43184l.setText(NiceUtil.formatTime(duration));
        this.f43181i.setText(new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date()));
    }
}
