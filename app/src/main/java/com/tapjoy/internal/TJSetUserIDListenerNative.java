package com.tapjoy.internal;

import com.tapjoy.TJSetUserIDListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJSetUserIDListenerNative implements TJSetUserIDListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22310a;

    public TJSetUserIDListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22310a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJSetUserIDListenerNative(j10);
    }

    @t5
    public static native void onSetUserIDFailureNative(long j10, String str);

    @t5
    public static native void onSetUserIDSuccessNative(long j10);

    @Override // com.tapjoy.TJSetUserIDListener
    public void onSetUserIDFailure(String str) {
        onSetUserIDFailureNative(this.f22310a, str);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public void onSetUserIDSuccess() {
        onSetUserIDSuccessNative(this.f22310a);
    }
}
