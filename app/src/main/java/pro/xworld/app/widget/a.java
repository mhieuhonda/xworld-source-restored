package pro.xworld.app.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: pro.xworld.app.widget.a$a, reason: collision with other inner class name */
    public static class C0620a {
        public int height;
        public int width;
    }

    public static boolean a(int i10) {
        return i10 == 0 || i10 == -2;
    }

    public static void updateMeasureSpec(C0620a c0620a, float f10, ViewGroup.LayoutParams layoutParams, int i10, int i11) {
        if (f10 <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0620a.height = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0620a.width) - i10) / f10) + i11), c0620a.height), 1073741824);
        } else if (a(layoutParams.width)) {
            c0620a.width = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0620a.height) - i11) * f10) + i10), c0620a.width), 1073741824);
        }
    }
}
