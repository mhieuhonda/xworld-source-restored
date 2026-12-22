package androidx.compose.material3;

import android.view.accessibility.AccessibilityManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t1 implements AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener, androidx.compose.runtime.r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f7709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f7710b;

    public t1() {
        Boolean bool = Boolean.FALSE;
        this.f7709a = androidx.compose.runtime.j3.mutableStateOf$default(bool, null, 2, null);
        this.f7710b = androidx.compose.runtime.j3.mutableStateOf$default(bool, null, 2, null);
    }

    public final boolean a() {
        return ((Boolean) this.f7709a.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.f7710b.getValue()).booleanValue();
    }

    public final void c(boolean z10) {
        this.f7709a.setValue(Boolean.valueOf(z10));
    }

    public final void d(boolean z10) {
        this.f7710b.setValue(Boolean.valueOf(z10));
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z10) {
        c(z10);
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean z10) {
        d(z10);
    }

    public final void register(@NotNull AccessibilityManager accessibilityManager) {
        c(accessibilityManager.isEnabled());
        d(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(this);
        accessibilityManager.addAccessibilityStateChangeListener(this);
    }

    public final void unregister(@NotNull AccessibilityManager accessibilityManager) {
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
        accessibilityManager.removeAccessibilityStateChangeListener(this);
    }

    @Override // androidx.compose.runtime.r3
    @NotNull
    public Boolean getValue() {
        return Boolean.valueOf(a() && b());
    }
}
