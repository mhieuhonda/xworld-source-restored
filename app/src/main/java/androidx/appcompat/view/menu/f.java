package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f926b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f930f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f928d = z10;
        this.f929e = layoutInflater;
        this.f925a = gVar;
        this.f930f = i10;
        a();
    }

    public void a() {
        j expandedItem = this.f925a.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<j> nonActionItems = this.f925a.getNonActionItems();
            int size = nonActionItems.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (nonActionItems.get(i10) == expandedItem) {
                    this.f926b = i10;
                    return;
                }
            }
        }
        this.f926b = -1;
    }

    public g getAdapterMenu() {
        return this.f925a;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f926b < 0 ? (this.f928d ? this.f925a.getNonActionItems() : this.f925a.getVisibleItems()).size() : r0.size() - 1;
    }

    public boolean getForceShowIcon() {
        return this.f927c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f929e.inflate(this.f930f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f925a.isGroupDividerEnabled() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f927c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.initialize(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }

    public void setForceShowIcon(boolean z10) {
        this.f927c = z10;
    }

    @Override // android.widget.Adapter
    public j getItem(int i10) {
        ArrayList<j> nonActionItems = this.f928d ? this.f925a.getNonActionItems() : this.f925a.getVisibleItems();
        int i11 = this.f926b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return nonActionItems.get(i10);
    }
}
