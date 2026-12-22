package s1;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import s1.b;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements g.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f45399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f45400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b.a f45401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f45402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f45403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f45404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.appcompat.view.menu.g f45405i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f45399c = context;
        this.f45400d = actionBarContextView;
        this.f45401e = aVar;
        androidx.appcompat.view.menu.g defaultShowAsAction = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.f45405i = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
        this.f45404h = z10;
    }

    @Override // s1.b
    public void finish() {
        if (this.f45403g) {
            return;
        }
        this.f45403g = true;
        this.f45401e.onDestroyActionMode(this);
    }

    @Override // s1.b
    public View getCustomView() {
        WeakReference weakReference = this.f45402f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // s1.b
    public Menu getMenu() {
        return this.f45405i;
    }

    @Override // s1.b
    public MenuInflater getMenuInflater() {
        return new g(this.f45400d.getContext());
    }

    @Override // s1.b
    public CharSequence getSubtitle() {
        return this.f45400d.getSubtitle();
    }

    @Override // s1.b
    public CharSequence getTitle() {
        return this.f45400d.getTitle();
    }

    @Override // s1.b
    public void invalidate() {
        this.f45401e.onPrepareActionMode(this, this.f45405i);
    }

    @Override // s1.b
    public boolean isTitleOptional() {
        return this.f45400d.isTitleOptional();
    }

    @Override // s1.b
    public boolean isUiFocusable() {
        return this.f45404h;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.g gVar, @NonNull MenuItem menuItem) {
        return this.f45401e.onActionItemClicked(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.g gVar) {
        invalidate();
        this.f45400d.showOverflowMenu();
    }

    public boolean onSubMenuSelected(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return true;
        }
        new l(this.f45400d.getContext(), rVar).show();
        return true;
    }

    @Override // s1.b
    public void setCustomView(View view) {
        this.f45400d.setCustomView(view);
        this.f45402f = view != null ? new WeakReference(view) : null;
    }

    @Override // s1.b
    public void setSubtitle(CharSequence charSequence) {
        this.f45400d.setSubtitle(charSequence);
    }

    @Override // s1.b
    public void setTitle(CharSequence charSequence) {
        this.f45400d.setTitle(charSequence);
    }

    @Override // s1.b
    public void setTitleOptionalHint(boolean z10) {
        super.setTitleOptionalHint(z10);
        this.f45400d.setTitleOptional(z10);
    }

    @Override // s1.b
    public void setSubtitle(int i10) {
        setSubtitle(this.f45399c.getString(i10));
    }

    @Override // s1.b
    public void setTitle(int i10) {
        setTitle(this.f45399c.getString(i10));
    }

    public void onCloseSubMenu(r rVar) {
    }

    public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
    }
}
