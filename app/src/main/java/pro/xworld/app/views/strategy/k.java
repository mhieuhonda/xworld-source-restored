package pro.xworld.app.views.strategy;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends RecyclerView.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42672c;

    public k(int i10, int i11, int i12) {
        this.f42670a = i10;
        this.f42671b = i11;
        this.f42672c = i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.z state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i10 = this.f42670a;
        int i11 = childAdapterPosition % i10;
        int i12 = this.f42672c;
        outRect.left = (i11 * i12) / i10;
        outRect.right = i12 - (((i11 + 1) * i12) / i10);
        if (childAdapterPosition >= i10) {
            outRect.top = this.f42671b;
        }
    }
}
