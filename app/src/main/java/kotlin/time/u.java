package kotlin.time;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u0000 \u00052\u00020\u0001:\u0003\u0006\u0007\bJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"Lkotlin/time/u;", "", "Lkotlin/time/TimeMark;", "markNow", "()Lkotlin/time/TimeMark;", "Companion", "c", "b", "a", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface u {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f32599a;

    /* JADX INFO: renamed from: kotlin.time.u$a, reason: from kotlin metadata */
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f32599a = new Companion();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lkotlin/time/u$b;", "Lkotlin/time/u$c;", "<init>", "()V", "Lkotlin/time/u$b$a;", "markNow-z9LOYto", "()J", "markNow", "", "toString", "()Ljava/lang/String;", "a", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements c {

        @NotNull
        public static final b INSTANCE = new b();

        public static final class a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f32600a;

            public /* synthetic */ a(long j10) {
                this.f32600a = j10;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ a m5141boximpl(long j10) {
                return new a(j10);
            }

            /* JADX INFO: renamed from: compareTo-6eNON_k, reason: not valid java name */
            public static final int m5142compareTo6eNON_k(long j10, long j11) {
                return e.m5064compareToLRDsOJo(m5151minus6eNON_k(j10, j11), e.INSTANCE.m5130getZEROUwyO8pc());
            }

            /* JADX INFO: renamed from: compareTo-impl, reason: not valid java name */
            public static int m5143compareToimpl(long j10, @NotNull d other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m5141boximpl(j10).compareTo(other);
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static long m5144constructorimpl(long j10) {
                return j10;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m5146equalsimpl(long j10, Object obj) {
                return (obj instanceof a) && j10 == ((a) obj).m5158unboximpl();
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m5147equalsimpl0(long j10, long j11) {
                return j10 == j11;
            }

            /* JADX INFO: renamed from: hasNotPassedNow-impl, reason: not valid java name */
            public static boolean m5148hasNotPassedNowimpl(long j10) {
                return e.m5086isNegativeimpl(m5145elapsedNowUwyO8pc(j10));
            }

            /* JADX INFO: renamed from: hasPassedNow-impl, reason: not valid java name */
            public static boolean m5149hasPassedNowimpl(long j10) {
                return !e.m5086isNegativeimpl(m5145elapsedNowUwyO8pc(j10));
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m5150hashCodeimpl(long j10) {
                return a2.k.a(j10);
            }

            /* JADX INFO: renamed from: minus-6eNON_k, reason: not valid java name */
            public static final long m5151minus6eNON_k(long j10, long j11) {
                return t.INSTANCE.m5137differenceBetweenfRLX17w(j10, j11);
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m5155toStringimpl(long j10) {
                return "ValueTimeMark(reading=" + j10 + ')';
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
            public long mo5052elapsedNowUwyO8pc() {
                return m5145elapsedNowUwyO8pc(this.f32600a);
            }

            @Override // kotlin.time.d
            public boolean equals(Object obj) {
                return m5146equalsimpl(this.f32600a, obj);
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            public boolean hasNotPassedNow() {
                return m5148hasNotPassedNowimpl(this.f32600a);
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            public boolean hasPassedNow() {
                return m5149hasPassedNowimpl(this.f32600a);
            }

            @Override // kotlin.time.d
            public int hashCode() {
                return m5150hashCodeimpl(this.f32600a);
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ d mo5053minusLRDsOJo(long j10) {
                return m5141boximpl(m5156minusLRDsOJo(j10));
            }

            @Override // kotlin.time.d
            /* JADX INFO: renamed from: minus-UwyO8pc */
            public long mo5054minusUwyO8pc(@NotNull d other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m5153minusUwyO8pc(this.f32600a, other);
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ d mo5055plusLRDsOJo(long j10) {
                return m5141boximpl(m5157plusLRDsOJo(j10));
            }

            public String toString() {
                return m5155toStringimpl(this.f32600a);
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ long m5158unboximpl() {
                return this.f32600a;
            }

            /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
            public static long m5145elapsedNowUwyO8pc(long j10) {
                return t.INSTANCE.m5138elapsedFrom6eNON_k(j10);
            }

            /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m5153minusUwyO8pc(long j10, @NotNull d other) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (other instanceof a) {
                    return m5151minus6eNON_k(j10, ((a) other).m5158unboximpl());
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m5155toStringimpl(j10)) + " and " + other);
            }

            @Override // java.lang.Comparable
            public /* bridge */ int compareTo(@NotNull d dVar) {
                return d.a.compareTo(this, dVar);
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ TimeMark mo5053minusLRDsOJo(long j10) {
                return m5141boximpl(m5156minusLRDsOJo(j10));
            }

            @Override // kotlin.time.d, kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ TimeMark mo5055plusLRDsOJo(long j10) {
                return m5141boximpl(m5157plusLRDsOJo(j10));
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public long m5156minusLRDsOJo(long j10) {
                return m5152minusLRDsOJo(this.f32600a, j10);
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public long m5157plusLRDsOJo(long j10) {
                return m5154plusLRDsOJo(this.f32600a, j10);
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public static long m5152minusLRDsOJo(long j10, long j11) {
                return t.INSTANCE.m5136adjustReading6QKq23U(j10, e.m5104unaryMinusUwyO8pc(j11));
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public static long m5154plusLRDsOJo(long j10, long j11) {
                return t.INSTANCE.m5136adjustReading6QKq23U(j10, j11);
            }
        }

        @Override // kotlin.time.u.c, kotlin.time.u
        public /* bridge */ /* synthetic */ d markNow() {
            return a.m5141boximpl(m5140markNowz9LOYto());
        }

        /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
        public long m5140markNowz9LOYto() {
            return t.INSTANCE.m5139markNowz9LOYto();
        }

        @NotNull
        public String toString() {
            return t.INSTANCE.toString();
        }

        @Override // kotlin.time.u.c, kotlin.time.u
        public /* bridge */ /* synthetic */ TimeMark markNow() {
            return a.m5141boximpl(m5140markNowz9LOYto());
        }
    }

    public interface c extends u {
        @Override // kotlin.time.u
        @NotNull
        /* synthetic */ TimeMark markNow();

        @Override // kotlin.time.u
        @NotNull
        d markNow();
    }

    @NotNull
    TimeMark markNow();
}
