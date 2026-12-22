package pro.xworld.app.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseListPlayView extends FrameLayout {
    public BaseListPlayView(@NonNull Context context) {
        super(context);
    }

    public abstract void releaseMediaPlayer();

    public BaseListPlayView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseListPlayView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
