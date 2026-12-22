package androidx.compose.animation.core;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.r3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h implements r3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f4414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f4416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4419f;

    public h(@NotNull d1 d1Var, Object obj, n nVar, long j10, long j11, boolean z10) {
        n nVarCopy;
        this.f4414a = d1Var;
        this.f4415b = j3.mutableStateOf$default(obj, null, 2, null);
        this.f4416c = (nVar == null || (nVarCopy = o.copy(nVar)) == null) ? i.createZeroVectorFrom(d1Var, obj) : nVarCopy;
        this.f4417d = j10;
        this.f4418e = j11;
        this.f4419f = z10;
    }

    public final long getFinishedTimeNanos() {
        return this.f4418e;
    }

    public final long getLastFrameTimeNanos() {
        return this.f4417d;
    }

    @NotNull
    public final d1 getTypeConverter() {
        return this.f4414a;
    }

    @Override // androidx.compose.runtime.r3
    public Object getValue() {
        return this.f4415b.getValue();
    }

    public final Object getVelocity() {
        return this.f4414a.getConvertFromVector().invoke(this.f4416c);
    }

    @NotNull
    public final n getVelocityVector() {
        return this.f4416c;
    }

    public final boolean isRunning() {
        return this.f4419f;
    }

    public final void setFinishedTimeNanos$animation_core_release(long j10) {
        this.f4418e = j10;
    }

    public final void setLastFrameTimeNanos$animation_core_release(long j10) {
        this.f4417d = j10;
    }

    public final void setRunning$animation_core_release(boolean z10) {
        this.f4419f = z10;
    }

    public void setValue$animation_core_release(Object obj) {
        this.f4415b.setValue(obj);
    }

    public final void setVelocityVector$animation_core_release(@NotNull n nVar) {
        this.f4416c = nVar;
    }

    @NotNull
    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + getVelocity() + ", isRunning=" + this.f4419f + ", lastFrameTimeNanos=" + this.f4417d + ", finishedTimeNanos=" + this.f4418e + ')';
    }

    public /* synthetic */ h(d1 d1Var, Object obj, n nVar, long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d1Var, obj, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? Long.MIN_VALUE : j10, (i10 & 16) != 0 ? Long.MIN_VALUE : j11, (i10 & 32) != 0 ? false : z10);
    }
}
