package androidx.compose.animation.core;

import androidx.compose.runtime.j3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends b1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4474c;

    public q0(Object obj) {
        super(null);
        this.f4473b = j3.mutableStateOf$default(obj, null, 2, null);
        this.f4474c = j3.mutableStateOf$default(obj, null, 2, null);
    }

    @Override // androidx.compose.animation.core.b1
    public Object getCurrentState() {
        return this.f4473b.getValue();
    }

    @Override // androidx.compose.animation.core.b1
    public Object getTargetState() {
        return this.f4474c.getValue();
    }

    public final boolean isIdle() {
        return Intrinsics.areEqual(getCurrentState(), getTargetState()) && !isRunning$animation_core_release();
    }

    public void setCurrentState$animation_core_release(Object obj) {
        this.f4473b.setValue(obj);
    }

    public void setTargetState(Object obj) {
        this.f4474c.setValue(obj);
    }

    @Override // androidx.compose.animation.core.b1
    public void transitionConfigured$animation_core_release(@NotNull Transition transition) {
    }
}
