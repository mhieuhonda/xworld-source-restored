package com.journeyapps.barcodescanner;

import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;

/* JADX INFO: loaded from: classes5.dex */
public class m implements ResultPointCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f19592a;

    public m(k kVar) {
        this.f19592a = kVar;
    }

    @Override // com.google.zxing.ResultPointCallback
    public void foundPossibleResultPoint(ResultPoint resultPoint) {
        k kVar = this.f19592a;
        if (kVar != null) {
            kVar.foundPossibleResultPoint(resultPoint);
        }
    }

    public k getDecoder() {
        return this.f19592a;
    }

    public void setDecoder(k kVar) {
        this.f19592a = kVar;
    }

    public m() {
    }
}
