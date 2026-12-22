package androidx.compose.ui.layout;

import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutDirection f9404b;

    public n1(int i10, @NotNull LayoutDirection layoutDirection) {
        this.f9403a = i10;
        this.f9404b = layoutDirection;
    }

    @Override // androidx.compose.ui.layout.h1.a
    @NotNull
    public LayoutDirection getParentLayoutDirection() {
        return this.f9404b;
    }

    @Override // androidx.compose.ui.layout.h1.a
    public int getParentWidth() {
        return this.f9403a;
    }
}
