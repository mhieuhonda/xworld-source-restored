package ud;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import nd.d;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.request.Resize;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends d {
    @Override // nd.d
    /* synthetic */ String getKey();

    @NonNull
    Bitmap process(@NonNull Sketch sketch, @NonNull Bitmap bitmap, Resize resize, boolean z10);
}
