package com.journeyapps.barcodescanner;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class k implements ResultPointCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Reader f19590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f19591b = new ArrayList();

    public k(Reader reader) {
        this.f19590a = reader;
    }

    public Result decode(LuminanceSource luminanceSource) {
        return decode(toBitmap(luminanceSource));
    }

    @Override // com.google.zxing.ResultPointCallback
    public void foundPossibleResultPoint(ResultPoint resultPoint) {
        this.f19591b.add(resultPoint);
    }

    public List<ResultPoint> getPossibleResultPoints() {
        return new ArrayList(this.f19591b);
    }

    public Reader getReader() {
        return this.f19590a;
    }

    public BinaryBitmap toBitmap(LuminanceSource luminanceSource) {
        return new BinaryBitmap(new HybridBinarizer(luminanceSource));
    }

    public Result decode(BinaryBitmap binaryBitmap) {
        this.f19591b.clear();
        try {
            Reader reader = this.f19590a;
            if (reader instanceof MultiFormatReader) {
                Result resultDecodeWithState = ((MultiFormatReader) reader).decodeWithState(binaryBitmap);
                this.f19590a.reset();
                return resultDecodeWithState;
            }
            Result resultDecode = reader.decode(binaryBitmap);
            this.f19590a.reset();
            return resultDecode;
        } catch (Exception unused) {
            this.f19590a.reset();
            return null;
        } catch (Throwable th2) {
            this.f19590a.reset();
            throw th2;
        }
    }
}
