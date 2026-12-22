package pro.xworld.app.adapter.rich;

import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes7.dex */
public class a extends RecyclerView.c0 {
    protected int paragraphMargin;

    public a(@NonNull View view) {
        super(view);
        this.paragraphMargin = (int) TypedValue.applyDimension(1, 15.0f, view.getResources().getDisplayMetrics());
    }

    public static int indexOfMedia(List<RichContent> list, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < list.size() && i12 < i10; i12++) {
            if (list.get(i12).isMedia()) {
                i11++;
            }
        }
        return i11;
    }
}
