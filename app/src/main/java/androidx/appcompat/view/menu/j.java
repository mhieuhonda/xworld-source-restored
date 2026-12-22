package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.R$string;
import androidx.appcompat.view.menu.n;
import androidx.core.view.b;

/* JADX INFO: loaded from: classes.dex */
public final class j implements y4.c {
    public View A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public androidx.core.view.b f935B;
    public MenuItem.OnActionExpandListener C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ContextMenu.ContextMenuInfo f937E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f945h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f947j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f949l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f951n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f952o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f953p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f954q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f955r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f956s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f963z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f946i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f948k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f950m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f957t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuff.Mode f958u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f959v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f960w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f961x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f962y = 16;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f936D = false;

    public class a implements b.InterfaceC0183b {
        public a() {
        }

        @Override // androidx.core.view.b.InterfaceC0183b
        public void onActionProviderVisibilityChanged(boolean z10) {
            j jVar = j.this;
            jVar.f951n.onItemVisibleChanged(jVar);
        }
    }

    public j(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f951n = gVar;
        this.f938a = i11;
        this.f939b = i10;
        this.f940c = i12;
        this.f941d = i13;
        this.f942e = charSequence;
        this.f963z = i14;
    }

    public static void a(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    public void actionFormatChanged() {
        this.f951n.onItemActionRequestChanged(this);
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.f961x && (this.f959v || this.f960w)) {
            drawable = w4.a.wrap(drawable).mutate();
            if (this.f959v) {
                w4.a.setTintList(drawable, this.f957t);
            }
            if (this.f960w) {
                w4.a.setTintMode(drawable, this.f958u);
            }
            this.f961x = false;
        }
        return drawable;
    }

    public char c() {
        return this.f951n.isQwertyMode() ? this.f947j : this.f945h;
    }

