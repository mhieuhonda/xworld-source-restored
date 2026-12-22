package tech.sud.runtime.component.i;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import android.widget.MediaController;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.web3j.abi.datatypes.v;
import tech.sud.runtime.component.h.f;

/* JADX INFO: loaded from: classes8.dex */
public class c extends SurfaceView implements MediaController.MediaPlayerControl {
    private float A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f46366B;
    private a C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f46367D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f46368E;
    private String F;
    private boolean G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private MediaPlayer.OnCompletionListener f46369H;
    private MediaPlayer.OnErrorListener I;
    private MediaPlayer.OnBufferingUpdateListener J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f46370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f46371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f46372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f46373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f46374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f46375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f46376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f46377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f46378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f46379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f46380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f46381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    MediaPlayer.OnPreparedListener f46382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    SurfaceHolder.Callback f46383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f46384o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Uri f46385p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f46386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f46387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f46388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SurfaceHolder f46389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MediaPlayer f46390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f46391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f46392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private d f46393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f46394y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f46395z;

    public c(Context context, int i10) {
        super(context);
        this.f46384o = "VideoView";
        this.f46387r = 0;
        this.f46388s = 0;
        this.f46389t = null;
        this.f46390u = null;
        this.f46391v = 0;
        this.f46392w = 0;
        this.f46370a = null;
        this.f46371b = 0;
        this.f46372c = 0;
        this.f46373d = 0;
        this.f46374e = 0;
        this.f46375f = 0;
        this.f46376g = 0;
        this.f46377h = 0;
        this.f46378i = 0;
        this.f46379j = false;
        this.f46380k = 0;
        this.f46381l = 0;
        this.f46366B = 0;
        this.f46367D = false;
        this.f46368E = false;
        this.F = null;
        this.G = false;
        this.f46382m = new MediaPlayer.OnPreparedListener() { // from class: tech.sud.runtime.component.i.c.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                c.this.f46387r = 2;
                if (c.this.f46393x != null) {
                    c.this.f46393x.a(c.this.f46366B, mediaPlayer.getDuration(), mediaPlayer.getCurrentPosition());
                }
                c.this.f46391v = mediaPlayer.getVideoWidth();
                c.this.f46392w = mediaPlayer.getVideoHeight();
                int i11 = c.this.f46395z;
                if (i11 != 0) {
                    c.this.seekTo(i11);
                }
                c.this.f46390u.setVolume(c.this.A, c.this.A);
                if (c.this.f46388s == 3) {
                    c.this.start();
                }
            }
        };
        this.f46369H = new MediaPlayer.OnCompletionListener() { // from class: tech.sud.runtime.component.i.c.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                c.this.f46387r = 5;
                c.this.f46388s = 5;
                if (c.this.f46393x != null) {
                    c.this.f46393x.a(c.this.f46366B);
                }
            }
        };
        this.I = new MediaPlayer.OnErrorListener() { // from class: tech.sud.runtime.component.i.c.3
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i11, int i12) {
                f.b(c.this.f46384o, "Error: " + i11 + "," + i12);
                c.this.f46387r = -1;
                c.this.f46388s = -1;
                if (c.this.f46393x != null) {
                    c.this.f46393x.b(c.this.f46366B);
                    return true;
                }
                if (c.this.getWindowToken() != null) {
                    Resources resources = c.this.f46370a.getResources();
                    new AlertDialog.Builder(c.this.f46370a).setTitle(resources.getString(resources.getIdentifier("VideoView_error_title", v.TYPE_NAME, "android"))).setMessage(i11 == 200 ? resources.getIdentifier("VideoView_error_text_invalid_progressive_playback", v.TYPE_NAME, "android") : resources.getIdentifier("VideoView_error_text_unknown", v.TYPE_NAME, "android")).setPositiveButton(resources.getString(resources.getIdentifier("VideoView_error_button", v.TYPE_NAME, "android")), new DialogInterface.OnClickListener() { // from class: tech.sud.runtime.component.i.c.3.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i13) {
                            if (c.this.f46393x != null) {
                                c.this.f46393x.a(c.this.f46366B);
                            }
                        }
                    }).setCancelable(false).show();
                }
                return true;
            }
        };
        this.J = new MediaPlayer.OnBufferingUpdateListener() { // from class: tech.sud.runtime.component.i.c.4
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i11) {
                c.this.f46394y = i11;
            }
        };
        this.f46383n = new SurfaceHolder.Callback() { // from class: tech.sud.runtime.component.i.c.5
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
                boolean z10 = false;
                boolean z11 = c.this.f46388s == 3;
                if (c.this.f46391v == i12 && c.this.f46392w == i13) {
                    z10 = true;
                }
                if (c.this.f46390u != null && z11 && z10) {
                    if (c.this.f46395z != 0) {
                        c cVar = c.this;
                        cVar.seekTo(cVar.f46395z);
                    }
                    c.this.start();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                c.this.f46389t = surfaceHolder;
                c.this.e();
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                c.this.f46389t = null;
                c.this.a(true);
            }
        };
        this.f46366B = i10;
        this.f46370a = context;
        d();
        this.C = new a(context, this);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return this.f46390u.getAudioSessionId();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f46390u != null) {
            return this.f46394y;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (c()) {
            return this.f46390u.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (!c()) {
            this.f46386q = -1;
            return -1;
        }
        int i10 = this.f46386q;
        if (i10 > 0) {
            return i10;
        }
        int duration = this.f46390u.getDuration();
        this.f46386q = duration;
        return duration;
    }

    public a getVideoControlView() {
        return this.C;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return c() && this.f46390u.isPlaying();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        if (c() && this.f46390u.isPlaying()) {
            this.f46390u.pause();
            this.f46387r = 4;
        }
        this.f46388s = 4;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i10) {
        if (!c()) {
            this.f46395z = i10;
        } else {
            this.f46390u.seekTo(i10);
            this.f46395z = 0;
        }
    }

    public void setEventCallback(d dVar) {
        this.f46393x = dVar;
    }

    public void setKeepRatio(boolean z10) {
        this.G = z10;
    }

    public void setVideoFileName(String str) {
        if (str.startsWith("assets/")) {
            str = str.substring(7);
        }
        if (str.startsWith("/")) {
            this.f46368E = false;
        } else {
            this.F = str;
            this.f46368E = true;
        }
        a(Uri.fromFile(new File(str)), (Map<String, String>) null);
    }

    public void setVideoURL(String str) {
        this.f46368E = false;
        a(Uri.parse(str), (Map<String, String>) null);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setVisibility(int i10) {
        if (i10 == 4) {
            boolean zIsPlaying = isPlaying();
            this.f46367D = zIsPlaying;
            if (zIsPlaying) {
                this.f46395z = getCurrentPosition();
            }
        } else if (this.f46367D) {
            start();
            this.f46367D = false;
        }
        super.setVisibility(i10);
    }

    public void setVolume(float f10) {
        if (c()) {
            this.f46390u.setVolume(f10, f10);
        }
        this.A = f10;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        if (c()) {
            this.f46390u.start();
            this.f46387r = 3;
        }
        this.f46388s = 3;
    }

    private void d() {
        this.f46391v = 0;
        this.f46392w = 0;
        getHolder().addCallback(this.f46383n);
        getHolder().setType(3);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.f46387r = 0;
        this.f46388s = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f46389t == null) {
            return;
        }
        if (this.f46368E) {
            if (this.F == null) {
                return;
            }
        } else if (this.f46385p == null) {
            return;
        }
        a(false);
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f46390u = mediaPlayer;
            mediaPlayer.setOnPreparedListener(this.f46382m);
            this.f46390u.setOnCompletionListener(this.f46369H);
            this.f46390u.setOnErrorListener(this.I);
            this.f46390u.setOnBufferingUpdateListener(this.J);
            this.f46390u.setDisplay(this.f46389t);
            this.f46390u.setAudioStreamType(3);
            this.f46390u.setScreenOnWhilePlaying(true);
            this.f46386q = -1;
            this.f46394y = 0;
            if (this.f46368E) {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.f46370a.getAssets().openFd(this.F);
                this.f46390u.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            } else {
                this.f46390u.setDataSource(this.f46370a, this.f46385p);
            }
            this.f46390u.prepareAsync();
            this.f46387r = 1;
        } catch (IOException e10) {
            f.a(this.f46384o, "Unable to open content: " + this.f46385p, e10);
            this.f46387r = -1;
            this.f46388s = -1;
            this.I.onError(this.f46390u, 1, 0);
        } catch (IllegalArgumentException e11) {
            f.a(this.f46384o, "Unable to open content: " + this.f46385p, e11);
            this.f46387r = -1;
            this.f46388s = -1;
            this.I.onError(this.f46390u, 1, 0);
        }
    }

    public void b() {
        pause();
        d dVar = this.f46393x;
        if (dVar != null) {
            dVar.a(this.f46366B);
        }
    }

    public boolean c() {
        int i10;
        return (this.f46390u == null || (i10 = this.f46387r) == -1 || i10 == 0 || i10 == 1) ? false : true;
    }

    public void a(boolean z10, int i10, int i11) {
        this.f46379j = z10;
        this.C.a(z10);
        if (i10 != 0 && i11 != 0) {
            this.f46380k = i10;
            this.f46381l = i11;
        }
        a();
    }

    private void a(Uri uri, Map<String, String> map) {
        this.f46385p = uri;
        this.f46395z = 0;
        this.A = 1.0f;
        this.f46391v = 0;
        this.f46392w = 0;
        requestLayout();
        invalidate();
    }

    public void a() {
        if (this.f46379j) {
            a(0, 0, this.f46380k, this.f46381l);
        } else {
            a(this.f46371b, this.f46372c, this.f46373d, this.f46374e);
        }
    }

    public void a(int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = this.f46391v;
        if (i15 == 0 || (i14 = this.f46392w) == 0) {
            this.f46375f = i10;
            this.f46376g = i11;
            this.f46377h = i12;
            this.f46378i = i13;
        } else if (i12 != 0 && i13 != 0) {
            if (this.G) {
                int i16 = i15 * i13;
                int i17 = i12 * i14;
                if (i16 > i17) {
                    this.f46377h = i12;
                    this.f46378i = i17 / i15;
                } else if (i16 < i17) {
                    this.f46377h = i16 / i14;
                    this.f46378i = i13;
                }
                this.f46375f = ((i12 - this.f46377h) / 2) + i10;
                this.f46376g = ((i13 - this.f46378i) / 2) + i11;
            } else {
                this.f46375f = i10;
                this.f46376g = i11;
                this.f46377h = i12;
                this.f46378i = i13;
            }
        } else {
            this.f46375f = i10;
            this.f46376g = i11;
            this.f46377h = i15;
            this.f46378i = i14;
        }
        getHolder().setFixedSize(this.f46377h, this.f46378i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.f46375f;
        layoutParams.topMargin = this.f46376g;
        layoutParams.gravity = 51;
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        MediaPlayer mediaPlayer = this.f46390u;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f46390u.release();
            this.f46390u = null;
            this.f46387r = 0;
            if (z10) {
                this.f46388s = 0;
            }
        }
    }
}
