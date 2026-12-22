package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends TimeMark, Comparable {

    public static final class a {
        public static int compareTo(@NotNull d dVar, @NotNull d other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return e.m5064compareToLRDsOJo(dVar.mo5054minusUwyO8pc(other), e.INSTANCE.m5130getZEROUwyO8pc());
        }

        public static boolean hasNotPassedNow(@NotNull d dVar) {
            return TimeMark.a.hasNotPassedNow(dVar);
        }

        public static boolean hasPassedNow(@NotNull d dVar) {
            return TimeMark.a.hasPassedNow(dVar);
        }

        @NotNull
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static d m5062minusLRDsOJo(@NotNull d dVar, long j10) {
            return dVar.mo5055plusLRDsOJo(e.m5104unaryMinusUwyO8pc(j10));
        }
    }

    int compareTo(@NotNull d dVar);

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    /* synthetic */ long mo5052elapsedNowUwyO8pc();

    boolean equals(Object obj);

    @Override // kotlin.time.TimeMark
    /* synthetic */ boolean hasNotPassedNow();

    @Override // kotlin.time.TimeMark
    /* synthetic */ boolean hasPassedNow();

    int hashCode();

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo */
    /* synthetic */ TimeMark mo5053minusLRDsOJo(long j10);

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo */
    d mo5053minusLRDsOJo(long j10);

    /* JADX INFO: renamed from: minus-UwyO8pc */
    long mo5054minusUwyO8pc(@NotNull d dVar);

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo */
    /* synthetic */ TimeMark mo5055plusLRDsOJo(long j10);

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo */
    d mo5055plusLRDsOJo(long j10);
}
