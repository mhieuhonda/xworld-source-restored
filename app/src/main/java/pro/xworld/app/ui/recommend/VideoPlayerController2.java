package pro.xworld.app.ui.recommend;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xiao.nicevideoplayer.ChangeClarityDialog;
import com.xiao.nicevideoplayer.Clarity;
import com.xiao.nicevideoplayer.INiceVideoPlayer;
import com.xiao.nicevideoplayer.NiceUtil;
import com.xiao.nicevideoplayer.NiceVideoPlayerController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes8.dex */
public class VideoPlayerController2 extends NiceVideoPlayerController implements View.OnClickListener, ChangeClarityDialog.OnClarityChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f40557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f40558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f40559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f40560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProgressBar f40561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProgressBar f40562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f40563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f40564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f40565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f40566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ChangeClarityDialog f40567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f40568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f40569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f40570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f40571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f40572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f40573q;

    public interface a {
    }

    public VideoPlayerController2(Context context) {
        super(context);
        this.f40558b = context;
        a();
    }

    public final void a() {
        LayoutInflater.from(this.f40558b).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.f40560d = (ImageView) findViewById(R$id.center_start);
        this.f40559c = (ImageView) findViewById(R$id.image);
        this.f40557a = (TextView) findViewById(R$id.tv_duration);
        this.f40561e = (ProgressBar) findViewById(R$id.seek);
        this.f40562f = (ProgressBar) findViewById(R$id.pb_video_loading);
        this.f40563g = (LinearLayout) findViewById(R$id.error);
        TextView textView = (TextView) findViewById(R$id.retry);
        this.f40564h = textView;
        textView.setOnClickListener(this);
        this.f40561e.setVisibility(8);
    }

    public final void b() {
        this.f40561e.setProgress(0);
        this.f40561e.setSecondaryProgress(0);
        this.mNiceVideoPlayer.seekTo(0L);
        this.mNiceVideoPlayer.restart();
    }

    public void bringSeekFront() {
        this.f40561e.bringToFront();
    }

    public int getLayoutResId() {
        return R$layout.video_palyer_controller_recommend;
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
        return this.f40559c;
    }

    @Override // com.xiao.nicevideoplayer.ChangeClarityDialog.OnClarityChangedListener
    public void onClarityChanged(int i10) {
        Clarity clarity = (Clarity) this.f40565i.get(i10);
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
        if (view == this.f40564h) {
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
                if (this.f40561e.getVisibility() != 8) {
                    this.f40561e.setVisibility(8);
                }
                if (this.f40562f.getVisibility() != 8) {
                    this.f40562f.setVisibility(8);
                }
                if (this.f40563g.getVisibility() != 0) {
                    this.f40563g.setVisibility(4);
                    setErrorMargin();
                }
                break;
            case 1:
                if (this.f40562f.getVisibility() != 0 && this.f40570n) {
                    this.f40562f.setVisibility(0);
                    setLoadingMargin();
                }
                this.f40570n = true;
                if (this.f40563g.getVisibility() != 8) {
                    this.f40563g.setVisibility(8);
                }
                break;
            case 2:
                if (this.f40561e.getVisibility() != 0) {
                    this.f40561e.setVisibility(0);
                }
                startUpdateProgressTimer();
                break;
            case 3:
                if (this.f40561e.getVisibility() != 0) {
                    this.f40561e.setVisibility(0);
                }
                if (this.f40559c.getVisibility() != 8) {
                    this.f40559c.setVisibility(8);
                }
                if (this.f40562f.getVisibility() != 8) {
                    this.f40562f.setVisibility(8);
                }
                if (this.f40563g.getVisibility() != 8) {
                    this.f40563g.setVisibility(8);
                }
                break;
            case 4:
                if (this.f40561e.getVisibility() != 0) {
                    this.f40561e.setVisibility(0);
                }
                if (this.f40562f.getVisibility() != 8) {
                    this.f40562f.setVisibility(8);
                }
                if (this.f40563g.getVisibility() != 8) {
                    this.f40563g.setVisibility(8);
                }
                break;
            case 5:
            case 6:
                if (this.f40561e.getVisibility() != 0) {
                    this.f40561e.setVisibility(0);
                }
                if (this.f40562f.getVisibility() != 0) {
                    this.f40562f.setVisibility(0);
                    setLoadingMargin();
                }
                if (this.f40563g.getVisibility() != 8) {
                    this.f40563g.setVisibility(8);
                }
                break;
            case 7:
                cancelUpdateProgressTimer();
                b();
                if (this.f40561e.getVisibility() != 0) {
                    this.f40561e.setVisibility(0);
                }
                if (this.f40562f.getVisibility() != 8) {
                    this.f40562f.setVisibility(8);
                }
                if (this.f40563g.getVisibility() != 8) {
                    this.f40563g.setVisibility(8);
                }
                break;
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void reset() {
        cancelUpdateProgressTimer();
        this.f40561e.setProgress(0);
        this.f40561e.setSecondaryProgress(0);
        if (this.f40559c.getVisibility() != 0) {
            this.f40559c.setVisibility(0);
        }
        if (this.f40562f.getVisibility() != 8) {
            this.f40562f.setVisibility(8);
        }
        if (this.f40563g.getVisibility() != 8) {
            this.f40563g.setVisibility(8);
        }
    }

    public void setClarity(List<Clarity> list, int i10) {
        if (list == null || list.size() <= 1) {
            return;
        }
        this.f40565i = list;
        this.f40566j = i10;
        ArrayList arrayList = new ArrayList();
        for (Clarity clarity : list) {
            arrayList.add(clarity.grade + " " + clarity.f23791p);
        }
        ChangeClarityDialog changeClarityDialog = new ChangeClarityDialog(this.f40558b);
        this.f40567k = changeClarityDialog;
        changeClarityDialog.setClarityGrade(arrayList, i10);
        this.f40567k.setOnClarityCheckedListener(this);
        INiceVideoPlayer iNiceVideoPlayer = this.mNiceVideoPlayer;
        if (iNiceVideoPlayer != null) {
            iNiceVideoPlayer.setUp(list.get(i10).videoUrl, (Map<String, String>) null);
        }
    }

    public void setComplete() {
        b();
    }

    public void setControllerMargin(boolean z10, int i10) {
        this.f40569m = i10;
        if (i10 <= 0) {
            this.f40569m = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        }
        this.f40568l = z10;
        if (this.f40570n && this.f40562f.getVisibility() != 0) {
            this.f40562f.setVisibility(4);
        }
        if (!z10) {
            this.f40562f.setVisibility(0);
        }
        setLoadingMargin();
        this.f40570n = true;
    }

    public void setDuration(long j10) {
        this.f40557a.setText(NiceUtil.formatTime(j10));
    }

    public void setErrorMargin() {
        if (!this.f40568l && this.f40572p) {
            if (this.f40563g.getVisibility() != 0) {
                this.f40563g.setVisibility(0);
                return;
            }
            return;
        }
        this.f40572p = true;
        if (this.f40569m <= 0) {
            this.f40569m = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f40563g.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.bottomMargin = this.f40569m;
        this.f40563g.setLayoutParams(layoutParams);
        if (this.f40563g.getVisibility() != 0) {
            this.f40563g.setVisibility(0);
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setImage(int i10) {
        this.f40559c.setImageResource(i10);
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setLenght(long j10) {
    }

    public void setLoadingMargin() {
        if (this.f40568l && !this.f40571o) {
            this.f40571o = true;
            if (this.f40569m <= 0) {
                this.f40569m = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f40562f.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.bottomMargin = this.f40569m;
            this.f40562f.setLayoutParams(layoutParams);
            if (this.f40562f.getVisibility() != 0) {
                this.f40562f.setVisibility(0);
            }
        }
    }

    @Override // com.xiao.nicevideoplayer.NiceVideoPlayerController
    public void setNiceVideoPlayer(INiceVideoPlayer iNiceVideoPlayer) {
        super.setNiceVideoPlayer(iNiceVideoPlayer);
        List list = this.f40565i;
        if (list == null || list.size() <= 1) {
            return;
        }
        this.mNiceVideoPlayer.setUp(((Clarity) this.f40565i.get(this.f40566j)).videoUrl, (Map<String, String>) null);
    }

    public void setOnPlayerControllerListener(a aVar) {
    }

    public void setPause() {
    }

    public void setRestart() {
        if (this.mNiceVideoPlayer.isPaused() || this.mNiceVideoPlayer.isBufferingPaused()) {
            this.mNiceVideoPlayer.restart();
        }
    }

    public void setStartMargin() {
        if (!this.f40568l && this.f40573q) {
            if (this.f40560d.getVisibility() != 0) {
                this.f40560d.setVisibility(0);
                return;
            }
            return;
        }
        this.f40573q = true;
        if (this.f40569m <= 0) {
            this.f40569m = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f40560d.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.bottomMargin = this.f40569m;
        this.f40560d.setLayoutParams(layoutParams);
        if (this.f40560d.getVisibility() != 0) {
            this.f40560d.setVisibility(0);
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
        this.f40561e.setProgress(i10);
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
            this.f40561e.setEnabled(true);
            this.f40561e.setProgress((int) ((currentPosition * 100.0f) / duration));
        } else {
            this.f40561e.setEnabled(false);
        }
        int bufferPercentage = this.mNiceVideoPlayer.getBufferPercentage();
        if (bufferPercentage >= 95) {
            this.f40561e.setSecondaryProgress(bufferPercentage);
        } else {
            this.f40561e.setSecondaryProgress(bufferPercentage);
        }
        this.f40557a.setText(NiceUtil.formatTime(duration - currentPosition));
    }
}
