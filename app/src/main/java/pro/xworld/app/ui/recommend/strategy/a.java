package pro.xworld.app.ui.recommend.strategy;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.CPLTask;
import pro.xworld.app.widget.RcmdImpView;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f40709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f40712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f40713e;

    public a(@NotNull List<CPLTask> items, @NotNull String strategy, int i10, @NotNull View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.f40709a = items;
        this.f40710b = strategy;
        this.f40711c = i10;
        this.f40712d = clickListener;
        this.f40713e = new ArrayList();
        int size = items.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f40713e.add(null);
        }
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NotNull ViewGroup container, int i10, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView((View) this.f40713e.get(i10));
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f40713e.size();
    }

    @Override // androidx.viewpager.widget.a
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, int i10) {
        EditorItemView editorItemView;
        Intrinsics.checkNotNullParameter(container, "container");
        CPLTask cPLTask = (CPLTask) this.f40709a.get(i10);
        RcmdImpView rcmdImpView = (RcmdImpView) this.f40713e.get(i10);
        if (rcmdImpView == null) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            EditorItemView editorItemView2 = new EditorItemView(context, this.f40711c);
            editorItemView2.setTag(cPLTask);
            editorItemView2.setOnClickListener(this.f40712d);
            RcmdImpView rcmdImpView2 = new RcmdImpView(container.getContext());
            rcmdImpView2.addView(editorItemView2, new LinearLayout.LayoutParams(-1, -1));
            this.f40713e.set(i10, rcmdImpView2);
            editorItemView = editorItemView2;
            rcmdImpView = rcmdImpView2;
        } else {
            View childAt = rcmdImpView.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type pro.xworld.app.ui.recommend.strategy.EditorItemView");
            editorItemView = (EditorItemView) childAt;
        }
        rcmdImpView.setCplTask(cPLTask);
        rcmdImpView.setPage("native_home_rcmd_list");
        rcmdImpView.setStrategy(this.f40710b);
        editorItemView.show(cPLTask);
        container.addView(rcmdImpView);
        return rcmdImpView;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }
}
