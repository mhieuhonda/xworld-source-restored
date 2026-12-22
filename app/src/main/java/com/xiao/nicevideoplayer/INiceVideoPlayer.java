package com.xiao.nicevideoplayer;

import android.content.res.AssetFileDescriptor;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface INiceVideoPlayer {
    void continueFromLastPosition(boolean z10);

    void enterFullScreen();

    void enterTinyWindow();

    boolean exitFullScreen();

    boolean exitTinyWindow();

    int getBufferPercentage();

    long getCurrentPosition();

    long getDuration();

    int getMaxVolume();

    int getPlayerType();

    float getSpeed(float f10);

    long getTcpSpeed();

    int getVolume();

    boolean isBufferingPaused();

    boolean isBufferingPlaying();

    boolean isCompleted();

    boolean isError();

    boolean isFullScreen();

    boolean isIdle();

    boolean isNormal();

    boolean isPaused();

    boolean isPlaying();

    boolean isPrepared();

    boolean isPreparing();

    boolean isTinyWindow();

    void pause();

    void release();

    void releasePlayer();

    void restart();

    void seekTo(long j10);

    void setSpeed(float f10);

    void setUp(AssetFileDescriptor assetFileDescriptor, String str);

    void setUp(String str, Map<String, String> map);

    void setVolume(int i10);

    void start();

    void start(long j10);
}
