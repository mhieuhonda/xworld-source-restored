package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m.a f873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f876d;
    protected Context mContext;
    protected LayoutInflater mInflater;
    protected g mMenu;
    protected n mMenuView;
    protected Context mSystemContext;
    protected LayoutInflater mSystemInflater;

    public b(Context context, int i10, int i11) {
        this.mSystemContext = context;
        this.mSystemInflater = LayoutInflater.from(context);
        this.f874b = i10;
        this.f875c = i11;
    }

    public void addItemView(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.mMenuView).addView(view, i10);
    }

    public abstract void bindItemView(j jVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public boolean collapseItemActionView(g gVar, j jVar) {
        return false;
    }

    public n.a createItemView(ViewGroup viewGroup) {
        return (n.a) this.mSystemInflater.inflate(this.f875c, viewGroup, false);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean expandItemActionView(g gVar, j jVar) {
        return false;
    }

    public boolean filterLeftoverView(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        return false;
    }

    public m.a getCallback() {
        return this.f873a;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f876d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View getItemView(j jVar, View view, ViewGroup viewGroup) {
        n.a aVarCreateItemView = view instanceof n.a ? (n.a) view : createItemView(viewGroup);
        bindItemView(jVar, aVarCreateItemView);
        return (View) aVarCreateItemView;
    }

    @Override // androidx.appcompat.view.menu.m
    public n getMenuView(ViewGroup viewGroup) {
        if (this.mMenuView == null) {
            n nVar = (n) this.mSystemInflater.inflate(this.f874b, viewGroup, false);
            this.mMenuView = nVar;
            nVar.initialize(this.mMenu);
            updateMenuView(true);
        }
        return this.mMenuView;
    }

    @Override // androidx.appcompat.view.menu.m
    public void initForMenu(Context context, g gVar) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mMenu = gVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        m.a aVar = this.f873a;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public abstract /* synthetic */ void onRestoreInstanceState(Parcelable parcelable);

    @Override // androidx.appcompat.view.menu.m
    public abstract /* synthetic */ Parcelable onSaveInstanceState();

    @Override // androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        m.a aVar = this.f873a;
        g gVar = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            gVar = this.mMenu;
        }
        return aVar.onOpenSubMenu(gVar);
    }

    @Override // androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f873a = aVar;
    }

    public void setId(int i10) {
        this.f876d = i10;
    }

    public boolean shouldIncludeItem(int i10, j jVar) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.mMenuView;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.mMenu;
        int i10 = 0;
        if (gVar != null) {
            gVar.flagActionItems();
            ArrayList<j> visibleItems = this.mMenu.getVisibleItems();
            int size = visibleItems.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                j jVar = visibleItems.get(i12);
                if (shouldIncludeItem(i11, jVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    j itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View itemView = getItemView(jVar, childAt, viewGroup);
                    if (jVar != itemData) {
                        itemView.setPressed(false);
                        itemView.jumpDrawablesToCurrentState();
                    }
                    if (itemView != childAt) {
                        addItemView(itemView, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!filterLeftoverView(viewGroup, i10)) {
                i10++;
            }
        }
    }
}
