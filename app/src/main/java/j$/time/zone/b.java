package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f28956e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocalDateTime f28958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ZoneOffset f28959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ZoneOffset f28960d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f28957a, ((b) obj).f28957a);
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        localDateTime.getClass();
        this.f28957a = j$.com.android.tools.r8.a.q(localDateTime, zoneOffset);
        this.f28958b = localDateTime;
        this.f28959c = zoneOffset;
        this.f28960d = zoneOffset2;
    }

    public b(long j10, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f28957a = j10;
        this.f28958b = LocalDateTime.M(j10, 0, zoneOffset);
        this.f28959c = zoneOffset;
        this.f28960d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final boolean e() {
        return this.f28960d.f28692b > this.f28959c.f28692b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f28957a == bVar.f28957a && this.f28959c.equals(bVar.f28959c) && this.f28960d.equals(bVar.f28960d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f28958b.hashCode() ^ this.f28959c.f28692b) ^ Integer.rotateLeft(this.f28960d.f28692b, 16);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Transition[");
        sb2.append(e() ? "Gap" : "Overlap");
        sb2.append(" at ");
        sb2.append(this.f28958b);
        sb2.append(this.f28959c);
        sb2.append(" to ");
        sb2.append(this.f28960d);
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        return sb2.toString();
    }
}
