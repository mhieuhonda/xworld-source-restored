package s1;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.o;
import androidx.collection.l0;
import java.util.ArrayList;
import s1.b;

/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f45406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f45407b;

    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f45408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f45409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f45410c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final l0 f45411d = new l0();

        public a(Context context, ActionMode.Callback callback) {
            this.f45409b = context;
            this.f45408a = callback;
        }

        public final Menu a(Menu menu) {
            Menu menu2 = (Menu) this.f45411d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f45409b, (y4.a) menu);
            this.f45411d.put(menu, oVar);
            return oVar;
        }

        public ActionMode getActionModeWrapper(b bVar) {
            int size = this.f45410c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = (f) this.f45410c.get(i10);
                if (fVar != null && fVar.f45407b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f45409b, bVar);
            this.f45410c.add(fVar2);
            return fVar2;
        }

        @Override // s1.b.a
        public boolean onActionItemClicked(b bVar, MenuItem menuItem) {
            return this.f45408a.onActionItemClicked(getActionModeWrapper(bVar), new MenuItemWrapperICS(this.f45409b, (y4.c) menuItem));
        }

        @Override // s1.b.a
        public boolean onCreateActionMode(b bVar, Menu menu) {
            return this.f45408a.onCreateActionMode(getActionModeWrapper(bVar), a(menu));
        }

        @Override // s1.b.a
        public void onDestroyActionMode(b bVar) {
            this.f45408a.onDestroyActionMode(getActionModeWrapper(bVar));
        }

        @Override // s1.b.a
        public boolean onPrepareActionMode(b bVar, Menu menu) {
            return this.f45408a.onPrepareActionMode(getActionModeWrapper(bVar), a(menu));
        }
    }

    public f(Context context, b bVar) {
        this.f45406a = context;
        this.f45407b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f45407b.finish();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f45407b.getCustomView();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f45406a, (y4.a) this.f45407b.getMenu());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f45407b.getMenuInflater();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f45407b.getSubtitle();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f45407b.getTag();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f45407b.getTitle();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f45407b.getTitleOptionalHint();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f45407b.invalidate();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f45407b.isTitleOptional();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f45407b.setCustomView(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f45407b.setSubtitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f45407b.setTag(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f45407b.setTitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f45407b.setTitleOptionalHint(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f45407b.setSubtitle(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f45407b.setTitle(i10);
    }
}
