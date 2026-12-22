package un;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    void afterDispatchDraw(Canvas canvas);

    void beforeDispatchDraw(Canvas canvas);

    boolean isCustomRound();

    boolean onDraw(Canvas canvas);

    void onLayout(int i10, int i11, int i12, int i13);

    void setBackground(Drawable drawable);

    void setBackgroundColor(int i10);

    void setBackgroundDrawable(Drawable drawable);

    void setBackgroundResource(int i10);

    void setNativeDrawable(@NotNull Drawable drawable);
}
