package androidx.compose.ui.graphics.vector;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k extends androidx.compose.runtime.a {
    public static final int $stable = 0;

    public k(@NotNull j jVar) {
        super(jVar);
    }

    public final GroupComponent a(j jVar) {
        if (jVar instanceof GroupComponent) {
            return (GroupComponent) jVar;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group");
    }

    @Override // androidx.compose.runtime.a, androidx.compose.runtime.f
    public void insertTopDown(int i10, @NotNull j jVar) {
    }

    @Override // androidx.compose.runtime.a, androidx.compose.runtime.f
    public void move(int i10, int i11, int i12) {
        a((j) getCurrent()).move(i10, i11, i12);
    }

    @Override // androidx.compose.runtime.a, androidx.compose.runtime.f
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        androidx.compose.runtime.e.a(this);
    }

    @Override // androidx.compose.runtime.a
    public void onClear() {
        GroupComponent groupComponentA = a((j) getRoot());
        groupComponentA.remove(0, groupComponentA.getNumChildren());
    }

    @Override // androidx.compose.runtime.a, androidx.compose.runtime.f
    public /* bridge */ /* synthetic */ void onEndChanges() {
        androidx.compose.runtime.e.b(this);
    }

    @Override // androidx.compose.runtime.a, androidx.compose.runtime.f
    public void remove(int i10, int i11) {
        a((j) getCurrent()).remove(i10, i11);
    }

    @Override // androidx.compose.runtime.a, androidx.compose.runtime.f
    public void insertBottomUp(int i10, @NotNull j jVar) {
        a((j) getCurrent()).insertAt(i10, jVar);
    }
}
