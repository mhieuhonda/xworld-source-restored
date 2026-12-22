package ae;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface l {
    void clean();

    float getFillZoomScale();

    float getFullZoomScale();

    float getInitZoomScale();

    float getMaxZoomScale();

    float getMinZoomScale();

    float getOriginZoomScale();

    float[] getZoomScales();

    void reset(@NonNull Context context, @NonNull i iVar, ImageView.ScaleType scaleType, float f10, boolean z10);
}
