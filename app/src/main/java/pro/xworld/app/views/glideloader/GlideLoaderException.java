package pro.xworld.app.views.glideloader;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lpro/xworld/app/views/glideloader/GlideLoaderException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "getErrorDrawable", "()Landroid/graphics/drawable/Drawable;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlideLoaderException extends RuntimeException {
    private final Drawable errorDrawable;

    public GlideLoaderException(Drawable drawable) {
        this.errorDrawable = drawable;
    }

    public final Drawable getErrorDrawable() {
        return this.errorDrawable;
    }
}
