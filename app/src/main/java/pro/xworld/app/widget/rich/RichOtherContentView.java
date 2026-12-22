package pro.xworld.app.widget.rich;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import pro.xworld.app.net.bean.rich.RichOtherContent;

/* JADX INFO: loaded from: classes8.dex */
public class RichOtherContentView extends FrameLayout {
    public RichOtherContentView(@NonNull Context context) {
        super(context);
        a();
    }

    public final void a() {
    }

    public void show(RichOtherContent richOtherContent) {
        RichOtherContent.RichOther data = richOtherContent.getData();
        if (data == null) {
            return;
        }
        if (RichOtherContent.RichOtherStyle.HR == data.getStyle()) {
            View view = new View(getContext());
            view.setBackgroundColor(Color.parseColor("#999999"));
            addView(view, new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics())));
        }
    }

    public RichOtherContentView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public RichOtherContentView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }
}
