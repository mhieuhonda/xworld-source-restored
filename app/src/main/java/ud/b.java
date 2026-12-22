package ud;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.q;
import net.mikaelzero.mojito.view.sketch.core.request.Resize;

/* JADX INFO: loaded from: classes7.dex */
public class b implements a {
    @Override // ud.a, nd.d
    public String getKey() {
        return "Resize";
    }

    @Override // ud.a
    @NonNull
    public Bitmap process(@NonNull Sketch sketch, @NonNull Bitmap bitmap, Resize resize, boolean z10) {
        if (bitmap.isRecycled() || resize == null || resize.getWidth() == 0 || resize.getHeight() == 0 || (bitmap.getWidth() == resize.getWidth() && bitmap.getHeight() == resize.getHeight())) {
            return bitmap;
        }
        q.a aVarCalculator = sketch.getConfiguration().getResizeCalculator().calculator(bitmap.getWidth(), bitmap.getHeight(), resize.getWidth(), resize.getHeight(), resize.getScaleType(), resize.getMode() == Resize.Mode.EXACTLY_SAME);
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = z10 ? Bitmap.Config.ARGB_4444 : Bitmap.Config.ARGB_8888;
        }
        Bitmap orMake = sketch.getConfiguration().getBitmapPool().getOrMake(aVarCalculator.imageWidth, aVarCalculator.imageHeight, config);
        new Canvas(orMake).drawBitmap(bitmap, aVarCalculator.srcRect, aVarCalculator.destRect, (Paint) null);
        return orMake;
    }

    @NonNull
    public String toString() {
        return "ResizeImageProcessor";
    }
}
