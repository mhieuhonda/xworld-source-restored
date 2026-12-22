package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements p, m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f965a;

    public static int measureIndividualMenuWidth(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i10) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i11 = 0;
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = listAdapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i13, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i10) {
                return i10;
            }
            if (measuredWidth > i11) {
                i11 = measuredWidth;
            }
        }
        return i11;
    }

    public static boolean shouldPreserveIconSpacing(g gVar) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    public static f toMenuAdapter(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (f) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (f) listAdapter;
    }

    public abstract void addMenu(g gVar);

    public boolean closeMenuOnSubMenuOpened() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean collapseItemActionView(g gVar, j jVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public abstract /* synthetic */ void dismiss();

    @Override // androidx.appcompat.view.menu.m
    public boolean expandItemActionView(g gVar, j jVar) {
        return false;
    }

    public abstract /* synthetic */ boolean flagActionItems();

    public Rect getEpicenterBounds() {
        return this.f965a;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.p
    public abstract /* synthetic */ ListView getListView();

    @Override // androidx.appcompat.view.menu.m
    public n getMenuView(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("MenuPopups manage their own views");
    }

    @Override // androidx.appcompat.view.menu.m
    public void initForMenu(@NonNull Context context, g gVar) {
    }

    @Override // androidx.appcompat.view.menu.p
    public abstract /* synthetic */ boolean isShowing();

    public abstract /* synthetic */ void onCloseMenu(g gVar, boolean z10);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        toMenuAdapter(listAdapter).f925a.performItemAction((MenuItem) listAdapter.getItem(i10), this, closeMenuOnSubMenuOpened() ? 0 : 4);
    }

    public abstract /* synthetic */ void onRestoreInstanceState(Parcelable parcelable);

    public abstract /* synthetic */ Parcelable onSaveInstanceState();

    public abstract /* synthetic */ boolean onSubMenuSelected(r rVar);

    public abstract void setAnchorView(View view);

    public abstract /* synthetic */ void setCallback(m.a aVar);

    public void setEpicenterBounds(Rect rect) {
        this.f965a = rect;
    }

    public abstract void setForceShowIcon(boolean z10);

    public abstract void setGravity(int i10);

    public abstract void setHorizontalOffset(int i10);

    public abstract void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener);

    public abstract void setShowTitle(boolean z10);

    public abstract void setVerticalOffset(int i10);

    @Override // androidx.appcompat.view.menu.p
    public abstract /* synthetic */ void show();

    public abstract /* synthetic */ void updateMenuView(boolean z10);
}
