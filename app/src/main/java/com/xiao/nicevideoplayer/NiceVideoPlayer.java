package com.xiao.nicevideoplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xb.library.stats.StatsHelper;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes6.dex */
public class NiceVideoPlayer extends FrameLayout implements INiceVideoPlayer, TextureView.SurfaceTextureListener {
    public static final int MODE_FULL_SCREEN = 11;
    public static final int MODE_NORMAL = 10;
    public static final int MODE_TINY_WINDOW = 12;
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_PORTRAIT = 1;
    public static final int STATE_BUFFERING_PAUSED = 6;
    public static final int STATE_BUFFERING_PLAYING = 5;
    public static final int STATE_COMPLETED = 7;
    public static final int STATE_ERROR = -1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_PAUSED = 4;
    public static final int STATE_PLAYING = 3;
    public static final int STATE_PREPARED = 2;
    public static final int STATE_PREPARING = 1;
    public static final int TYPE_IJK = 111;
    public static final int TYPE_NATIVE = 222;
    private long analyzemaxduration;
    private AssetFileDescriptor asset;
    private String assetTag;
    private boolean continueFromLastPosition;
    private boolean fitVideo;
    private AudioManager mAudioManager;
    private int mBufferPercentage;
    private FrameLayout mContainer;
    private Context mContext;
    private NiceVideoPlayerController mController;
    private int mCurrentMode;
    private int mCurrentState;
    private IMediaPlayer.OnCompletionListener mExtOnCompletionListener;
    private IMediaPlayer.OnErrorListener mExtOnErrorListener;
    private IMediaPlayer.OnInfoListener mExtOnInfoListener;
    private IMediaPlayer.OnPreparedListener mExtOnPreparedListener;
    private IMediaPlayer.OnVideoSizeChangedListener mExtOnVideoSizeChangedListener;
    private int mFullScreenOrientation;
    private Map<String, String> mHeaders;
    private boolean mLooping;
    private IMediaPlayer mMediaPlayer;
    private IMediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    private IMediaPlayer.OnCompletionListener mOnCompletionListener;
    private IMediaPlayer.OnErrorListener mOnErrorListener;
    private IMediaPlayer.OnInfoListener mOnInfoListener;
    private IMediaPlayer.OnPreparedListener mOnPreparedListener;
    private IMediaPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener;
    private int mPlayerType;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private NiceTextureView mTextureView;
    private String mUrl;
    private VideoCallback mVideoCallback;
    private boolean needAudio;
    private long probesize;
    private long skipToPosition;

    public interface VideoCallback {
        void onEnterFullScreen();

        void onExitFullScreen();
    }

    public NiceVideoPlayer(Context context) {
        this(context, null);
    }

