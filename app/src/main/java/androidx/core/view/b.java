package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f12621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0183b f12622c;

    public interface a {
        void onSubUiVisibilityChanged(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0183b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(@NonNull Context context) {
        this.f12620a = context;
    }

    @NonNull
    public Context getContext() {
        return this.f12620a;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    @NonNull
    public abstract View onCreateActionView();

    @NonNull
    public View onCreateActionView(@NonNull MenuItem menuItem) {
        return onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
        return false;
    }

    public void onPrepareSubMenu(@NonNull SubMenu subMenu) {
    }

    public boolean overridesItemVisibility() {
        return false;
    }

    public void refreshVisibility() {
        if (this.f12622c == null || !overridesItemVisibility()) {
            return;
        }
        this.f12622c.onActionProviderVisibilityChanged(isVisible());
    }

    public void reset() {
        this.f12622c = null;
        this.f12621b = null;
    }

    public void setSubUiVisibilityListener(a aVar) {
        this.f12621b = aVar;
    }

    public void setVisibilityListener(InterfaceC0183b interfaceC0183b) {
        if (this.f12622c != null && interfaceC0183b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f12622c = interfaceC0183b;
    }

    public void subUiVisibilityChanged(boolean z10) {
        a aVar = this.f12621b;
        if (aVar != null) {
            aVar.onSubUiVisibilityChanged(z10);
        }
    }
}
