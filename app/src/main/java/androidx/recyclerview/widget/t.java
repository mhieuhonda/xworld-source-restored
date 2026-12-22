package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {
    public static int a(RecyclerView.z zVar, q qVar, View view, View view2, RecyclerView.o oVar, boolean z10) {
        if (oVar.getChildCount() == 0 || zVar.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(oVar.getPosition(view) - oVar.getPosition(view2)) + 1;
        }
        return Math.min(qVar.getTotalSpace(), qVar.getDecoratedEnd(view2) - qVar.getDecoratedStart(view));
    }

    public static int b(RecyclerView.z zVar, q qVar, View view, View view2, RecyclerView.o oVar, boolean z10, boolean z11) {
        if (oVar.getChildCount() == 0 || zVar.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (zVar.getItemCount() - Math.max(oVar.getPosition(view), oVar.getPosition(view2))) - 1) : Math.max(0, Math.min(oVar.getPosition(view), oVar.getPosition(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(qVar.getDecoratedEnd(view2) - qVar.getDecoratedStart(view)) / (Math.abs(oVar.getPosition(view) - oVar.getPosition(view2)) + 1))) + (qVar.getStartAfterPadding() - qVar.getDecoratedStart(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView.z zVar, q qVar, View view, View view2, RecyclerView.o oVar, boolean z10) {
        if (oVar.getChildCount() == 0 || zVar.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return zVar.getItemCount();
        }
        return (int) (((qVar.getDecoratedEnd(view2) - qVar.getDecoratedStart(view)) / (Math.abs(oVar.getPosition(view) - oVar.getPosition(view2)) + 1)) * zVar.getItemCount());
    }
}