    @Override // y4.c, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f963z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f951n.collapseItemActionView(this);
        }
        return false;
    }

    public String d() {
        char c10 = c();
        if (c10 == 0) {
            return "";
        }
        Resources resources = this.f951n.getContext().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f951n.getContext()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(R$string.abc_prepend_shortcut_label));
        }
        int i10 = this.f951n.isQwertyMode() ? this.f948k : this.f946i;
        a(sb2, i10, 65536, resources.getString(R$string.abc_menu_meta_shortcut_label));
        a(sb2, i10, 4096, resources.getString(R$string.abc_menu_ctrl_shortcut_label));
        a(sb2, i10, 2, resources.getString(R$string.abc_menu_alt_shortcut_label));
        a(sb2, i10, 1, resources.getString(R$string.abc_menu_shift_shortcut_label));
        a(sb2, i10, 4, resources.getString(R$string.abc_menu_sym_shortcut_label));
        a(sb2, i10, 8, resources.getString(R$string.abc_menu_function_shortcut_label));
        if (c10 == '\b') {
            sb2.append(resources.getString(R$string.abc_menu_delete_shortcut_label));
        } else if (c10 == '\n') {
            sb2.append(resources.getString(R$string.abc_menu_enter_shortcut_label));
        } else if (c10 != ' ') {
            sb2.append(c10);
        } else {
            sb2.append(resources.getString(R$string.abc_menu_space_shortcut_label));
        }
        return sb2.toString();
    }

    public CharSequence e(n.a aVar) {
        return (aVar == null || !aVar.prefersCondensedTitle()) ? getTitle() : getTitleCondensed();
    }

    @Override // y4.c, android.view.MenuItem
    public boolean expandActionView() {
        if (!hasCollapsibleActionView()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f951n.expandItemActionView(this);
        }
        return false;
    }

    public void f(boolean z10) {
        int i10 = this.f962y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f962y = i11;
        if (i10 != i11) {
            this.f951n.onItemsChanged(false);
        }
    }

    public void g(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f937E = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // y4.c, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.f935B;
        if (bVar == null) {
            return null;
        }
        View viewOnCreateActionView = bVar.onCreateActionView(this);
        this.A = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // y4.c, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f948k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f947j;
    }

    @Override // y4.c, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f955r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f939b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f949l;
        if (drawable != null) {
            return b(drawable);
        }
        if (this.f950m == 0) {
            return null;
        }
        Drawable drawable2 = o1.a.getDrawable(this.f951n.getContext(), this.f950m);
        this.f950m = 0;
        this.f949l = drawable2;
        return b(drawable2);
    }

    @Override // y4.c, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f957t;
    }

    @Override // y4.c, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f958u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f944g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f938a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f937E;
    }

    @Override // y4.c, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f946i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f945h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f940c;
    }

    public int getOrdering() {
        return this.f941d;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f952o;
    }

    @Override // y4.c
    public androidx.core.view.b getSupportActionProvider() {
        return this.f935B;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f942e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f943f;
        return charSequence != null ? charSequence : this.f942e;
    }

    @Override // y4.c, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f956s;
    }

    public boolean h(boolean z10) {
        int i10 = this.f962y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f962y = i11;
        return i10 != i11;
    }

    public boolean hasCollapsibleActionView() {
        androidx.core.view.b bVar;
        if ((this.f963z & 8) != 0) {
            if (this.A == null && (bVar = this.f935B) != null) {
                this.A = bVar.onCreateActionView(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f952o != null;
    }

    public boolean i() {
        return this.f951n.isShortcutsVisible() && c() != 0;
    }

    public boolean invoke() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f954q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f951n;
        if (gVar.dispatchMenuItemSelected(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f953p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f944g != null) {
            try {
                this.f951n.getContext().startActivity(this.f944g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        androidx.core.view.b bVar = this.f935B;
        return bVar != null && bVar.onPerformDefaultAction();
    }

    public boolean isActionButton() {
        return (this.f962y & 32) == 32;
    }

    @Override // y4.c, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f936D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f962y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f962y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f962y & 16) != 0;
    }

    public boolean isExclusiveCheckable() {
        return (this.f962y & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.f935B;
        return (bVar == null || !bVar.overridesItemVisibility()) ? (this.f962y & 8) == 0 : (this.f962y & 8) == 0 && this.f935B.isVisible();
    }

    public boolean requestsActionButton() {
        return (this.f963z & 1) == 1;
    }

    @Override // y4.c
    public boolean requiresActionButton() {
        return (this.f963z & 2) == 2;
    }

    @Override // y4.c
    public boolean requiresOverflow() {
        return (requiresActionButton() || requestsActionButton()) ? false : true;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public void setActionViewExpanded(boolean z10) {
        this.f936D = z10;
        this.f951n.onItemsChanged(false);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f947j == c10) {
            return this;
        }
        this.f947j = Character.toLowerCase(c10);
        this.f951n.onItemsChanged(false);
        return this;
    }

    public MenuItem setCallback(Runnable runnable) {
        this.f953p = runnable;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f962y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f962y = i11;
        if (i10 != i11) {
            this.f951n.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f962y & 4) != 0) {
            this.f951n.setExclusiveItemChecked(this);
            return this;
        }
        f(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f962y |= 16;
        } else {
            this.f962y &= -17;
        }
        this.f951n.onItemsChanged(false);
        return this;
    }

    public void setExclusiveCheckable(boolean z10) {
        this.f962y = (z10 ? 4 : 0) | (this.f962y & (-5));
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f950m = 0;
        this.f949l = drawable;
        this.f961x = true;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f957t = colorStateList;
        this.f959v = true;
        this.f961x = true;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f958u = mode;
        this.f960w = true;
        this.f961x = true;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f944g = intent;
        return this;
    }

    public void setIsActionButton(boolean z10) {
        if (z10) {
            this.f962y |= 32;
        } else {
            this.f962y &= -33;
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f945h == c10) {
            return this;
        }
        this.f945h = c10;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f954q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f945h = c10;
        this.f947j = Character.toLowerCase(c11);
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f963z = i10;
        this.f951n.onItemActionRequestChanged(this);
    }

    public void setSubMenu(r rVar) {
        this.f952o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    @Override // y4.c
    @NonNull
    public y4.c setSupportActionProvider(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.f935B;
        if (bVar2 != null) {
            bVar2.reset();
        }
        this.A = null;
        this.f935B = bVar;
        this.f951n.onItemsChanged(true);
        androidx.core.view.b bVar3 = this.f935B;
        if (bVar3 != null) {
            bVar3.setVisibilityListener(new a());
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f942e = charSequence;
        this.f951n.onItemsChanged(false);
        r rVar = this.f952o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f943f = charSequence;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (h(z10)) {
            this.f951n.onItemVisibleChanged(this);
        }
        return this;
    }

    public boolean shouldShowIcon() {
        return this.f951n.getOptionalIconsVisible();
    }

    public boolean showsTextAsAction() {
        return (this.f963z & 4) == 4;
    }

    public String toString() {
        CharSequence charSequence = this.f942e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setContentDescription(CharSequence charSequence) {
        this.f955r = charSequence;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setTooltipText(CharSequence charSequence) {
        this.f956s = charSequence;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setActionView(View view) {
        int i10;
        this.A = view;
        this.f935B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f938a) > 0) {
            view.setId(i10);
        }
        this.f951n.onItemActionRequestChanged(this);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f947j == c10 && this.f948k == i10) {
            return this;
        }
        this.f947j = Character.toLowerCase(c10);
        this.f948k = KeyEvent.normalizeMetaState(i10);
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f945h == c10 && this.f946i == i10) {
            return this;
        }
        this.f945h = c10;
        this.f946i = KeyEvent.normalizeMetaState(i10);
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f945h = c10;
        this.f946i = KeyEvent.normalizeMetaState(i10);
        this.f947j = Character.toLowerCase(c11);
        this.f948k = KeyEvent.normalizeMetaState(i11);
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f949l = null;
        this.f950m = i10;
        this.f961x = true;
        this.f951n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f951n.getContext().getString(i10));
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setActionView(int i10) {
        Context context = this.f951n.getContext();
        setActionView(LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false));
        return this;
    }
}
