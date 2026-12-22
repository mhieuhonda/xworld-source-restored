package pro.xworld.app.widget;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.xiao.nicevideoplayer.ChangeClarityDialog;
import com.xiao.nicevideoplayer.Clarity;
import com.xiao.nicevideoplayer.INiceVideoPlayer;
import com.xiao.nicevideoplayer.NiceVideoPlayerController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes8.dex */
public class VideoPlayerController1 extends NiceVideoPlayerController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, ChangeClarityDialog.OnClarityChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f43202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f43203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f43204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SeekBar f43205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProgressBar f43206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f43207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f43208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f43209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f43210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ChangeClarityDialog f43211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f43212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f43213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f43214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f43215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f43216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f43217p;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            VideoPlayerController1.this.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
    }

    public interface b {
    }

    public VideoPlayerController1(Context context) {
        super(context);
        this.f43202a = context;
        a();
    }

    private void a() {
        LayoutInflater.from(this.f43202a).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.f43204c = (ImageView) findViewById(R$id.center_start);
        this.f43203b = (ImageView) findViewById(R$id.image);
        this.f43205d = (SeekBar) findViewById(R$id.seek);
        this.f43206e = (ProgressBar) findViewById(R$id.pb_video_loading);
        this.f43207f = (LinearLayout) findViewById(R$id.error);
        TextView textView = (TextView) findViewById(R$id.retry);
        this.f43208g = textView;
        textView.setOnClickListener(this);
        this.f43205d.setOnSeekBarChangeListener(this);
        this.f43205d.setOnTouchListener(new a());
        setOnClickListener(this);
    }

    private void b() {
        this.f43205d.setProgress(0);
        this.f43205d.setSecondaryProgress(0);
        this.mNiceVideoPlayer.seekTo(0L);
        this.mNiceVideoPlayer.restart();
    }

    public void bringSeekFront() {
        this.f43205d.bringToFront();
    }

    public int getLayoutResId() {
        return R$layout.video_palyer_controller1;
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void hideChangeBrightness() {
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void hideChangePosition() {
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void hideChangeVolume() {
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public ImageView imageView() {
        return this.f43203b;
    }

    @Override // com.xiao.nicevideoplayer.ChangeClarityDialog.OnClarityChangedListener
    public void onClarityChanged(int i10) {
        Clarity clarity = (Clarity) this.f43209h.get(i10);
        long currentPosition = this.mNiceVideoPlayer.getCurrentPosition();
        this.mNiceVideoPlayer.releasePlayer();
        this.mNiceVideoPlayer.setUp(clarity.videoUrl, (Map<String, String>) null);
        this.mNiceVideoPlayer.start(currentPosition);
    }

    @Override // com.xiao.nicevideoplayer.ChangeClarityDialog.OnClarityChangedListener
    public void onClarityNotChanged() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f43208g) {
            this.mNiceVideoPlayer.seekTo(0L);
            this.mNiceVideoPlayer.restart();
            return;
        }
        if (view == this) {
            if (this.mNiceVideoPlayer.isPlaying() || this.mNiceVideoPlayer.isBufferingPlaying()) {
                this.mNiceVideoPlayer.pause();
                return;
            }
            if (this.mNiceVideoPlayer.isPaused() || this.mNiceVideoPlayer.isBufferingPaused()) {
                this.mNiceVideoPlayer.restart();
            } else if (this.mNiceVideoPlayer.isCompleted()) {
                b();
            }
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void onPlayModeChanged(int i10) {
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void onPlayStateChanged(int i10) {
        switch (i10) {
            case -1:
                cancelUpdateProgressTimer();
                if (this.f43205d.getVisibility() != 8) {
                    this.f43205d.setVisibility(8);
                }
                if (this.f43206e.getVisibility() != 8) {
                    this.f43206e.setVisibility(8);
                }
                if (this.f43207f.getVisibility() != 0) {
                    this.f43207f.setVisibility(4);
                    setErrorMargin();
                }
                if (this.f43204c.getVisibility() != 8) {
                    this.f43204c.setVisibility(8);
                }
                break;
            case 1:
                if (this.f43205d.getVisibility() != 0) {
                    this.f43205d.setVisibility(0);
                }
                if (this.f43206e.getVisibility() != 0 && this.f43214m) {
                    this.f43206e.setVisibility(0);
                    setLoadingMargin();
                }
                this.f43214m = true;
                if (this.f43207f.getVisibility() != 8) {
                    this.f43207f.setVisibility(8);
                }
                if (this.f43204c.getVisibility() != 8) {
                    this.f43204c.setVisibility(8);
                }
                break;
            case 2:
                startUpdateProgressTimer();
                break;
            case 3:
                if (this.f43205d.getVisibility() != 0) {
                    this.f43205d.setVisibility(0);
                }
                if (this.f43203b.getVisibility() != 8) {
                    this.f43203b.setVisibility(8);
                }
                if (this.f43206e.getVisibility() != 8) {
                    this.f43206e.setVisibility(8);
                }
                if (this.f43207f.getVisibility() != 8) {
                    this.f43207f.setVisibility(8);
                }
                if (this.f43204c.getVisibility() != 8) {
                    this.f43204c.setVisibility(8);
                }
                break;
            case 4:
                if (this.f43205d.getVisibility() != 0) {
                    this.f43205d.setVisibility(0);
                }
                if (this.f43206e.getVisibility() != 8) {
                    this.f43206e.setVisibility(8);
                }
                if (this.f43207f.getVisibility() != 8) {
                    this.f43207f.setVisibility(8);
                }
                if (this.f43204c.getVisibility() != 0) {
                    this.f43204c.setVisibility(4);
                    setStartMargin();
                }
                break;
            case 5:
            case 6:
                if (this.f43205d.getVisibility() != 0) {
                    this.f43205d.setVisibility(0);
                }
                if (this.f43206e.getVisibility() != 0) {
                    this.f43206e.setVisibility(0);
                    setLoadingMargin();
                }
                if (this.f43207f.getVisibility() != 8) {
                    this.f43207f.setVisibility(8);
                }
                if (this.f43204c.getVisibility() != 8) {
                    this.f43204c.setVisibility(8);
                }
                break;
            case 7:
                cancelUpdateProgressTimer();
                b();
                if (this.f43205d.getVisibility() != 0) {
                    this.f43205d.setVisibility(0);
                }
                if (this.f43206e.getVisibility() != 8) {
                    this.f43206e.setVisibility(8);
                }
                if (this.f43207f.getVisibility() != 8) {
                    this.f43207f.setVisibility(8);
                }
                if (this.f43204c.getVisibility() != 8) {
                    this.f43204c.setVisibility(8);
                }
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
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void reset() {
        cancelUpdateProgressTimer();
        this.f43205d.setProgress(0);
        this.f43205d.setSecondaryProgress(0);
        if (this.f43203b.getVisibility() != 0) {
            this.f43203b.setVisibility(0);
        }
        if (this.f43206e.getVisibility() != 8) {
            this.f43206e.setVisibility(8);
        }
        if (this.f43207f.getVisibility() != 8) {
            this.f43207f.setVisibility(8);
        }
        if (this.f43204c.getVisibility() != 8) {
            this.f43204c.setVisibility(8);
        }
    }

    public void setClarity(List<Clarity> list, int i10) {
        if (list == null || list.size() <= 1) {
            return;
        }
        this.f43209h = list;
        this.f43210i = i10;
        ArrayList arrayList = new ArrayList();
        for (Clarity clarity : list) {
            arrayList.add(clarity.grade + " " + clarity.f23791p);
        }
        ChangeClarityDialog changeClarityDialog = new ChangeClarityDialog(this.f43202a);
        this.f43211j = changeClarityDialog;
        changeClarityDialog.setClarityGrade(arrayList, i10);
        this.f43211j.setOnClarityCheckedListener(this);
        INiceVideoPlayer iNiceVideoPlayer = this.mNiceVideoPlayer;
        if (iNiceVideoPlayer != null) {
            iNiceVideoPlayer.setUp(list.get(i10).videoUrl, (Map<String, String>) null);
        }
    }

    public void setComplete() {
        b();
    }

    public void setControllerMargin(boolean z10, int i10) {
        this.f43213l = i10;
        if (i10 <= 0) {
            this.f43213l = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        }
        this.f43212k = z10;
        if (this.f43214m && this.f43206e.getVisibility() != 0) {
            this.f43206e.setVisibility(4);
        }
        if (!z10) {
            this.f43206e.setVisibility(0);
        }
        setLoadingMargin();
        this.f43214m = true;
    }

    public void setErrorMargin() {
        if (!this.f43212k && this.f43216o) {
            if (this.f43207f.getVisibility() != 0) {
                this.f43207f.setVisibility(0);
                return;
            }
            return;
        }
        this.f43216o = true;
        if (this.f43213l <= 0) {
            this.f43213l = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f43207f.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.bottomMargin = this.f43213l;
        this.f43207f.setLayoutParams(layoutParams);
        if (this.f43207f.getVisibility() != 0) {
            this.f43207f.setVisibility(0);
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setImage(int i10) {
        this.f43203b.setImageResource(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setLenght(long j10) {
    }

    public void setLoadingMargin() {
        if (this.f43212k && !this.f43215n) {
            this.f43215n = true;
            if (this.f43213l <= 0) {
                this.f43213l = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f43206e.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.bottomMargin = this.f43213l;
            this.f43206e.setLayoutParams(layoutParams);
            if (this.f43206e.getVisibility() != 0) {
                this.f43206e.setVisibility(0);
            }
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setNiceVideoPlayer(INiceVideoPlayer iNiceVideoPlayer) {
        super.setNiceVideoPlayer(iNiceVideoPlayer);
        List list = this.f43209h;
        if (list == null || list.size() <= 1) {
            return;
        }
        this.mNiceVideoPlayer.setUp(((Clarity) this.f43209h.get(this.f43210i)).videoUrl, (Map<String, String>) null);
    }

    public void setOnPlayerControllerListener(b bVar) {
    }

    public void setPause() {
        if (this.f43204c.getVisibility() != 0) {
            this.f43204c.setVisibility(0);
            this.f43204c.post(new Runnable() { // from class: pro.xworld.app.widget.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f43226a.setStartMargin();
                }
            });
        }
    }

    public void setRestart() {
        if (this.mNiceVideoPlayer.isPaused() || this.mNiceVideoPlayer.isBufferingPaused()) {
            this.mNiceVideoPlayer.restart();
        }
    }

    public void setStartMargin() {
        if (!this.f43212k && this.f43217p) {
            if (this.f43204c.getVisibility() != 0) {
                this.f43204c.setVisibility(0);
                return;
            }
            return;
        }
        this.f43217p = true;
        if (this.f43213l <= 0) {
            this.f43213l = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f43204c.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.bottomMargin = this.f43213l;
        this.f43204c.setLayoutParams(layoutParams);
        if (this.f43204c.getVisibility() != 0) {
            this.f43204c.setVisibility(0);
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setTitle(String str) {
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void showChangeBrightness(int i10) {
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void showChangePosition(long j10, int i10) {
        this.f43205d.setProgress(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void showChangeVolume(int i10) {
    }

    public void updatePlayState(int i10) {
        onPlayStateChanged(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void updateProgress() {
        long currentPosition = this.mNiceVideoPlayer.getCurrentPosition();
        long duration = this.mNiceVideoPlayer.getDuration();
        if (duration > 0) {
            this.f43205d.setEnabled(true);
            this.f43205d.setProgress((int) ((currentPosition * 100.0f) / duration));
        } else {
            this.f43205d.setEnabled(false);
        }
        int bufferPercentage = this.mNiceVideoPlayer.getBufferPercentage();
        if (bufferPercentage >= 95) {
            this.f43205d.setSecondaryProgress(bufferPercentage);
        } else {
            this.f43205d.setSecondaryProgress(bufferPercentage);
        }
    }
}
