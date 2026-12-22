package androidx.compose.ui.layout;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v extends m.c implements androidx.compose.ui.node.h1, w {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f9416n;

    public v(@NotNull Object obj) {
        this.f9416n = obj;
    }

    @Override // androidx.compose.ui.layout.w
    @NotNull
    public Object getLayoutId() {
        return this.f9416n;
    }

    public void setLayoutId$ui_release(@NotNull Object obj) {
        this.f9416n = obj;
    }

    @Override // androidx.compose.ui.node.h1
    public Object modifyParentData(@NotNull o4.e eVar, Object obj) {
        return this;
    }
}
