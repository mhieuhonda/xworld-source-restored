package pro.xworld.app.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class LargeImageView extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f43139d = "LargeImageView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f43141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f43142c;

    public class a extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BitmapRegionDecoder f43143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Rect[] f43144b;

        public a(BitmapRegionDecoder bitmapRegionDecoder, Rect[] rectArr) {
            this.f43143a = bitmapRegionDecoder;
            this.f43144b = rectArr;
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Object... objArr) {
            super.onProgressUpdate(objArr);
            int iIntValue = ((Integer) objArr[0]).intValue();
            Bitmap bitmap = (Bitmap) objArr[1];
            if (iIntValue < 0 || iIntValue >= LargeImageView.this.getChildCount()) {
                return;
            }
            String unused = LargeImageView.f43139d;
            if (bitmap != null) {
                ((ImageView) LargeImageView.this.getChildAt(iIntValue)).setImageBitmap(bitmap);
            }
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            int i10 = 0;
            while (true) {
                Rect[] rectArr = this.f43144b;
                if (i10 >= rectArr.length) {
                    return null;
                }
                Rect rect = rectArr[i10];
                System.currentTimeMillis();
                Bitmap bitmapDecodeRegion = this.f43143a.decodeRegion(rect, options);
                String unused = LargeImageView.f43139d;
                System.currentTimeMillis();
                publishProgress(Integer.valueOf(i10), bitmapDecodeRegion);
                i10++;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r22) {
            super.onPostExecute(r22);
            LargeImageView.this.setBackgroundColor(0);
            this.f43143a.recycle();
        }
    }

    public LargeImageView(Context context) {
        super(context);
        this.f43140a = 1024;
        setOrientation(1);
    }

    public final void b(Rect[] rectArr) {
        int i10 = getLayoutParams().width;
        for (Rect rect : rectArr) {
            ImageView imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            addView(imageView, new LinearLayout.LayoutParams(i10, (rect.height() * i10) / rect.width()));
        }
    }

    public final Rect[] c(int i10, int i11) {
        int i12 = this.f43140a;
        ImageView imageView = this.f43142c;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            i12 = (layoutParams.height * i10) / layoutParams.width;
        }
        ArrayList arrayList = new ArrayList();
        int i13 = -1;
        while (true) {
            if (!arrayList.isEmpty()) {
                i12 = this.f43140a;
            }
            int i14 = i11 - 1;
            int iMin = Math.min((r2 + i12) - 1, i14);
            Rect rect = new Rect(0, i13 + 1, i10, iMin);
            rect.toString();
            arrayList.add(rect);
            if (iMin >= i14) {
                return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
            }
            i13 = iMin;
        }
    }

    public final void d(BitmapRegionDecoder bitmapRegionDecoder) {
        a aVar = this.f43141b;
        if (aVar != null) {
            aVar.cancel(true);
            this.f43141b = null;
        }
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
        Rect[] rectArrC = c(bitmapRegionDecoder.getWidth(), bitmapRegionDecoder.getHeight());
        if (this.f43142c == null || rectArrC.length <= 0) {
            b(rectArrC);
        } else {
            b((Rect[]) Arrays.copyOfRange(rectArrC, 1, rectArrC.length));
        }
        a aVar2 = new a(bitmapRegionDecoder, rectArrC);
        this.f43141b = aVar2;
        aVar2.execute(new Void[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f43141b;
        if (aVar != null) {
            aVar.cancel(true);
            this.f43141b = null;
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        System.currentTimeMillis();
        BitmapRegionDecoder bitmapRegionDecoderNewInstance = null;
        try {
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(byteArray, 0, byteArray.length, false);
            System.currentTimeMillis();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        if (bitmapRegionDecoderNewInstance != null) {
            d(bitmapRegionDecoderNewInstance);
        }
    }

    public void setImagePath(String str) {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        try {
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(str, false);
        } catch (IOException e10) {
            e10.printStackTrace();
            bitmapRegionDecoderNewInstance = null;
        }
        if (bitmapRegionDecoderNewInstance != null) {
            d(bitmapRegionDecoderNewInstance);
        }
    }

    public void showCoverBitmap(Bitmap bitmap) {
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        if (height == 0 || width == 0) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.f43142c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        int i10 = getLayoutParams().width;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, (height * i10) / width);
        this.f43142c.setImageBitmap(bitmap);
        addView(this.f43142c, layoutParams);
    }
}
