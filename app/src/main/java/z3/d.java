package z3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f48078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f48079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f48080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f48081d;

    public d(float f10, float f11, float f12, float f13) {
        this.f48078a = f10;
        this.f48079b = f11;
        this.f48080c = f12;
        this.f48081d = f13;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m6834containsk4lQ0M(long j10) {
        return f.m6847getXimpl(j10) >= this.f48078a && f.m6847getXimpl(j10) < this.f48080c && f.m6848getYimpl(j10) >= this.f48079b && f.m6848getYimpl(j10) < this.f48081d;
    }

    public final float getBottom() {
        return this.f48081d;
    }

    public final float getHeight() {
        return getBottom() - getTop();
    }

    public final float getLeft() {
        return this.f48078a;
    }

    public final float getRight() {
        return this.f48080c;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m6835getSizeNHjbRc() {
        return m.Size(getRight() - getLeft(), getBottom() - getTop());
    }

    public final float getTop() {
        return this.f48079b;
    }

    public final float getWidth() {
        return getRight() - getLeft();
    }

    public final void intersect(float f10, float f11, float f12, float f13) {
        this.f48078a = Math.max(f10, this.f48078a);
        this.f48079b = Math.max(f11, this.f48079b);
        this.f48080c = Math.min(f12, this.f48080c);
        this.f48081d = Math.min(f13, this.f48081d);
    }

    public final boolean isEmpty() {
        return this.f48078a >= this.f48080c || this.f48079b >= this.f48081d;
    }

    public final void set(float f10, float f11, float f12, float f13) {
        this.f48078a = f10;
        this.f48079b = f11;
        this.f48080c = f12;
        this.f48081d = f13;
    }

    public final void setBottom(float f10) {
        this.f48081d = f10;
    }

    public final void setLeft(float f10) {
        this.f48078a = f10;
    }

    public final void setRight(float f10) {
        this.f48080c = f10;
    }

    public final void setTop(float f10) {
        this.f48079b = f10;
    }

    @NotNull
    public String toString() {
        return "MutableRect(" + c.toStringAsFixed(this.f48078a, 1) + ", " + c.toStringAsFixed(this.f48079b, 1) + ", " + c.toStringAsFixed(this.f48080c, 1) + ", " + c.toStringAsFixed(this.f48081d, 1) + ')';
    }
}
