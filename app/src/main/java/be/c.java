package be;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.ImageType;
import net.mikaelzero.mojito.view.sketch.core.decode.h;
import net.mikaelzero.mojito.view.sketch.core.decode.j;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;
import qd.d;
import xd.p;
import yd.f;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Point f16183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageType f16185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BitmapRegionDecoder f16186e;

    public c(@NonNull String str, @NonNull Point point, ImageType imageType, int i10, @NonNull BitmapRegionDecoder bitmapRegionDecoder) {
        this.f16184c = str;
        this.f16183b = point;
        this.f16185d = imageType;
        this.f16182a = i10;
        this.f16186e = bitmapRegionDecoder;
    }

    public static c build(Context context, String str, boolean z10) throws Throwable {
        p pVarMatch = p.match(context, str);
        if (pVarMatch == null) {
            throw new IllegalArgumentException("Unknown scheme uri. " + str);
        }
        InputStream inputStream = null;
        try {
            d dataSource = pVarMatch.getDataSource(context, str, null);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            h.decodeBitmap(dataSource, options);
            Point point = new Point(options.outWidth, options.outHeight);
            j orientationCorrector = Sketch.with(context).getConfiguration().getOrientationCorrector();
            int exifOrientation = !z10 ? orientationCorrector.readExifOrientation(options.outMimeType, dataSource) : 0;
            orientationCorrector.rotateSize(point, exifOrientation);
            try {
                inputStream = dataSource.getInputStream();
                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, false);
                f.close(inputStream);
                return new c(str, point, ImageType.valueOfMimeType(options.outMimeType), exifOrientation, bitmapRegionDecoderNewInstance);
            } catch (Throwable th2) {
                f.close(inputStream);
                throw th2;
            }
        } catch (GetDataSourceException e10) {
            throw new IllegalArgumentException("Can not be generated DataSource.  " + str, e10);
        }
    }

    public Bitmap decodeRegion(Rect rect, BitmapFactory.Options options) {
        if (this.f16186e == null || !isReady()) {
            return null;
        }
        return this.f16186e.decodeRegion(rect, options);
    }

    public int getExifOrientation() {
        return this.f16182a;
    }

    @NonNull
    public Point getImageSize() {
        return this.f16183b;
    }

    public ImageType getImageType() {
        return this.f16185d;
    }

    @NonNull
    public String getImageUri() {
        return this.f16184c;
    }

    public boolean isReady() {
        BitmapRegionDecoder bitmapRegionDecoder = this.f16186e;
        return (bitmapRegionDecoder == null || bitmapRegionDecoder.isRecycled()) ? false : true;
    }

    public void recycle() {
        if (this.f16186e == null || !isReady()) {
            return;
        }
        this.f16186e.recycle();
        this.f16186e = null;
    }
}
