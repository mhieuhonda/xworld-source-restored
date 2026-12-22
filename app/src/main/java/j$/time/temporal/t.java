package j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28943d;

    public static t f(long j10, long j11) {
        if (j10 > j11) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new t(j10, j10, j11, j11);
    }

    public static t g(long j10, long j11, long j12) {
        if (j10 > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j11 > j12) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j12) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new t(j10, 1L, j11, j12);
    }

    public t(long j10, long j11, long j12, long j13) {
        this.f28940a = j10;
        this.f28941b = j11;
        this.f28942c = j12;
        this.f28943d = j13;
    }

    public final boolean d() {
        return this.f28940a >= -2147483648L && this.f28943d <= 2147483647L;
    }

    public final boolean e(long j10) {
        return j10 >= this.f28940a && j10 <= this.f28943d;
    }

    public final int a(long j10, p pVar) {
        if (d() && e(j10)) {
            return (int) j10;
        }
        throw new j$.time.b(c(j10, pVar));
    }

    public final void b(long j10, p pVar) {
        if (!e(j10)) {
            throw new j$.time.b(c(j10, pVar));
        }
    }

    public final String c(long j10, p pVar) {
        if (pVar != null) {
            return "Invalid value for " + pVar + " (valid values " + this + "): " + j10;
        }
        return "Invalid value (valid values " + this + "): " + j10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j10 = this.f28940a;
        long j11 = this.f28941b;
        if (j10 > j11) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j12 = this.f28942c;
        long j13 = this.f28943d;
        if (j12 > j13) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j11 > j13) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f28940a == tVar.f28940a && this.f28941b == tVar.f28941b && this.f28942c == tVar.f28942c && this.f28943d == tVar.f28943d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f28940a;
        long j11 = this.f28941b;
        long j12 = j10 + (j11 << 16) + (j11 >> 48);
        long j13 = this.f28942c;
        long j14 = j12 + (j13 << 32) + (j13 >> 32);
        long j15 = this.f28943d;
        long j16 = j14 + (j15 << 48) + (j15 >> 16);
        return (int) (j16 ^ (j16 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f28940a);
        if (this.f28940a != this.f28941b) {
            sb2.append('/');
            sb2.append(this.f28941b);
        }
        sb2.append(" - ");
        sb2.append(this.f28942c);
        if (this.f28942c != this.f28943d) {
            sb2.append('/');
            sb2.append(this.f28943d);
        }
        return sb2.toString();
    }
}
