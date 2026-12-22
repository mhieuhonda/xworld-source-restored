package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.widget.MediaController;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends c, Animatable, MediaController.MediaPlayerControl {

    public interface a {
    }

    void addAnimationListener(@NonNull a aVar);

    void followPageVisible(boolean z10, boolean z11);

    long getAllocationByteCount();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ Bitmap.Config getBitmapConfig();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getByteCount();

    String getComment();

    Bitmap getCurrentFrame();

    int getCurrentFrameIndex();

    int getCurrentLoop();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getExifOrientation();

    int getFrameByteCount();

    int getFrameDuration(int i10);

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ ImageFrom getImageFrom();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getInfo();

    long getInputSourceByteCount();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getKey();

    int getLoopCount();

    long getMetadataAllocationByteCount();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getMimeType();

    int getNumberOfFrames();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getOriginHeight();

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ int getOriginWidth();

    @NonNull
    Paint getPaint();

    int getPixel(int i10, int i11);

    void getPixels(@NonNull int[] iArr);

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    /* synthetic */ String getUri();

    boolean isAnimationCompleted();

    boolean isRecycled();

    void recycle();

    boolean removeAnimationListener(a aVar);

    void reset();

    void seekToFrame(int i10);

    Bitmap seekToFrameAndGet(int i10);

    Bitmap seekToPositionAndGet(int i10);

    void setLoopCount(int i10);

    void setSpeed(float f10);
}
