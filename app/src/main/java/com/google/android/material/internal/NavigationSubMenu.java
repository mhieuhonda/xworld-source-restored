package com.google.android.material.internal;

import android.content.Context;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.r;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationSubMenu extends r {
    public NavigationSubMenu(Context context, NavigationMenu navigationMenu, j jVar) {
        super(context, navigationMenu, jVar);
    }

    @Override // androidx.appcompat.view.menu.g
    public void onItemsChanged(boolean z10) {
        super.onItemsChanged(z10);
        ((g) getParentMenu()).onItemsChanged(z10);
    }
}
