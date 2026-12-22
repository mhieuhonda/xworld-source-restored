package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJConnectListenerNative implements TJConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22306a;

    public TJConnectListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22306a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJConnectListenerNative(j10);
    }

    @t5
    public static native void onConnectFailureNative(long j10);

    @t5
    public static native void onConnectSuccessNative(long j10);

    @Override // com.tapjoy.TJConnectListener
    public void onConnectFailure() {
        onConnectFailureNative(this.f22306a);
    }

    @Override // com.tapjoy.TJConnectListener
    public void onConnectSuccess() {
        onConnectSuccessNative(this.f22306a);
    }
}
