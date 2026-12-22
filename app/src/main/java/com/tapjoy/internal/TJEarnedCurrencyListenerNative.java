package com.tapjoy.internal;

import com.tapjoy.TJEarnedCurrencyListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJEarnedCurrencyListenerNative implements TJEarnedCurrencyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22307a;

    public TJEarnedCurrencyListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22307a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJEarnedCurrencyListenerNative(j10);
    }

    @t5
    public static native void onEarnedCurrencyNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJEarnedCurrencyListener
    public void onEarnedCurrency(String str, int i10) {
        onEarnedCurrencyNative(this.f22307a, str, i10);
    }
}
