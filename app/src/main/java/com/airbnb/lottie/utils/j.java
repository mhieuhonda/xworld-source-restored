package com.airbnb.lottie.utils;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes3.dex */
public class j extends c implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.airbnb.lottie.h f17531l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17523d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17524e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17525f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17526g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f17527h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17528i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17529j = -2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f17530k = 2.1474836E9f;
    protected boolean running = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17532m = false;

    @Override // com.airbnb.lottie.utils.c
    public void a() {
        super.a();
        b(j());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        removeFrameCallback();
    }

    public void clearComposition() {
        this.f17531l = null;
        this.f17529j = -2.1474836E9f;
        this.f17530k = 2.1474836E9f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        postFrameCallback();
        if (this.f17531l == null || !isRunning()) {
            return;
        }
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.beginSection("LottieValueAnimator#doFrame");
        }
        float fI = (this.f17525f != 0 ? j10 - r2 : 0L) / i();
        float f10 = this.f17526g;
        if (j()) {
            fI = -fI;
        }
        float f11 = f10 + fI;
        boolean zContains = l.contains(f11, getMinFrame(), getMaxFrame());
        float f12 = this.f17526g;
        float fClamp = l.clamp(f11, getMinFrame(), getMaxFrame());
        this.f17526g = fClamp;
        if (this.f17532m) {
            fClamp = (float) Math.floor(fClamp);
        }
        this.f17527h = fClamp;
        this.f17525f = j10;
        if (zContains) {
            h(f12);
        } else if (getRepeatCount() == -1 || this.f17528i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f17524e = !this.f17524e;
                reverseAnimationSpeed();
            } else {
                float maxFrame = j() ? getMaxFrame() : getMinFrame();
                this.f17526g = maxFrame;
                this.f17527h = maxFrame;
            }
            this.f17525f = j10;
            h(f12);
            d();
            this.f17528i++;
        } else {
            float minFrame = this.f17523d < 0.0f ? getMinFrame() : getMaxFrame();
            this.f17526g = minFrame;
            this.f17527h = minFrame;
            removeFrameCallback();
            h(f12);
            b(j());
        }
        k();
        if (com.airbnb.lottie.d.isTraceEnabled()) {
            com.airbnb.lottie.d.endSection("LottieValueAnimator#doFrame");
        }
    }

    public void endAnimation() {
        removeFrameCallback();
        b(j());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float minFrame;
        float maxFrame;
        float minFrame2;
        if (this.f17531l == null) {
            return 0.0f;
        }
        if (j()) {
            minFrame = getMaxFrame() - this.f17527h;
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        } else {
            minFrame = this.f17527h - getMinFrame();
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        }
        return minFrame / (maxFrame - minFrame2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(getAnimatedValueAbsolute());
    }

    public float getAnimatedValueAbsolute() {
        com.airbnb.lottie.h hVar = this.f17531l;
        if (hVar == null) {
            return 0.0f;
        }
        return (this.f17527h - hVar.getStartFrame()) / (this.f17531l.getEndFrame() - this.f17531l.getStartFrame());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.airbnb.lottie.h hVar = this.f17531l;
        if (hVar == null) {
            return 0L;
        }
        return (long) hVar.getDuration();
    }

    public float getFrame() {
        return this.f17527h;
    }

    public float getMaxFrame() {
        com.airbnb.lottie.h hVar = this.f17531l;
        if (hVar == null) {
            return 0.0f;
        }
        float f10 = this.f17530k;
        return f10 == 2.1474836E9f ? hVar.getEndFrame() : f10;
    }

    public float getMinFrame() {
        com.airbnb.lottie.h hVar = this.f17531l;
        if (hVar == null) {
            return 0.0f;
        }
        float f10 = this.f17529j;
        return f10 == -2.1474836E9f ? hVar.getStartFrame() : f10;
    }

    public float getSpeed() {
        return this.f17523d;
    }

    public final void h(float f10) {
        if (this.f17532m && this.f17526g == f10) {
            return;
        }
        g();
    }

    public final float i() {
        com.airbnb.lottie.h hVar = this.f17531l;
        if (hVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / hVar.getFrameRate()) / Math.abs(this.f17523d);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.running;
    }

    public final boolean j() {
        return getSpeed() < 0.0f;
    }

    public final void k() {
        if (this.f17531l == null) {
            return;
        }
        float f10 = this.f17527h;
        if (f10 < this.f17529j || f10 > this.f17530k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f17529j), Float.valueOf(this.f17530k), Float.valueOf(this.f17527h)));
        }
    }

    public void pauseAnimation() {
        removeFrameCallback();
        c();
    }

    public void playAnimation() {
        this.running = true;
        f(j());
        setFrame((int) (j() ? getMaxFrame() : getMinFrame()));
        this.f17525f = 0L;
        this.f17528i = 0;
        postFrameCallback();
    }

    public void postFrameCallback() {
        if (isRunning()) {
            removeFrameCallback(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void removeFrameCallback() {
        removeFrameCallback(true);
    }

    public void resumeAnimation() {
        this.running = true;
        postFrameCallback();
        this.f17525f = 0L;
        if (j() && getFrame() == getMinFrame()) {
            setFrame(getMaxFrame());
        } else if (!j() && getFrame() == getMaxFrame()) {
            setFrame(getMinFrame());
        }
        e();
    }

    public void reverseAnimationSpeed() {
        setSpeed(-getSpeed());
    }

    public void setComposition(com.airbnb.lottie.h hVar) {
        boolean z10 = this.f17531l == null;
        this.f17531l = hVar;
        if (z10) {
            setMinAndMaxFrames(Math.max(this.f17529j, hVar.getStartFrame()), Math.min(this.f17530k, hVar.getEndFrame()));
        } else {
            setMinAndMaxFrames((int) hVar.getStartFrame(), (int) hVar.getEndFrame());
        }
        float f10 = this.f17527h;
        this.f17527h = 0.0f;
        this.f17526g = 0.0f;
        setFrame((int) f10);
        g();
    }

    public void setFrame(float f10) {
        if (this.f17526g == f10) {
            return;
        }
        float fClamp = l.clamp(f10, getMinFrame(), getMaxFrame());
        this.f17526g = fClamp;
        if (this.f17532m) {
            fClamp = (float) Math.floor(fClamp);
        }
        this.f17527h = fClamp;
        this.f17525f = 0L;
        g();
    }

    public void setMaxFrame(float f10) {
        setMinAndMaxFrames(this.f17529j, f10);
    }

    public void setMinAndMaxFrames(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        com.airbnb.lottie.h hVar = this.f17531l;
        float startFrame = hVar == null ? -3.4028235E38f : hVar.getStartFrame();
        com.airbnb.lottie.h hVar2 = this.f17531l;
        float endFrame = hVar2 == null ? Float.MAX_VALUE : hVar2.getEndFrame();
        float fClamp = l.clamp(f10, startFrame, endFrame);
        float fClamp2 = l.clamp(f11, startFrame, endFrame);
        if (fClamp == this.f17529j && fClamp2 == this.f17530k) {
            return;
        }
        this.f17529j = fClamp;
        this.f17530k = fClamp2;
        setFrame((int) l.clamp(this.f17527h, fClamp, fClamp2));
    }

    public void setMinFrame(int i10) {
        setMinAndMaxFrames(i10, (int) this.f17530k);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f17524e) {
            return;
        }
        this.f17524e = false;
        reverseAnimationSpeed();
    }

    public void setSpeed(float f10) {
        this.f17523d = f10;
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f17532m = z10;
    }

    public void removeFrameCallback(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.running = false;
        }
    }
}
