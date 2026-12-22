package kotlin.time;

import kotlin.Metadata;
import kotlin.time.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001c"}, d2 = {"Lkotlin/time/t;", "Lkotlin/time/u$c;", "<init>", "()V", "", "a", "()J", "", "toString", "()Ljava/lang/String;", "Lkotlin/time/u$b$a;", "markNow-z9LOYto", "markNow", "timeMark", "Lkotlin/time/e;", "elapsedFrom-6eNON_k", "(J)J", "elapsedFrom", "one", "another", "differenceBetween-fRLX17w", "(JJ)J", "differenceBetween", "duration", "adjustReading-6QKq23U", "adjustReading", "J", "zero", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t implements u.c {

    @NotNull
    public static final t INSTANCE = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final long zero = System.nanoTime();

    private final long a() {
        return System.nanoTime() - zero;
    }

    /* JADX INFO: renamed from: adjustReading-6QKq23U, reason: not valid java name */
    public final long m5136adjustReading6QKq23U(long timeMark, long duration) {
        return u.b.a.m5144constructorimpl(s.m5135saturatingAddNuflL3o(timeMark, DurationUnit.NANOSECONDS, duration));
    }

    /* JADX INFO: renamed from: differenceBetween-fRLX17w, reason: not valid java name */
    public final long m5137differenceBetweenfRLX17w(long one, long another) {
        return s.saturatingOriginsDiff(one, another, DurationUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: elapsedFrom-6eNON_k, reason: not valid java name */
    public final long m5138elapsedFrom6eNON_k(long timeMark) {
        return s.saturatingDiff(a(), timeMark, DurationUnit.NANOSECONDS);
    }

    @Override // kotlin.time.u.c, kotlin.time.u
    public /* bridge */ /* synthetic */ d markNow() {
        return u.b.a.m5141boximpl(m5139markNowz9LOYto());
    }

    /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
    public long m5139markNowz9LOYto() {
        return u.b.a.m5144constructorimpl(a());
    }

    @NotNull
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    @Override // kotlin.time.u.c, kotlin.time.u
    public /* bridge */ /* synthetic */ TimeMark markNow() {
        return u.b.a.m5141boximpl(m5139markNowz9LOYto());
    }
}
