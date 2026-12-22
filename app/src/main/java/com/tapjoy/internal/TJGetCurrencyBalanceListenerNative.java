package com.tapjoy.internal;

import com.tapjoy.TJGetCurrencyBalanceListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJGetCurrencyBalanceListenerNative implements TJGetCurrencyBalanceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22308a;

    public TJGetCurrencyBalanceListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22308a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJGetCurrencyBalanceListenerNative(j10);
    }

    @t5
    public static native void onGetCurrencyBalanceResponseFailureNative(long j10, String str);

    @t5
    public static native void onGetCurrencyBalanceResponseNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJGetCurrencyBalanceListener
    public void onGetCurrencyBalanceResponse(String str, int i10) {
        onGetCurrencyBalanceResponseNative(this.f22308a, str, i10);
    }

    @Override // com.tapjoy.TJGetCurrencyBalanceListener
    public void onGetCurrencyBalanceResponseFailure(String str) {
        onGetCurrencyBalanceResponseFailureNative(this.f22308a, str);
    }
}
