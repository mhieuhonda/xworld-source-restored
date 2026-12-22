package w4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class b extends c {
    public b(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // w4.c
    public void b(int i10, int i11, int i12, Rect rect, Rect rect2) {
        Gravity.apply(i10, i11, i12, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        e();
        outline.setRoundRect(this.f47350h, getCornerRadius());
    }

    @Override // w4.c
    public boolean hasMipMap() {
        Bitmap bitmap = this.f47343a;
        return bitmap != null && bitmap.hasMipMap();
    }

    @Override // w4.c
    public void setMipMap(boolean z10) {
        Bitmap bitmap = this.f47343a;
        if (bitmap != null) {
            bitmap.setHasMipMap(z10);
            invalidateSelf();
        }
    }
}
