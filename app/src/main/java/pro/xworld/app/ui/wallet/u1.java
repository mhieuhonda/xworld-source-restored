package pro.xworld.app.ui.wallet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import cn.a4;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.TransferHistory;

/* JADX INFO: loaded from: classes8.dex */
public final class u1 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f41173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f41175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout f41176d;

    public static final class a extends RecyclerView.c0 {
        public a(FrameLayout frameLayout) {
            super(frameLayout);
        }
    }

    public u1(@NotNull List<TransferHistory> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f41173a = items;
        this.f41174b = -2;
    }

    public final View getFooterView() {
        return this.f41175c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f41173a.size() + (this.f41175c != null ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return i10 == viewPosForLoading() ? this.f41174b : super.getItemViewType(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.c0 holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() != -2) {
            a2 a2Var = holder instanceof a2 ? (a2) holder : null;
            if (a2Var != null) {
                a2Var.show((TransferHistory) this.f41173a.get(i10));
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.f41176d;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.removeAllViews();
        View view = this.f41175c;
        Intrinsics.checkNotNull(view);
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f41175c);
        }
        FrameLayout frameLayout2 = this.f41176d;
        Intrinsics.checkNotNull(frameLayout2);
        frameLayout2.addView(this.f41175c, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.c0 onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 != -2) {
            a4 a4VarInflate = a4.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(a4VarInflate, "inflate(...)");
            return new a2(a4VarInflate);
        }
        if (this.f41176d == null) {
            FrameLayout frameLayout = new FrameLayout(parent.getContext());
            this.f41176d = frameLayout;
            frameLayout.setLayoutParams(new RecyclerView.p(-1, -2));
        }
        FrameLayout frameLayout2 = this.f41176d;
        Intrinsics.checkNotNull(frameLayout2);
        return new a(frameLayout2);
    }

    public final void setFooterView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f41175c = view;
    }

    public final int viewPosForLoading() {
        return this.f41173a.size();
    }
}
