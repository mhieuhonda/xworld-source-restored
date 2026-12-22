package com.tapjoy.internal;

import com.tapjoy.TJAwardCurrencyListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJAwardCurrencyListenerNative implements TJAwardCurrencyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22305a;

    public TJAwardCurrencyListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22305a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJAwardCurrencyListenerNative(j10);
    }

    @t5
    public static native void onAwardCurrencyResponseFailureNative(long j10, String str);

    @t5
    public static native void onAwardCurrencyResponseNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJAwardCurrencyListener
    public void onAwardCurrencyResponse(String str, int i10) {
        onAwardCurrencyResponseNative(this.f22305a, str, i10);
    }

    @Override // com.tapjoy.TJAwardCurrencyListener
    public void onAwardCurrencyResponseFailure(String str) {
        onAwardCurrencyResponseFailureNative(this.f22305a, str);
    }
}
