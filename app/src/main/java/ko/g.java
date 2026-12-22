package ko;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f30251d;

    public g(Object obj) {
        this(0L, 0L, 0L);
        this.f30251d = obj;
    }

    public long calculateRemainingTime() {
        long j10 = this.f30249b;
        if (j10 == -1) {
            return -1L;
        }
        long j11 = j10 - this.f30248a;
        if (j11 == 0) {
            return 0L;
        }
        long j12 = this.f30250c;
        if (j12 == 0) {
            return -1L;
        }
        long j13 = j11 / j12;
        return j11 % j12 > 0 ? j13 + 1 : j13;
    }

    public long getCurrentSize() {
        return this.f30248a;
    }

    public float getFraction() {
        long j10 = this.f30249b;
        if (j10 == -1) {
            return 0.0f;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("totalSize must be greater than 0, but it was " + this.f30249b);
        }
        long j11 = this.f30248a;
        if (j11 <= j10) {
            return (j11 * 1.0f) / j10;
        }
        throw new IllegalArgumentException("totalSize can't be greater than totalSize, currentSize=" + this.f30248a + " totalSize=" + this.f30249b);
    }

    public int getProgress() {
        return (int) (getFraction() * 100.0f);
    }

    public Object getResult() {
        return this.f30251d;
    }

    public long getSpeed() {
        return this.f30250c;
    }

    public long getTotalSize() {
        return this.f30249b;
    }

    public String toString() {
        return "Progress{fraction=" + getFraction() + ", currentSize=" + this.f30248a + ", totalSize=" + this.f30249b + ", speed=" + this.f30250c + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public g(long j10, long j11, long j12) {
        this.f30248a = j10;
        this.f30249b = j11;
        this.f30250c = j12;
    }
}
