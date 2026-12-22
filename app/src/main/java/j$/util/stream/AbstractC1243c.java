package j$.util.stream;

/* JADX INFO: renamed from: j$.util.stream.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1243c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f29439d;

    public abstract void clear();

    public AbstractC1243c() {
        this.f29436a = 4;
    }

    public AbstractC1243c(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i10);
        }
        this.f29436a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i10 - 1));
    }

    public final long count() {
        int i10 = this.f29438c;
        if (i10 == 0) {
            return this.f29437b;
        }
        return this.f29439d[i10] + ((long) this.f29437b);
    }
}
