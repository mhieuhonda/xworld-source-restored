package o4;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {
    @NotNull
    /* JADX INFO: renamed from: IntRect-E1MhUcY, reason: not valid java name */
    public static final s m5751IntRectE1MhUcY(long j10, long j11) {
        return new s(q.m5720getXimpl(j10), q.m5721getYimpl(j10), q.m5720getXimpl(j11), q.m5721getYimpl(j11));
    }

    @NotNull
    /* JADX INFO: renamed from: IntRect-VbeCjmY, reason: not valid java name */
    public static final s m5752IntRectVbeCjmY(long j10, long j11) {
        return new s(q.m5720getXimpl(j10), q.m5721getYimpl(j10), q.m5720getXimpl(j10) + u.m5762getWidthimpl(j11), q.m5721getYimpl(j10) + u.m5761getHeightimpl(j11));
    }

    @NotNull
    /* JADX INFO: renamed from: IntRect-ar5cAso, reason: not valid java name */
    public static final s m5753IntRectar5cAso(long j10, int i10) {
        return new s(q.m5720getXimpl(j10) - i10, q.m5721getYimpl(j10) - i10, q.m5720getXimpl(j10) + i10, q.m5721getYimpl(j10) + i10);
    }

    @NotNull
    public static final s lerp(@NotNull s sVar, @NotNull s sVar2, float f10) {
        return new s(q4.b.lerp(sVar.getLeft(), sVar2.getLeft(), f10), q4.b.lerp(sVar.getTop(), sVar2.getTop(), f10), q4.b.lerp(sVar.getRight(), sVar2.getRight(), f10), q4.b.lerp(sVar.getBottom(), sVar2.getBottom(), f10));
    }

    @NotNull
    public static final s roundToIntRect(@NotNull z3.h hVar) {
        return new s(vb.d.roundToInt(hVar.getLeft()), vb.d.roundToInt(hVar.getTop()), vb.d.roundToInt(hVar.getRight()), vb.d.roundToInt(hVar.getBottom()));
    }

    @NotNull
    public static final z3.h toRect(@NotNull s sVar) {
        return new z3.h(sVar.getLeft(), sVar.getTop(), sVar.getRight(), sVar.getBottom());
    }
}
