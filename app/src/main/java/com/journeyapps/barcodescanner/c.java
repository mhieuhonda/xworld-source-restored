package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19537a = 2;
    protected Result mResult;
    protected v sourceData;

    public c(Result result, v vVar) {
        this.mResult = result;
        this.sourceData = vVar;
    }

    public static void a(Canvas canvas, Paint paint, ResultPoint resultPoint, ResultPoint resultPoint2, int i10) {
        if (resultPoint == null || resultPoint2 == null) {
            return;
        }
        float f10 = i10;
        canvas.drawLine(resultPoint.getX() / f10, resultPoint.getY() / f10, resultPoint2.getX() / f10, resultPoint2.getY() / f10, paint);
    }

    public static List<ResultPoint> transformResultPoints(List<ResultPoint> list, v vVar) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ResultPoint> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(vVar.translateResultPoint(it.next()));
        }
        return arrayList;
    }

    public BarcodeFormat getBarcodeFormat() {
        return this.mResult.getBarcodeFormat();
    }

    public Bitmap getBitmap() {
        return this.sourceData.getBitmap(null, 2);
    }

    public int getBitmapScaleFactor() {
        return 2;
    }

    public Bitmap getBitmapWithResultPoints(int i10) {
        Bitmap bitmap = getBitmap();
        List<ResultPoint> transformedResultPoints = getTransformedResultPoints();
        if (transformedResultPoints.isEmpty() || bitmap == null) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setColor(i10);
        if (transformedResultPoints.size() == 2) {
            paint.setStrokeWidth(4.0f);
            a(canvas, paint, transformedResultPoints.get(0), transformedResultPoints.get(1), 2);
            return bitmapCreateBitmap;
        }
        if (transformedResultPoints.size() == 4 && (this.mResult.getBarcodeFormat() == BarcodeFormat.UPC_A || this.mResult.getBarcodeFormat() == BarcodeFormat.EAN_13)) {
            a(canvas, paint, transformedResultPoints.get(0), transformedResultPoints.get(1), 2);
            a(canvas, paint, transformedResultPoints.get(2), transformedResultPoints.get(3), 2);
            return bitmapCreateBitmap;
        }
        paint.setStrokeWidth(10.0f);
        for (ResultPoint resultPoint : transformedResultPoints) {
            if (resultPoint != null) {
                canvas.drawPoint(resultPoint.getX() / 2.0f, resultPoint.getY() / 2.0f, paint);
            }
        }
        return bitmapCreateBitmap;
    }

    public byte[] getRawBytes() {
        return this.mResult.getRawBytes();
    }

    public Result getResult() {
        return this.mResult;
    }

    public Map<ResultMetadataType, Object> getResultMetadata() {
        return this.mResult.getResultMetadata();
    }

    public ResultPoint[] getResultPoints() {
        return this.mResult.getResultPoints();
    }

    public String getText() {
        return this.mResult.getText();
    }

    public long getTimestamp() {
        return this.mResult.getTimestamp();
    }

    public List<ResultPoint> getTransformedResultPoints() {
        return this.mResult.getResultPoints() == null ? Collections.EMPTY_LIST : transformResultPoints(Arrays.asList(this.mResult.getResultPoints()), this.sourceData);
    }

    public String toString() {
        return this.mResult.getText();
    }
}
