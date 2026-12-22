package pro.xworld.app.views.strategy;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends RecyclerView.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42731b;

    public p(int i10, boolean z10) {
        this.f42730a = i10;
        this.f42731b = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.z state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = this.f42730a;
        outRect.left = i10;
        if (this.f42731b) {
            outRect.right = i10;
        }
    }

    public /* synthetic */ p(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? false : z10);
    }
}
