package com.tapjoy.internal;

import com.tapjoy.TJVideoListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJVideoListenerNative implements TJVideoListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22312a;

    public TJVideoListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22312a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJVideoListenerNative(j10);
    }

    @t5
    public static native void onVideoCompleteNative(long j10);

    @t5
    public static native void onVideoErrorNative(long j10, int i10);

    @t5
    public static native void onVideoStartNative(long j10);

    @Override // com.tapjoy.TJVideoListener
    public void onVideoComplete() {
        onVideoCompleteNative(this.f22312a);
    }

    @Override // com.tapjoy.TJVideoListener
    public void onVideoError(int i10) {
        onVideoErrorNative(this.f22312a, i10);
    }

    @Override // com.tapjoy.TJVideoListener
    public void onVideoStart() {
        onVideoStartNative(this.f22312a);
    }
}
