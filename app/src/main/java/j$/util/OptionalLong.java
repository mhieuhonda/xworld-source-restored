package j$.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class OptionalLong {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final OptionalLong f29013c = new OptionalLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29015b;

    public OptionalLong() {
        this.f29014a = false;
        this.f29015b = 0L;
    }

    public static OptionalLong empty() {
        return f29013c;
    }

    public OptionalLong(long j10) {
        this.f29014a = true;
        this.f29015b = j10;
    }

    public static OptionalLong of(long j10) {
        return new OptionalLong(j10);
    }

    public long getAsLong() {
        if (!this.f29014a) {
            throw new NoSuchElementException("No value present");
        }
        return this.f29015b;
    }

    public boolean isPresent() {
        return this.f29014a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptionalLong)) {
            return false;
        }
        OptionalLong optionalLong = (OptionalLong) obj;
        boolean z10 = this.f29014a;
        return (z10 && optionalLong.f29014a) ? this.f29015b == optionalLong.f29015b : z10 == optionalLong.f29014a;
    }

    public final int hashCode() {
        if (!this.f29014a) {
            return 0;
        }
        long j10 = this.f29015b;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public final String toString() {
        if (this.f29014a) {
            return "OptionalLong[" + this.f29015b + "]";
        }
        return "OptionalLong.empty";
    }
}
