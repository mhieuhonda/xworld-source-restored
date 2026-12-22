package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f8336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8338c;

    public u1(@NotNull f fVar, int i10) {
        this.f8336a = fVar;
        this.f8337b = i10;
    }

    @Override // androidx.compose.runtime.f
    public void clear() {
        m.composeImmediateRuntimeError("Clear is not valid on OffsetApplier");
    }

    @Override // androidx.compose.runtime.f
    public void down(Object obj) {
        this.f8338c++;
        this.f8336a.down(obj);
    }

    @Override // androidx.compose.runtime.f
    public Object getCurrent() {
        return this.f8336a.getCurrent();
    }

    @Override // androidx.compose.runtime.f
    public void insertBottomUp(int i10, Object obj) {
        this.f8336a.insertBottomUp(i10 + (this.f8338c == 0 ? this.f8337b : 0), obj);
    }

    @Override // androidx.compose.runtime.f
    public void insertTopDown(int i10, Object obj) {
        this.f8336a.insertTopDown(i10 + (this.f8338c == 0 ? this.f8337b : 0), obj);
    }

    @Override // androidx.compose.runtime.f
    public void move(int i10, int i11, int i12) {
        int i13 = this.f8338c == 0 ? this.f8337b : 0;
        this.f8336a.move(i10 + i13, i11 + i13, i12);
    }

    @Override // androidx.compose.runtime.f
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        e.a(this);
    }

    @Override // androidx.compose.runtime.f
    public /* bridge */ /* synthetic */ void onEndChanges() {
        e.b(this);
    }

    @Override // androidx.compose.runtime.f
    public void remove(int i10, int i11) {
        this.f8336a.remove(i10 + (this.f8338c == 0 ? this.f8337b : 0), i11);
    }

    @Override // androidx.compose.runtime.f
    public void up() {
        if (!(this.f8338c > 0)) {
            m.composeImmediateRuntimeError("OffsetApplier up called with no corresponding down");
        }
        this.f8338c--;
        this.f8336a.up();
    }
}
