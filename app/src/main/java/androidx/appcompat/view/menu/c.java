package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l0 f878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f879c;

    public c(Context context) {
        this.f877a = context;
    }

    public final MenuItem a(MenuItem menuItem) {
        if (!(menuItem instanceof y4.c)) {
            return menuItem;
        }
        y4.c cVar = (y4.c) menuItem;
        if (this.f878b == null) {
            this.f878b = new l0();
        }
        MenuItem menuItem2 = (MenuItem) this.f878b.get(cVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f877a, cVar);
        this.f878b.put(cVar, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    public final SubMenu b(SubMenu subMenu) {
        return subMenu;
    }

    public final void c() {
        l0 l0Var = this.f878b;
        if (l0Var != null) {
            l0Var.clear();
        }
        l0 l0Var2 = this.f879c;
        if (l0Var2 != null) {
            l0Var2.clear();
        }
    }

    public final void d(int i10) {
        if (this.f878b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f878b.size()) {
            if (((y4.c) this.f878b.keyAt(i11)).getGroupId() == i10) {
                this.f878b.removeAt(i11);
                i11--;
            }
            i11++;
        }
    }

    public final void e(int i10) {
        if (this.f878b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f878b.size(); i11++) {
            if (((y4.c) this.f878b.keyAt(i11)).getItemId() == i10) {
                this.f878b.removeAt(i11);
                return;
            }
        }
    }
}
