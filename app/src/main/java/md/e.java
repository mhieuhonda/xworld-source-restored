package md;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import nd.f;
import net.mikaelzero.mojito.interfaces.ImageViewLoadFactory;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.SketchImageView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class e implements ImageViewLoadFactory {
    @Override // net.mikaelzero.mojito.interfaces.ImageViewLoadFactory
    public void loadContentFail(@NotNull View view, int i10) {
        if (view instanceof SketchImageView) {
            ((SketchImageView) view).displayResourceImage(i10);
        }
    }

    @Override // net.mikaelzero.mojito.interfaces.ImageViewLoadFactory
    public void loadSillContent(@NotNull final View view, @NotNull Uri uri) {
        if (view instanceof SketchImageView) {
            Sketch.with(view.getContext()).display(uri.getPath(), (SketchImageView) view).loadingImage(new wd.b() { // from class: md.d
                @Override // wd.b
                public final Drawable getDrawable(Context context, f fVar, net.mikaelzero.mojito.view.sketch.core.request.e eVar) {
                    return ((SketchImageView) view).getDrawable();
                }
            }).commit();
        }
    }

    @Override // net.mikaelzero.mojito.interfaces.ImageViewLoadFactory
    @NotNull
    public jd.a newContentLoader() {
        return new c();
    }
}
