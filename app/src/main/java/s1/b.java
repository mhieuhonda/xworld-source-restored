package s1;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f45391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f45392b;

    public interface a {
        boolean onActionItemClicked(b bVar, MenuItem menuItem);

        boolean onCreateActionMode(b bVar, Menu menu);

        void onDestroyActionMode(b bVar);

        boolean onPrepareActionMode(b bVar, Menu menu);
    }

    public abstract void finish();

    public abstract View getCustomView();

    public abstract Menu getMenu();

    public abstract MenuInflater getMenuInflater();

    public abstract CharSequence getSubtitle();

    public Object getTag() {
        return this.f45391a;
    }

    public abstract CharSequence getTitle();

    public boolean getTitleOptionalHint() {
        return this.f45392b;
    }

    public abstract void invalidate();

    public boolean isTitleOptional() {
        return false;
    }

    public boolean isUiFocusable() {
        return true;
    }

    public abstract void setCustomView(View view);

    public abstract void setSubtitle(int i10);

    public abstract void setSubtitle(CharSequence charSequence);

    public void setTag(Object obj) {
        this.f45391a = obj;
    }

    public abstract void setTitle(int i10);

    public abstract void setTitle(CharSequence charSequence);

    public void setTitleOptionalHint(boolean z10) {
        this.f45392b = z10;
    }
}
