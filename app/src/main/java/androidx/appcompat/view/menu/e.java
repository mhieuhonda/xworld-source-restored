package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {
    public static final String VIEWS_TAG = "android:menu:list";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m.a f920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f922j;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f923a = -1;

        public a() {
            a();
        }

        public void a() {
            j expandedItem = e.this.f915c.getExpandedItem();
            if (expandedItem != null) {
                ArrayList<j> nonActionItems = e.this.f915c.getNonActionItems();
                int size = nonActionItems.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (nonActionItems.get(i10) == expandedItem) {
                        this.f923a = i10;
                        return;
                    }
                }
            }
            this.f923a = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f915c.getNonActionItems().size() - e.this.f917e;
            return this.f923a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f914b.inflate(eVar.f919g, viewGroup, false);
            }
            ((n.a) view).initialize(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public j getItem(int i10) {
            ArrayList<j> nonActionItems = e.this.f915c.getNonActionItems();
            int i11 = i10 + e.this.f917e;
            int i12 = this.f923a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return nonActionItems.get(i11);
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f913a = context;
        this.f914b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean collapseItemActionView(g gVar, j jVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean expandItemActionView(g gVar, j jVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        return false;
    }

    public ListAdapter getAdapter() {
        if (this.f921i == null) {
            this.f921i = new a();
        }
        return this.f921i;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f922j;
    }

    @Override // androidx.appcompat.view.menu.m
    public n getMenuView(ViewGroup viewGroup) {
        if (this.f916d == null) {
            this.f916d = (ExpandedMenuView) this.f914b.inflate(R$layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f921i == null) {
                this.f921i = new a();
            }
            this.f916d.setAdapter((ListAdapter) this.f921i);
            this.f916d.setOnItemClickListener(this);
        }
        return this.f916d;
    }

    @Override // androidx.appcompat.view.menu.m
    public void initForMenu(Context context, g gVar) {
        if (this.f918f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f918f);
            this.f913a = contextThemeWrapper;
            this.f914b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f913a != null) {
            this.f913a = context;
            if (this.f914b == null) {
                this.f914b = LayoutInflater.from(context);
            }
        }
        this.f915c = gVar;
        a aVar = this.f921i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        m.a aVar = this.f920h;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f915c.performItemAction(this.f921i.getItem(i10), this, 0);
    }

    @Override // androidx.appcompat.view.menu.m
    public void onRestoreInstanceState(Parcelable parcelable) {
        restoreHierarchyState((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable onSaveInstanceState() {
        if (this.f916d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        saveHierarchyState(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).show(null);
        m.a aVar = this.f920h;
        if (aVar == null) {
            return true;
        }
        aVar.onOpenSubMenu(rVar);
        return true;
    }

    public void restoreHierarchyState(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(VIEWS_TAG);
        if (sparseParcelableArray != null) {
            this.f916d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void saveHierarchyState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f916d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(VIEWS_TAG, sparseArray);
    }

    @Override // androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f920h = aVar;
    }

    public void setId(int i10) {
        this.f922j = i10;
    }

    public void setItemIndexOffset(int i10) {
        this.f917e = i10;
        if (this.f916d != null) {
            updateMenuView(false);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        a aVar = this.f921i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public e(int i10, int i11) {
        this.f919g = i10;
        this.f918f = i11;
    }
}
