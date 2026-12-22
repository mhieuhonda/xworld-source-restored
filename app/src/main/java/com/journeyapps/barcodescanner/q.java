package com.journeyapps.barcodescanner;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.common.HybridBinarizer;

/* JADX INFO: loaded from: classes5.dex */
public class q extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19610c;

    public q(Reader reader) {
        super(reader);
        this.f19610c = true;
    }

    @Override // com.journeyapps.barcodescanner.k
    public BinaryBitmap toBitmap(LuminanceSource luminanceSource) {
        if (this.f19610c) {
            this.f19610c = false;
            return new BinaryBitmap(new HybridBinarizer(luminanceSource.invert()));
        }
        this.f19610c = true;
        return new BinaryBitmap(new HybridBinarizer(luminanceSource));
    }
}
