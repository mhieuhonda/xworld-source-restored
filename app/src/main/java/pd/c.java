package pd;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends nd.d {
    Bitmap get(int i10, int i11, Bitmap.Config config);

    @Override // nd.d
    /* synthetic */ String getKey();

    int getSize(Bitmap bitmap);

    String logBitmap(int i10, int i11, Bitmap.Config config);

    String logBitmap(Bitmap bitmap);

    void put(Bitmap bitmap);

    Bitmap removeLast();
}
