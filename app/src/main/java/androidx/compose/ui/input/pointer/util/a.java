package androidx.compose.ui.input.pointer.util;

import o4.a0;
import o4.b0;
import z3.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VelocityTracker1D f9246a = new VelocityTracker1D(false, null, 3, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final VelocityTracker1D f9247b = new VelocityTracker1D(false, null, 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9248c = f.Companion.m6863getZeroF1C5BW0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9249d;

    /* JADX INFO: renamed from: addPosition-Uv8p0NA, reason: not valid java name */
    public final void m2936addPositionUv8p0NA(long j10, long j11) {
        this.f9246a.addDataPoint(j10, f.m6847getXimpl(j11));
        this.f9247b.addDataPoint(j10, f.m6848getYimpl(j11));
    }

    /* JADX INFO: renamed from: calculateVelocity-9UxMQ8M, reason: not valid java name */
    public final long m2937calculateVelocity9UxMQ8M() {
        return m2938calculateVelocityAH228Gc(b0.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    /* JADX INFO: renamed from: calculateVelocity-AH228Gc, reason: not valid java name */
    public final long m2938calculateVelocityAH228Gc(long j10) {
        if (a0.m5559getXimpl(j10) > 0.0f && a0.m5560getYimpl(j10) > 0.0f) {
            return b0.Velocity(this.f9246a.calculateVelocity(a0.m5559getXimpl(j10)), this.f9247b.calculateVelocity(a0.m5560getYimpl(j10)));
        }
        throw new IllegalStateException(("maximumVelocity should be a positive value. You specified=" + ((Object) a0.m5566toStringimpl(j10))).toString());
    }

    /* JADX INFO: renamed from: getCurrentPointerPositionAccumulator-F1C5BW0$ui_release, reason: not valid java name */
    public final long m2939getCurrentPointerPositionAccumulatorF1C5BW0$ui_release() {
        return this.f9248c;
    }

    public final long getLastMoveEventTimeStamp$ui_release() {
        return this.f9249d;
    }

    public final void resetTracking() {
        this.f9246a.resetTracking();
        this.f9247b.resetTracking();
        this.f9249d = 0L;
    }

    /* JADX INFO: renamed from: setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release, reason: not valid java name */
    public final void m2940setCurrentPointerPositionAccumulatork4lQ0M$ui_release(long j10) {
        this.f9248c = j10;
    }

    public final void setLastMoveEventTimeStamp$ui_release(long j10) {
        this.f9249d = j10;
    }
}
