package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class a implements y4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Intent f858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f859g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char f861i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f864l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f865m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f866n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f867o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f860h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f862j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f868p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f869q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f870r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f871s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f872t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f864l = context;
        this.f853a = i11;
        this.f854b = i10;
        this.f855c = i13;
        this.f856d = charSequence;
    }

    public final void a() {
        Drawable drawable = this.f863k;
        if (drawable != null) {
            if (this.f870r || this.f871s) {
                Drawable drawableWrap = w4.a.wrap(drawable);
                this.f863k = drawableWrap;
                Drawable drawableMutate = drawableWrap.mutate();
                this.f863k = drawableMutate;
                if (this.f870r) {
                    w4.a.setTintList(drawableMutate, this.f868p);
                }
                if (this.f871s) {
                    w4.a.setTintMode(this.f863k, this.f869q);
                }
            }
        }
    }

    @Override // y4.c, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // y4.c, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // y4.c, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // y4.c, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f862j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f861i;
    }

    @Override // y4.c, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f866n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f854b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f863k;
    }

    @Override // y4.c, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f868p;
    }

    @Override // y4.c, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f869q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f858f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f853a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // y4.c, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f860h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f859g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f855c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // y4.c
    public androidx.core.view.b getSupportActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f856d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f857e;
        return charSequence != null ? charSequence : this.f856d;
    }

    @Override // y4.c, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f867o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    public boolean invoke() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f865m;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.f858f;
        if (intent == null) {
            return false;
        }
        this.f864l.startActivity(intent);
        return true;
    }

    @Override // y4.c, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f872t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f872t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f872t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f872t & 8) == 0;
    }

    @Override // y4.c
    public boolean requiresActionButton() {
        return true;
    }

    @Override // y4.c
    public boolean requiresOverflow() {
        return false;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f861i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f872t = (z10 ? 1 : 0) | (this.f872t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f872t = (z10 ? 2 : 0) | (this.f872t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f872t = (z10 ? 16 : 0) | (this.f872t & (-17));
        return this;
    }

    public a setExclusiveCheckable(boolean z10) {
        this.f872t = (z10 ? 4 : 0) | (this.f872t & (-5));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f863k = drawable;
        a();
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f868p = colorStateList;
        this.f870r = true;
        a();
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f869q = mode;
        this.f871s = true;
        a();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f858f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f859g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f865m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f859g = c10;
        this.f861i = Character.toLowerCase(c11);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // y4.c
    @NonNull
    public y4.c setSupportActionProvider(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f856d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f857e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f872t = (this.f872t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f861i = Character.toLowerCase(c10);
        this.f862j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setContentDescription(CharSequence charSequence) {
        this.f866n = charSequence;
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f859g = c10;
        this.f860h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f856d = this.f864l.getResources().getString(i10);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setTooltipText(CharSequence charSequence) {
        this.f867o = charSequence;
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f863k = ContextCompat.getDrawable(this.f864l, i10);
        a();
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f859g = c10;
        this.f860h = KeyEvent.normalizeMetaState(i10);
        this.f861i = Character.toLowerCase(c11);
        this.f862j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // y4.c, android.view.MenuItem
    @NonNull
    public y4.c setActionView(int i10) {
        throw new UnsupportedOperationException();
    }
}
