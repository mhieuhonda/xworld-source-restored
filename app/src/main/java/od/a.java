package od;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void clear();

    void close();

    Bitmap get(int i10, int i11, @NonNull Bitmap.Config config);

    Bitmap getDirty(int i10, int i11, @NonNull Bitmap.Config config);

    int getMaxSize();

    @NonNull
    Bitmap getOrMake(int i10, int i11, @NonNull Bitmap.Config config);

    int getSize();

    boolean isClosed();

    boolean isDisabled();

    boolean put(@NonNull Bitmap bitmap);

    void setDisabled(boolean z10);

    void setSizeMultiplier(float f10);

    void trimMemory(int i10);
}
