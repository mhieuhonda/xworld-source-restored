package qn;

import android.graphics.drawable.Drawable;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.views.bottomtab.BaseTabItem;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements f, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f43573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f43574b;

    public g(@NotNull a bottomLayoutController, @NotNull f itemController) {
        Intrinsics.checkNotNullParameter(bottomLayoutController, "bottomLayoutController");
        Intrinsics.checkNotNullParameter(itemController, "itemController");
        this.f43573a = bottomLayoutController;
        this.f43574b = itemController;
    }

    @Override // qn.f
    public void addBaseTabItemSelectedListener(@NotNull i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f43574b.addBaseTabItemSelectedListener(listener);
    }

    @Override // qn.f
    public void addCustomItem(int i10, @NotNull BaseTabItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f43574b.addCustomItem(i10, item);
    }

    @Override // qn.f
    public void addTabItemSelectedListener(@NotNull h listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f43574b.addTabItemSelectedListener(listener);
    }

    @Override // qn.f
    public int getItemCount() {
        return this.f43574b.getItemCount();
    }

    @Override // qn.f
    public String getItemTitle(int i10) {
        return this.f43574b.getItemTitle(i10);
    }

    @Override // qn.f
    public int getSelected() {
        return this.f43574b.getSelected();
    }

    @Override // qn.a
    public void hideBottomLayout() {
        this.f43573a.hideBottomLayout();
    }

    @Override // qn.f
    public boolean removeItem(int i10) {
        return this.f43574b.removeItem(i10);
    }

    @Override // qn.f
    public void setDefaultDrawable(int i10, Drawable drawable) {
        this.f43574b.setDefaultDrawable(i10, drawable);
    }

    @Override // qn.f
    public void setHasMessage(int i10, boolean z10) {
        this.f43574b.setHasMessage(i10, z10);
    }

    @Override // qn.f
    public void setMessageNumber(int i10, int i11) {
        this.f43574b.setMessageNumber(i10, i11);
    }

    @Override // qn.f
    public void setSelect(int i10, boolean z10) {
        this.f43574b.setSelect(i10, z10);
    }

    @Override // qn.f
    public void setSelectedDrawable(int i10, Drawable drawable) {
        this.f43574b.setSelectedDrawable(i10, drawable);
    }

    @Override // qn.f
    public void setTitle(int i10, String str) {
        this.f43574b.setTitle(i10, str);
    }

    @Override // qn.a
    public void setupWithViewPager(ViewPager2 viewPager2) {
        this.f43573a.setupWithViewPager(viewPager2);
    }

    @Override // qn.a
    public void showBottomLayout() {
        this.f43573a.showBottomLayout();
    }
}
