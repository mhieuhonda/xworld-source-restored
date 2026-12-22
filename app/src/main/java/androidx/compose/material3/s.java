package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class s implements BottomAppBarState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.m1 f7694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.m1 f7695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.m1 f7696c;

    public s(float f10, float f11, float f12) {
        this.f7694a = androidx.compose.runtime.z1.mutableFloatStateOf(f10);
        this.f7695b = androidx.compose.runtime.z1.mutableFloatStateOf(f12);
        this.f7696c = androidx.compose.runtime.z1.mutableFloatStateOf(f11);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getCollapsedFraction() {
        if (getHeightOffsetLimit() == 0.0f) {
            return 0.0f;
        }
        return getHeightOffset() / getHeightOffsetLimit();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getContentOffset() {
        return this.f7695b.getFloatValue();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getHeightOffset() {
        return this.f7696c.getFloatValue();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getHeightOffsetLimit() {
        return this.f7694a.getFloatValue();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public void setContentOffset(float f10) {
        this.f7695b.setFloatValue(f10);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public void setHeightOffset(float f10) {
        this.f7696c.setFloatValue(kotlin.ranges.f.coerceIn(f10, getHeightOffsetLimit(), 0.0f));
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public void setHeightOffsetLimit(float f10) {
        this.f7694a.setFloatValue(f10);
    }
}
