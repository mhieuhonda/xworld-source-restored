package pro.xworld.app.views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes8.dex */
public class i0 implements AbsListView.OnScrollListener {
    public static final int DISABLE = 3;
    public static final int FINISHED = 2;
    public static final int REFRESHING = 1;
    public static final int TAP_TO_REFRESH = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f42270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ProgressBar f42271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f42272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f42274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnClickListener f42275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42276g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f42277h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f42278i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f42279j = new ArrayList();

    public class a extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.o f42280a;

        public a(RecyclerView.o oVar) {
            this.f42280a = oVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            int itemCount;
            int i12;
            super.onScrolled(recyclerView, i10, i11);
            if (recyclerView == null || i0.this.f42273d == 2) {
                return;
            }
            if (i0.this.f42278i >= 0) {
                itemCount = i0.this.f42278i;
                i12 = i0.this.f42276g;
            } else {
                itemCount = this.f42280a.getItemCount() - 1;
                i12 = i0.this.f42276g;
            }
            int i13 = itemCount - i12;
            RecyclerView.o oVar = this.f42280a;
            if (oVar instanceof LinearLayoutManager) {
                if (((LinearLayoutManager) oVar).findLastVisibleItemPosition() >= i13) {
                    i0.this.onLoad();
                }
            } else if (oVar instanceof StaggeredGridLayoutManager) {
                int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) oVar).findLastVisibleItemPositions(null);
                if (iArrFindLastVisibleItemPositions.length <= 0 || iArrFindLastVisibleItemPositions[iArrFindLastVisibleItemPositions.length - 1] < i13) {
                    return;
                }
                i0.this.onLoad();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i0.this.f42273d == 0) {
                i0.this.onLoad();
            } else if (i0.this.f42275f != null) {
                i0.this.f42275f.onClick(i0.this.f42270a);
            }
        }

        public /* synthetic */ b(i0 i0Var, a aVar) {
            this();
        }
    }

    public interface c {
        void onLoad();
    }

    public i0(ListView listView) {
        View viewInflate = LayoutInflater.from(listView.getContext()).inflate(R$layout.load_listview_footer, (ViewGroup) listView, false);
        this.f42270a = viewInflate;
        this.f42271b = (ProgressBar) viewInflate.findViewById(R$id.iv_progress);
        this.f42272c = (TextView) this.f42270a.findViewById(R$id.pull_to_load_text);
        this.f42270a.setOnClickListener(new b(this, null));
        listView.addFooterView(this.f42270a);
        listView.setOnScrollListener(this);
        measureView(this.f42270a);
        disable();
    }

    public static void measureView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i10 = layoutParams.height;
        view.measure(childMeasureSpec, i10 > 0 ? View.MeasureSpec.makeMeasureSpec(i10, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public void addOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f42279j.add(onScrollListener);
    }

    public void disable() {
        if (this.f42273d != 1) {
            this.f42273d = 3;
            this.f42271b.setVisibility(8);
            this.f42270a.setVisibility(8);
        }
    }

    public final void f() {
        this.f42271b.setVisibility(0);
        this.f42272c.setText(R$string.pull_to_refresh_end_refreshing_label);
        this.f42273d = 1;
    }

    public View getFooterView() {
        return this.f42270a;
    }

    public int getLoadState() {
        return this.f42273d;
    }

    public void onLoad() {
        if (this.f42273d == 0) {
            this.f42273d = 1;
            f();
            c cVar = this.f42274e;
            if (cVar != null) {
                cVar.onLoad();
            }
        }
    }

    public void onLoadComplete() {
        if (this.f42273d != 2) {
            resetLoad();
        }
    }

    public void onLoadFinish() {
        this.f42273d = 2;
        this.f42270a.setVisibility(0);
        this.f42271b.setVisibility(8);
        String str = this.f42277h;
        if (str != null) {
            this.f42272c.setText(str);
        } else {
            this.f42272c.setText(R$string.pull_to_refresh_end);
        }
    }

    public void onLoadNoListener() {
        if (this.f42273d == 0) {
            this.f42273d = 1;
            f();
        }
    }

    public void onLoadReset() {
        if (this.f42273d != 1) {
            this.f42273d = 0;
            this.f42271b.setVisibility(8);
            this.f42272c.setText(R$string.pull_to_refresh_tap_label);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        Iterator it = this.f42279j.iterator();
        while (it.hasNext()) {
            ((AbsListView.OnScrollListener) it.next()).onScroll(absListView, i10, i11, i12);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i10) {
        if (absListView != null && this.f42273d != 2 && absListView.getLastVisiblePosition() >= (absListView.getCount() - 1) - this.f42276g) {
            onLoad();
        }
        Iterator it = this.f42279j.iterator();
        while (it.hasNext()) {
            ((AbsListView.OnScrollListener) it.next()).onScrollStateChanged(absListView, i10);
        }
    }

    public void resetLoad() {
        if (this.f42273d != 0) {
            this.f42273d = 0;
            this.f42270a.setVisibility(0);
            this.f42271b.setVisibility(8);
            this.f42272c.setText(R$string.pull_to_refresh_tap_label);
        }
    }

    public void setCompleteText(String str) {
        this.f42277h = str;
    }

    public void setLoadMoreLeftCount(int i10) {
        this.f42276g = i10;
    }

    public void setLoadingPosition(int i10) {
        this.f42278i = i10;
    }

    public void setOnFooterViewClickListener(View.OnClickListener onClickListener) {
        this.f42275f = onClickListener;
    }

    public void setOnLoadListener(c cVar) {
        this.f42274e = cVar;
    }

    public void onLoadFinish(boolean z10) {
        this.f42273d = 2;
        this.f42270a.setVisibility(0);
        this.f42271b.setVisibility(8);
        if (z10) {
            String str = this.f42277h;
            if (str != null) {
                this.f42272c.setText(str);
                return;
            } else {
                this.f42272c.setText(R$string.pull_to_refresh_end);
                return;
            }
        }
        this.f42272c.setText("");
    }

    public i0(RecyclerView recyclerView, RecyclerView.o oVar) {
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(R$layout.load_listview_footer, (ViewGroup) recyclerView, false);
        this.f42270a = viewInflate;
        this.f42271b = (ProgressBar) viewInflate.findViewById(R$id.iv_progress);
        this.f42272c = (TextView) this.f42270a.findViewById(R$id.pull_to_load_text);
        this.f42270a.setOnClickListener(new b(this, null));
        recyclerView.addOnScrollListener(new a(oVar));
        measureView(this.f42270a);
        disable();
    }
}
