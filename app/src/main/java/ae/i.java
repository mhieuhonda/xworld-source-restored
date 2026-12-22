package ae;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    @NonNull
    public h viewSize = new h();

    @NonNull
    public h imageSize = new h();

    @NonNull
    public h drawableSize = new h();

    public void a() {
        this.viewSize.set(0, 0);
        this.imageSize.set(0, 0);
        this.drawableSize.set(0, 0);
    }

    public boolean b() {
        return this.viewSize.isEmpty() || this.imageSize.isEmpty() || this.drawableSize.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(ImageView imageView) {
        Drawable lastDrawable;
        int width = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
        int height = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
        if (width == 0 || height == 0 || (lastDrawable = yd.f.getLastDrawable(imageView.getDrawable())) == 0) {
            return;
        }
        int intrinsicWidth = lastDrawable.getIntrinsicWidth();
        int intrinsicHeight = lastDrawable.getIntrinsicHeight();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            return;
        }
        this.viewSize.set(width, height);
        this.drawableSize.set(intrinsicWidth, intrinsicHeight);
        if (!(lastDrawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.c) || (lastDrawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.g)) {
            this.imageSize.set(intrinsicWidth, intrinsicHeight);
        } else {
            net.mikaelzero.mojito.view.sketch.core.drawable.c cVar = (net.mikaelzero.mojito.view.sketch.core.drawable.c) lastDrawable;
            this.imageSize.set(cVar.getOriginWidth(), cVar.getOriginHeight());
        }
    }
}
