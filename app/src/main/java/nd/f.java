package nd;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.j;
import net.mikaelzero.mojito.view.sketch.core.request.y;
import xd.p;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    void clearAnimation();

    net.mikaelzero.mojito.view.sketch.core.request.f displayAssetImage(@NonNull String str);

    net.mikaelzero.mojito.view.sketch.core.request.f displayContentImage(@NonNull String str);

    net.mikaelzero.mojito.view.sketch.core.request.f displayImage(@NonNull String str);

    net.mikaelzero.mojito.view.sketch.core.request.f displayResourceImage(int i10);

    net.mikaelzero.mojito.view.sketch.core.request.b getDisplayCache();

    net.mikaelzero.mojito.view.sketch.core.request.d getDisplayListener();

    j getDownloadProgressListener();

    Drawable getDrawable();

    ViewGroup.LayoutParams getLayoutParams();

    @NonNull
    net.mikaelzero.mojito.view.sketch.core.request.e getOptions();

    int getPaddingBottom();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingTop();

    @NonNull
    Resources getResources();

    ImageView.ScaleType getScaleType();

    boolean isUseSmallerThumbnails();

    boolean isZoomEnabled();

    void onReadyDisplay(p pVar);

    boolean redisplay(y yVar);

    void setDisplayCache(@NonNull net.mikaelzero.mojito.view.sketch.core.request.b bVar);

    void setDisplayListener(net.mikaelzero.mojito.view.sketch.core.request.d dVar);

    void setDownloadProgressListener(j jVar);

    void setImageDrawable(Drawable drawable);

    void setOptions(net.mikaelzero.mojito.view.sketch.core.request.e eVar);

    void startAnimation(Animation animation);
}
