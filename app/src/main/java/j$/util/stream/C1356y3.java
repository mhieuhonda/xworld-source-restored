package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.stream.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1356y3 extends AbstractC1361z3 implements Spliterator.OfLong {
    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.g(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.com.android.tools.r8.a.v(this, consumer);
    }

    @Override // j$.util.stream.C3
    public final Spliterator a(Spliterator spliterator, long j10, long j11, long j12, long j13) {
        return new C1356y3((Spliterator.OfLong) spliterator, j10, j11, j12, j13);
    }

    @Override // j$.util.stream.AbstractC1361z3
    public final Object b() {
        return new C0(1);
    }
}
