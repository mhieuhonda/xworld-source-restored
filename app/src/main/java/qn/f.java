package qn;

import android.graphics.drawable.Drawable;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.views.bottomtab.BaseTabItem;

/* JADX INFO: loaded from: classes8.dex */
public interface f {
    void addBaseTabItemSelectedListener(@NotNull i iVar);

    void addCustomItem(int i10, @NotNull BaseTabItem baseTabItem);

    void addTabItemSelectedListener(@NotNull h hVar);

    int getItemCount();

    String getItemTitle(int i10);

    int getSelected();

    boolean removeItem(int i10);

    void setDefaultDrawable(int i10, Drawable drawable);

    void setHasMessage(int i10, boolean z10);

    void setMessageNumber(int i10, int i11);

    void setSelect(int i10, boolean z10);

    void setSelectedDrawable(int i10, Drawable drawable);

    void setTitle(int i10, String str);
}
