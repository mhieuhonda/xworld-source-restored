package androidx.compose.ui.platform;

import android.view.ViewConfiguration;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 implements n5 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f9974a;

    public d1(@NotNull ViewConfiguration viewConfiguration) {
        this.f9974a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.n5
    public long getDoubleTapMinTimeMillis() {
        return 40L;
    }

    @Override // androidx.compose.ui.platform.n5
    public long getDoubleTapTimeoutMillis() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.n5
    public long getLongPressTimeoutMillis() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.n5
    public float getMaximumFlingVelocity() {
        return this.f9974a.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.n5
    /* JADX INFO: renamed from: getMinimumTouchTargetSize-MYxV2XQ */
    public /* bridge */ /* synthetic */ long mo3057getMinimumTouchTargetSizeMYxV2XQ() {
        return m5.b(this);
    }

    @Override // androidx.compose.ui.platform.n5
    public float getTouchSlop() {
        return this.f9974a.getScaledTouchSlop();
    }
}
