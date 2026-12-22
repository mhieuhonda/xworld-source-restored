package j6;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.q1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends RecyclerView.c0 {
    public b(FrameLayout frameLayout) {
        super(frameLayout);
    }

    public static b b(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(q1.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new b(frameLayout);
    }

    public FrameLayout c() {
        return (FrameLayout) this.itemView;
    }
}
