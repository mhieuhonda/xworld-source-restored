package androidx.compose.animation;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o4.e f4585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4586c;

    public static final class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f4587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f4588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4589c;

        public a(float f10, float f11, long j10) {
            this.f4587a = f10;
            this.f4588b = f11;
            this.f4589c = j10;
        }

        public static /* synthetic */ a copy$default(a aVar, float f10, float f11, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f4587a;
            }
            if ((i10 & 2) != 0) {
                f11 = aVar.f4588b;
            }
            if ((i10 & 4) != 0) {
                j10 = aVar.f4589c;
            }
            return aVar.copy(f10, f11, j10);
        }

        public final float component1() {
            return this.f4587a;
        }

        public final float component2() {
            return this.f4588b;
        }

        public final long component3() {
            return this.f4589c;
        }

        @NotNull
        public final a copy(float f10, float f11, long j10) {
            return new a(f10, f11, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f4587a, aVar.f4587a) == 0 && Float.compare(this.f4588b, aVar.f4588b) == 0 && this.f4589c == aVar.f4589c;
        }

        public final float getDistance() {
            return this.f4588b;
        }

        public final long getDuration() {
            return this.f4589c;
        }

        public final float getInitialVelocity() {
            return this.f4587a;
        }

        public int hashCode() {
            return (((Float.floatToIntBits(this.f4587a) * 31) + Float.floatToIntBits(this.f4588b)) * 31) + a2.k.a(this.f4589c);
        }

        public final float position(long j10) {
            long j11 = this.f4589c;
            return this.f4588b * Math.signum(this.f4587a) * androidx.compose.animation.a.INSTANCE.flingPosition(j11 > 0 ? j10 / j11 : 1.0f).getDistanceCoefficient();
        }

        @NotNull
        public String toString() {
            return "FlingInfo(initialVelocity=" + this.f4587a + ", distance=" + this.f4588b + ", duration=" + this.f4589c + ')';
        }

        public final float velocity(long j10) {
            long j11 = this.f4589c;
            return (((androidx.compose.animation.a.INSTANCE.flingPosition(j11 > 0 ? j10 / j11 : 1.0f).getVelocityCoefficient() * Math.signum(this.f4587a)) * this.f4588b) / this.f4589c) * 1000.0f;
        }
    }

    public q(float f10, @NotNull o4.e eVar) {
        this.f4584a = f10;
        this.f4585b = eVar;
        this.f4586c = a(eVar);
    }

    public final float a(o4.e eVar) {
        return r.a(0.84f, eVar.getDensity());
    }

    public final double b(float f10) {
        return androidx.compose.animation.a.INSTANCE.deceleration(f10, this.f4584a * this.f4586c);
    }

    public final float flingDistance(float f10) {
        return (float) (((double) (this.f4584a * this.f4586c)) * Math.exp((((double) r.f4590a) / (((double) r.f4590a) - 1.0d)) * b(f10)));
    }

    public final long flingDuration(float f10) {
        return (long) (Math.exp(b(f10) / (((double) r.f4590a) - 1.0d)) * 1000.0d);
    }

    @NotNull
    public final a flingInfo(float f10) {
        double dB = b(f10);
        double d10 = ((double) r.f4590a) - 1.0d;
        return new a(f10, (float) (((double) (this.f4584a * this.f4586c)) * Math.exp((((double) r.f4590a) / d10) * dB)), (long) (Math.exp(dB / d10) * 1000.0d));
    }

    @NotNull
    public final o4.e getDensity() {
        return this.f4585b;
    }
}