    private void addTextureView() {
        this.mContainer.removeView(this.mTextureView);
        this.mContainer.addView(this.mTextureView, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    private void init() {
        this.mContainer = new FrameLayout(this.mContext);
        setBackgroundColor(-16777216);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
    }

    private void initAudioManager() {
        if (this.needAudio && this.mAudioManager == null) {
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            this.mAudioManager = audioManager;
            audioManager.requestAudioFocus(null, 3, 1);
        }
    }

    private void initMediaPlayer() {
        if (this.mMediaPlayer == null) {
            if (this.mPlayerType != 222) {
                IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
                this.mMediaPlayer = ijkMediaPlayer;
                ijkMediaPlayer.setOption(1, "analyzemaxduration", this.analyzemaxduration);
                ((IjkMediaPlayer) this.mMediaPlayer).setOption(1, "probesize", this.probesize);
                ((IjkMediaPlayer) this.mMediaPlayer).setOption(1, "flush_packets", 1L);
                ((IjkMediaPlayer) this.mMediaPlayer).setOption(4, "packet-buffering", 0L);
                ((IjkMediaPlayer) this.mMediaPlayer).setOption(4, "framedrop", 1L);
                ((IjkMediaPlayer) this.mMediaPlayer).setOption(1, "analyzeduration", 1L);
            } else {
                this.mMediaPlayer = new AndroidMediaPlayer();
            }
            this.mMediaPlayer.setAudioStreamType(3);
            this.mMediaPlayer.setLooping(this.mLooping);
        }
    }

    private void initTextureView() {
        if (this.mTextureView == null) {
            NiceTextureView niceTextureView = new NiceTextureView(this.mContext.getApplicationContext());
            this.mTextureView = niceTextureView;
            niceTextureView.setSurfaceTextureListener(this);
        }
    }

    private void openMediaPlayer() {
        if ((this.mUrl == null && this.asset == null) || this.mMediaPlayer == null) {
            return;
        }
        this.mContainer.setKeepScreenOn(true);
        this.mMediaPlayer.setOnPreparedListener(this.mOnPreparedListener);
        this.mMediaPlayer.setOnVideoSizeChangedListener(this.mOnVideoSizeChangedListener);
        this.mMediaPlayer.setOnCompletionListener(this.mOnCompletionListener);
        this.mMediaPlayer.setOnErrorListener(this.mOnErrorListener);
        this.mMediaPlayer.setOnInfoListener(this.mOnInfoListener);
        this.mMediaPlayer.setOnBufferingUpdateListener(this.mOnBufferingUpdateListener);
        try {
            if (this.mUrl != null) {
                this.mMediaPlayer.setDataSource(this.mContext.getApplicationContext(), Uri.parse(this.mUrl), this.mHeaders);
            } else {
                AssetFileDescriptor assetFileDescriptor = this.asset;
                if (assetFileDescriptor != null) {
                    this.mMediaPlayer.setDataSource(new RawDataSourceProvider(assetFileDescriptor));
                }
            }
            if (this.mSurface == null) {
                this.mSurface = new Surface(this.mSurfaceTexture);
            }
            this.mMediaPlayer.setSurface(this.mSurface);
            this.mMediaPlayer.prepareAsync();
            this.mCurrentState = 1;
            NiceVideoPlayerController niceVideoPlayerController = this.mController;
            if (niceVideoPlayerController != null) {
                niceVideoPlayerController.onPlayStateChanged(1);
            }
            LogUtil.d("STATE_PREPARING");
        } catch (IOException e10) {
            e = e10;
            e.printStackTrace();
            LogUtil.e("打开播放器发生错误", e);
        } catch (IllegalStateException e11) {
            e = e11;
            e.printStackTrace();
            LogUtil.e("打开播放器发生错误", e);
        }
    }

    public void addViewToContainer(View view, FrameLayout.LayoutParams layoutParams) {
        this.mContainer.addView(view, layoutParams);
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void continueFromLastPosition(boolean z10) {
        this.continueFromLastPosition = z10;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void enterFullScreen() {
        if (this.mCurrentMode == 11) {
            return;
        }
        NiceUtil.hideActionBar(this.mContext);
        NiceUtil.hideNavigationBar(this.mContext);
        if (this.mFullScreenOrientation == 1) {
            NiceUtil.scanForActivity(this.mContext).setRequestedOrientation(1);
        } else {
            NiceUtil.scanForActivity(this.mContext).setRequestedOrientation(0);
        }
        ViewGroup viewGroup = (ViewGroup) NiceUtil.scanForActivity(this.mContext).findViewById(android.R.id.content);
        if (this.mCurrentMode == 12) {
            viewGroup.removeView(this.mContainer);
        } else {
            removeView(this.mContainer);
        }
        viewGroup.addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        this.mCurrentMode = 11;
        NiceVideoPlayerController niceVideoPlayerController = this.mController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.onPlayModeChanged(11);
        }
        LogUtil.d("MODE_FULL_SCREEN");
        VideoCallback videoCallback = this.mVideoCallback;
        if (videoCallback != null) {
            videoCallback.onEnterFullScreen();
        }
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void enterTinyWindow() {
        if (this.mCurrentMode == 12) {
            return;
        }
        removeView(this.mContainer);
        ViewGroup viewGroup = (ViewGroup) NiceUtil.scanForActivity(this.mContext).findViewById(android.R.id.content);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (NiceUtil.getScreenWidth(this.mContext) * 0.6f), (int) (((NiceUtil.getScreenWidth(this.mContext) * 0.6f) * 9.0f) / 16.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = NiceUtil.dp2px(this.mContext, 8.0f);
        layoutParams.bottomMargin = NiceUtil.dp2px(this.mContext, 8.0f);
        viewGroup.addView(this.mContainer, layoutParams);
        this.mCurrentMode = 12;
        NiceVideoPlayerController niceVideoPlayerController = this.mController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.onPlayModeChanged(12);
        }
        LogUtil.d("MODE_TINY_WINDOW");
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean exitFullScreen() {
        if (this.mCurrentMode != 11) {
            return false;
        }
        NiceUtil.showActionBar(this.mContext);
        NiceUtil.showNavigationBar(this.mContext);
        NiceUtil.scanForActivity(this.mContext).setRequestedOrientation(1);
        ((ViewGroup) NiceUtil.scanForActivity(this.mContext).findViewById(android.R.id.content)).removeView(this.mContainer);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        this.mCurrentMode = 10;
        NiceVideoPlayerController niceVideoPlayerController = this.mController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.onPlayModeChanged(10);
        }
        LogUtil.d("MODE_NORMAL");
        VideoCallback videoCallback = this.mVideoCallback;
        if (videoCallback != null) {
            videoCallback.onExitFullScreen();
        }
        return true;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean exitTinyWindow() {
        if (this.mCurrentMode != 12) {
            return false;
        }
        ((ViewGroup) NiceUtil.scanForActivity(this.mContext).findViewById(android.R.id.content)).removeView(this.mContainer);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        this.mCurrentMode = 10;
        NiceVideoPlayerController niceVideoPlayerController = this.mController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.onPlayModeChanged(10);
        }
        LogUtil.d("MODE_NORMAL");
        return true;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public int getBufferPercentage() {
        return this.mBufferPercentage;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public long getCurrentPosition() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public long getDuration() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public int getMaxVolume() {
        AudioManager audioManager;
        if (!this.needAudio || (audioManager = this.mAudioManager) == null) {
            return 0;
        }
        return audioManager.getStreamMaxVolume(3);
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public int getPlayerType() {
        return this.mPlayerType;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public float getSpeed(float f10) {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer instanceof IjkMediaPlayer) {
            return ((IjkMediaPlayer) iMediaPlayer).getSpeed(f10);
        }
        return 0.0f;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public long getTcpSpeed() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer instanceof IjkMediaPlayer) {
            return ((IjkMediaPlayer) iMediaPlayer).getTcpSpeed();
        }
        return 0L;
    }

    public NiceTextureView getTextureView() {
        return this.mTextureView;
    }

    public int getVideoHeight() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    public int getVideoWidth() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public int getVolume() {
        AudioManager audioManager;
        if (!this.needAudio || (audioManager = this.mAudioManager) == null) {
            return 0;
        }
        return audioManager.getStreamVolume(3);
    }

    public FrameLayout getmContainer() {
        return this.mContainer;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isBufferingPaused() {
        return this.mCurrentState == 6;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isBufferingPlaying() {
        return this.mCurrentState == 5;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isCompleted() {
        return this.mCurrentState == 7;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isError() {
        return this.mCurrentState == -1;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isFullScreen() {
        return this.mCurrentMode == 11;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isIdle() {
        return this.mCurrentState == 0;
    }

    public boolean isLooping() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        return iMediaPlayer != null && iMediaPlayer.isLooping();
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isNormal() {
        return this.mCurrentMode == 10;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isPaused() {
        return this.mCurrentState == 4;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isPlaying() {
        return this.mCurrentState == 3;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isPrepared() {
        return this.mCurrentState == 2;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isPreparing() {
        return this.mCurrentState == 1;
    }

    public boolean isReleased() {
        return this.mMediaPlayer == null;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public boolean isTinyWindow() {
        return this.mCurrentMode == 12;
    }

    public void needFitVideo() {
        this.fitVideo = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        SurfaceTexture surfaceTexture2 = this.mSurfaceTexture;
        if (surfaceTexture2 != null) {
            this.mTextureView.setSurfaceTexture(surfaceTexture2);
        } else {
            this.mSurfaceTexture = surfaceTexture;
            openMediaPlayer();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return this.mSurfaceTexture == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void pause() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer == null) {
            return;
        }
        if (this.mCurrentState == 3) {
            iMediaPlayer.pause();
            this.mCurrentState = 4;
            NiceVideoPlayerController niceVideoPlayerController = this.mController;
            if (niceVideoPlayerController != null) {
                niceVideoPlayerController.onPlayStateChanged(4);
            }
            LogUtil.d("STATE_PAUSED");
        }
        if (this.mCurrentState == 5) {
            this.mMediaPlayer.pause();
            this.mCurrentState = 6;
            NiceVideoPlayerController niceVideoPlayerController2 = this.mController;
            if (niceVideoPlayerController2 != null) {
                niceVideoPlayerController2.onPlayStateChanged(6);
            }
            LogUtil.d("STATE_BUFFERING_PAUSED");
        }
        IMediaPlayer.OnInfoListener onInfoListener = this.mExtOnInfoListener;
        if (onInfoListener != null) {
            onInfoListener.onInfo(this.mMediaPlayer, -1, -1);
        }
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void release() {
        if (this.continueFromLastPosition) {
            if (isPlaying() || isBufferingPlaying() || isBufferingPaused() || isPaused()) {
                String str = this.mUrl;
                NiceUtil.savePlayPosition(this.mContext, (str == null && (str = this.assetTag) == null) ? "asset" : str, getCurrentPosition());
            } else if (isCompleted()) {
                String str2 = this.mUrl;
                NiceUtil.savePlayPosition(this.mContext, (str2 == null && (str2 = this.assetTag) == null) ? "asset" : str2, 0L);
            }
        }
        if (isFullScreen()) {
            exitFullScreen();
        }
        if (isTinyWindow()) {
            exitTinyWindow();
        }
        this.mCurrentMode = 10;
        NiceVideoPlayerController niceVideoPlayerController = this.mController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.reset();
        }
        try {
            this.asset.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        releasePlayer();
    }

    public void releaseManager() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
            this.mAudioManager = null;
        }
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.release();
            this.mMediaPlayer = null;
        }
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void releasePlayer() {
        new Thread() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (NiceVideoPlayer.this.mAudioManager != null) {
                    NiceVideoPlayer.this.mAudioManager.abandonAudioFocus(null);
                    NiceVideoPlayer.this.mAudioManager = null;
                }
                if (NiceVideoPlayer.this.mMediaPlayer != null) {
                    NiceVideoPlayer.this.mMediaPlayer.release();
                    NiceVideoPlayer.this.mMediaPlayer = null;
                }
            }
        }.start();
        this.mContainer.removeView(this.mTextureView);
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.mSurfaceTexture = null;
        }
        this.mCurrentState = 0;
    }

    public void releaseView() {
        try {
            this.asset.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.mContainer.removeView(this.mTextureView);
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.mSurfaceTexture = null;
        }
        this.mCurrentState = 0;
    }

    public void removeViewFromContainer(View view) {
        this.mContainer.removeView(view);
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void restart() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer == null) {
            return;
        }
        int i10 = this.mCurrentState;
        if (i10 == 4) {
            iMediaPlayer.start();
            this.mCurrentState = 3;
            NiceVideoPlayerController niceVideoPlayerController = this.mController;
            if (niceVideoPlayerController != null) {
                niceVideoPlayerController.onPlayStateChanged(3);
            }
            LogUtil.d("STATE_PLAYING");
            return;
        }
        if (i10 == 6) {
            iMediaPlayer.start();
            this.mCurrentState = 5;
            NiceVideoPlayerController niceVideoPlayerController2 = this.mController;
            if (niceVideoPlayerController2 != null) {
                niceVideoPlayerController2.onPlayStateChanged(5);
            }
            LogUtil.d("STATE_BUFFERING_PLAYING");
            return;
        }
        if (i10 == 7 || i10 == -1) {
            this.skipToPosition = 0L;
            iMediaPlayer.reset();
            openMediaPlayer();
        } else {
            LogUtil.d("NiceVideoPlayer在mCurrentState == " + this.mCurrentState + "时不能调用restart()方法.");
        }
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void seekTo(long j10) {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.seekTo(j10);
        }
    }

    public void setAudio(boolean z10) {
        this.needAudio = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.mContainer.setBackgroundColor(i10);
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setController(NiceVideoPlayerController niceVideoPlayerController) {
        NiceVideoPlayerController niceVideoPlayerController2 = this.mController;
        if (niceVideoPlayerController2 != null) {
            niceVideoPlayerController2.reset();
        }
        this.mContainer.removeView(this.mController);
        this.mController = niceVideoPlayerController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.reset();
            this.mController.setNiceVideoPlayer(this);
            this.mContainer.addView(this.mController, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void setControllerWithoutAttach(NiceVideoPlayerController niceVideoPlayerController) {
        NiceVideoPlayerController niceVideoPlayerController2 = this.mController;
        if (niceVideoPlayerController2 != null) {
            niceVideoPlayerController2.reset();
        }
        this.mController = niceVideoPlayerController;
        if (niceVideoPlayerController != null) {
            niceVideoPlayerController.reset();
            this.mController.setNiceVideoPlayer(this);
        }
    }

    public void setFullScreenOrientation(int i10) {
        this.mFullScreenOrientation = i10;
    }

    public void setLooping(boolean z10) {
        this.mLooping = z10;
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.setLooping(z10);
        }
    }

    public void setMute(boolean z10) {
        AudioManager audioManager;
        if (this.needAudio && (audioManager = this.mAudioManager) != null) {
            if (z10) {
                audioManager.adjustStreamVolume(3, -100, 0);
            } else {
                audioManager.adjustStreamVolume(3, 100, 0);
            }
        }
    }

    public void setOnCompletionListener(IMediaPlayer.OnCompletionListener onCompletionListener) {
        this.mExtOnCompletionListener = onCompletionListener;
    }

    public void setOnErrorListener(IMediaPlayer.OnErrorListener onErrorListener) {
        this.mExtOnErrorListener = onErrorListener;
    }

    public void setOnInfoListener(IMediaPlayer.OnInfoListener onInfoListener) {
        this.mExtOnInfoListener = onInfoListener;
    }

    public void setOnPreparedListener(IMediaPlayer.OnPreparedListener onPreparedListener) {
        this.mExtOnPreparedListener = onPreparedListener;
    }

    public void setOnVideoSizeChangedListener(IMediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.mExtOnVideoSizeChangedListener = onVideoSizeChangedListener;
    }

    public void setPlayerType(int i10) {
        this.mPlayerType = i10;
    }

    public void setProbeValue(long j10, long j11) {
        this.analyzemaxduration = j10;
        this.probesize = j11;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void setSpeed(float f10) {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer instanceof IjkMediaPlayer) {
            ((IjkMediaPlayer) iMediaPlayer).setSpeed(f10);
        } else {
            LogUtil.d("只有IjkPlayer才能设置播放速度");
        }
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void setUp(String str, Map<String, String> map) {
        this.mUrl = str;
        this.mHeaders = map;
        this.asset = null;
        this.assetTag = null;
    }

    public void setVideoCallback(VideoCallback videoCallback) {
        this.mVideoCallback = videoCallback;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void setVolume(int i10) {
        AudioManager audioManager;
        if (this.needAudio && (audioManager = this.mAudioManager) != null) {
            audioManager.setStreamVolume(3, i10, 0);
        }
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void start() {
        if (this.mCurrentState != 0) {
            LogUtil.d("NiceVideoPlayer只有在mCurrentState == STATE_IDLE时才能调用start方法.");
            return;
        }
        NiceVideoPlayerManager.instance().setCurrentNiceVideoPlayer(this);
        initAudioManager();
        initMediaPlayer();
        initTextureView();
        addTextureView();
    }

    public NiceVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPlayerType = TYPE_IJK;
        this.mCurrentState = 0;
        this.mCurrentMode = 10;
        this.mLooping = false;
        this.continueFromLastPosition = true;
        this.probesize = StatsHelper.MAX_LOG_FILE_LENGTH;
        this.analyzemaxduration = 100L;
        this.needAudio = true;
        this.mOnPreparedListener = new IMediaPlayer.OnPreparedListener() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.1
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                String str;
                if (NiceVideoPlayer.this.mCurrentState != 3) {
                    NiceVideoPlayer.this.mCurrentState = 2;
                }
                if (NiceVideoPlayer.this.mController != null) {
                    NiceVideoPlayer.this.mController.onPlayStateChanged(2);
                }
                LogUtil.d("onPrepared ——> STATE_PREPARED");
                iMediaPlayer.start();
                if (NiceVideoPlayer.this.continueFromLastPosition) {
                    if (NiceVideoPlayer.this.mUrl == null) {
                        str = NiceVideoPlayer.this.assetTag;
                        if (str == null) {
                            str = "asset";
                        }
                    } else {
                        str = NiceVideoPlayer.this.mUrl;
                    }
                    iMediaPlayer.seekTo(NiceUtil.getSavedPlayPosition(NiceVideoPlayer.this.mContext, str));
                }
                if (NiceVideoPlayer.this.skipToPosition != 0) {
                    iMediaPlayer.seekTo(NiceVideoPlayer.this.skipToPosition);
                }
                if (NiceVideoPlayer.this.mExtOnPreparedListener != null) {
                    NiceVideoPlayer.this.mExtOnPreparedListener.onPrepared(iMediaPlayer);
                }
            }
        };
        this.mOnVideoSizeChangedListener = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.2
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i10, int i11, int i12, int i13) {
                if (NiceVideoPlayer.this.fitVideo) {
                    NiceVideoPlayer.this.mTextureView.adaptVideoSize(i10, i11, true);
                } else {
                    NiceVideoPlayer.this.mTextureView.adaptVideoSize(i10, i11);
                }
                LogUtil.d("onVideoSizeChanged ——> width：" + i10 + "， height：" + i11);
                if (NiceVideoPlayer.this.mExtOnVideoSizeChangedListener != null) {
                    NiceVideoPlayer.this.mExtOnVideoSizeChangedListener.onVideoSizeChanged(iMediaPlayer, i10, i11, i12, i13);
                }
            }
        };
        this.mOnCompletionListener = new IMediaPlayer.OnCompletionListener() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.3
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                if (NiceVideoPlayer.this.mMediaPlayer == null) {
                    return;
                }
                if (NiceVideoPlayer.this.mMediaPlayer.isLooping()) {
                    LogUtil.d("onCompletion ——> Looping");
                } else {
                    NiceVideoPlayer.this.mCurrentState = 7;
                    if (NiceVideoPlayer.this.mController != null) {
                        NiceVideoPlayer.this.mController.onPlayStateChanged(NiceVideoPlayer.this.mCurrentState);
                    }
                    LogUtil.d("onCompletion ——> STATE_COMPLETED");
                    NiceVideoPlayer.this.mContainer.setKeepScreenOn(false);
                }
                if (NiceVideoPlayer.this.mExtOnCompletionListener != null) {
                    NiceVideoPlayer.this.mExtOnCompletionListener.onCompletion(iMediaPlayer);
                }
            }
        };
        this.mOnErrorListener = new IMediaPlayer.OnErrorListener() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.4
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i10, int i11) {
                if (i10 != -38 && i10 != Integer.MIN_VALUE && i11 != -38 && i11 != Integer.MIN_VALUE) {
                    NiceVideoPlayer.this.mCurrentState = -1;
                    if (NiceVideoPlayer.this.mController != null) {
                        NiceVideoPlayer.this.mController.onPlayStateChanged(NiceVideoPlayer.this.mCurrentState);
                    }
                    LogUtil.d("onError ——> STATE_ERROR ———— what：" + i10 + ", extra: " + i11);
                }
                if (NiceVideoPlayer.this.mExtOnErrorListener == null) {
                    return true;
                }
                NiceVideoPlayer.this.mExtOnErrorListener.onError(iMediaPlayer, i10, i11);
                return true;
            }
        };
        this.mOnInfoListener = new IMediaPlayer.OnInfoListener() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.5
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i10, int i11) {
                if (i10 == 3) {
                    NiceVideoPlayer.this.mCurrentState = 3;
                    if (NiceVideoPlayer.this.mController != null) {
                        NiceVideoPlayer.this.mController.onPlayStateChanged(NiceVideoPlayer.this.mCurrentState);
                    }
                    if (NiceVideoPlayer.this.mMediaPlayer != null) {
                        LogUtil.d("onInfo ——> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING, isPlaying: " + NiceVideoPlayer.this.mMediaPlayer.isPlaying());
                    }
                } else if (i10 == 701) {
                    if (NiceVideoPlayer.this.mCurrentState == 4 || NiceVideoPlayer.this.mCurrentState == 6) {
                        NiceVideoPlayer.this.mCurrentState = 6;
                        LogUtil.d("onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED");
                    } else {
                        NiceVideoPlayer.this.mCurrentState = 5;
                        LogUtil.d("onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING");
                    }
                    if (NiceVideoPlayer.this.mController != null) {
                        NiceVideoPlayer.this.mController.onPlayStateChanged(NiceVideoPlayer.this.mCurrentState);
                    }
                } else if (i10 == 702) {
                    if (NiceVideoPlayer.this.mCurrentState == 5) {
                        NiceVideoPlayer.this.mCurrentState = 3;
                        if (NiceVideoPlayer.this.mController != null) {
                            NiceVideoPlayer.this.mController.onPlayStateChanged(NiceVideoPlayer.this.mCurrentState);
                        }
                        LogUtil.d("onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                    }
                    if (NiceVideoPlayer.this.mCurrentState == 6) {
                        NiceVideoPlayer.this.mCurrentState = 4;
                        if (NiceVideoPlayer.this.mController != null) {
                            NiceVideoPlayer.this.mController.onPlayStateChanged(NiceVideoPlayer.this.mCurrentState);
                        }
                        LogUtil.d("onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED");
                    }
                } else if (i10 == 10001) {
                    if (NiceVideoPlayer.this.mTextureView != null) {
                        NiceVideoPlayer.this.mTextureView.setRotation(i11);
                        LogUtil.d("视频旋转角度：" + i11);
                    }
                } else if (i10 == 801) {
                    LogUtil.d("视频不能seekTo，为直播视频");
                } else {
                    LogUtil.d("onInfo ——> what：" + i10);
                }
                if (NiceVideoPlayer.this.mExtOnInfoListener == null) {
                    return true;
                }
                NiceVideoPlayer.this.mExtOnInfoListener.onInfo(iMediaPlayer, i10, i11);
                return true;
            }
        };
        this.mOnBufferingUpdateListener = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.xiao.nicevideoplayer.NiceVideoPlayer.6
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i10) {
                NiceVideoPlayer.this.mBufferPercentage = i10;
            }
        };
        this.mContext = context;
        init();
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void setUp(AssetFileDescriptor assetFileDescriptor, String str) {
        this.asset = assetFileDescriptor;
        this.assetTag = str;
        this.mUrl = null;
        this.mHeaders = null;
    }

    @Override // com.xiao.nicevideoplayer.INiceVideoPlayer
    public void start(long j10) {
        this.skipToPosition = j10;
        start();
    }
}
