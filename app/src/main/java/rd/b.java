package rd;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import nd.f;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    public static final int DEFAULT_ANIMATION_DURATION = 400;

    void display(@NonNull f fVar, @NonNull Drawable drawable);

    int getDuration();

    boolean isAlwaysUse();
}
