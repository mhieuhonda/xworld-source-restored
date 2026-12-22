package com.tapjoy.internal;

import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TJPlacementListenerNative implements TJPlacementListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22309a;

    public TJPlacementListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f22309a = j10;
    }

    @t5
    public static Object create(long j10) {
        return new TJPlacementListenerNative(j10);
    }

    @t5
    public static native void onClickNative(long j10, TJPlacement tJPlacement, String str);

    @t5
    public static native void onContentDismissNative(long j10, TJPlacement tJPlacement, String str);

    @t5
    public static native void onContentReadyNative(long j10, TJPlacement tJPlacement, String str);

    @t5
    public static native void onContentShowNative(long j10, TJPlacement tJPlacement, String str);

    @t5
    public static native void onPurchaseRequestNative(long j10, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4);

    @t5
    public static native void onRequestFailureNative(long j10, TJPlacement tJPlacement, String str, int i10, String str2);

    @t5
    public static native void onRequestSuccessNative(long j10, TJPlacement tJPlacement, String str);

    @t5
    public static native void onRewardRequestNative(long j10, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4, int i10);

    @Override // com.tapjoy.TJPlacementListener
    public void onClick(TJPlacement tJPlacement) {
        onClickNative(this.f22309a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentDismiss(TJPlacement tJPlacement) {
        onContentDismissNative(this.f22309a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentReady(TJPlacement tJPlacement) {
        onContentReadyNative(this.f22309a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentShow(TJPlacement tJPlacement) {
        onContentShowNative(this.f22309a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
        onPurchaseRequestNative(this.f22309a, tJPlacement, tJPlacement.getName(), tJActionRequest, tJActionRequest.getRequestId(), tJActionRequest.getToken(), str);
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        onRequestFailureNative(this.f22309a, tJPlacement, tJPlacement.getName(), tJError.code, tJError.message);
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRequestSuccess(TJPlacement tJPlacement) {
        onRequestSuccessNative(this.f22309a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i10) {
        onRewardRequestNative(this.f22309a, tJPlacement, tJPlacement.getName(), tJActionRequest, tJActionRequest.getRequestId(), tJActionRequest.getToken(), str, i10);
    }
}
