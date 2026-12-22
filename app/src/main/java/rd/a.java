package rd;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import nd.f;

/* JADX INFO: loaded from: classes7.dex */
public class a implements b {
    @Override // rd.b
    public void display(@NonNull f fVar, @NonNull Drawable drawable) {
        fVar.clearAnimation();
        fVar.setImageDrawable(drawable);
    }

    @Override // rd.b
    public int getDuration() {
        return 0;
    }

    @Override // rd.b
    public boolean isAlwaysUse() {
        return false;
    }

    @NonNull
    public String toString() {
        return "DefaultImageDisplayer";
    }
}
