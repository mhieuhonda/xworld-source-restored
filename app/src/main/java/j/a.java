package j;

import android.app.Activity;
import android.widget.FrameLayout;
import i.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public a(Activity activity, d dVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        dVar.Sudelse.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setVisibility(4);
    }
}
