package j$.util.stream;

import j$.util.function.LongConsumer$CC;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* JADX INFO: renamed from: j$.util.stream.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1309p0 extends AbstractC1318r0 implements InterfaceC1316q2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        k((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return LongConsumer$CC.$default$andThen(this, longConsumer);
    }

    @Override // j$.util.stream.InterfaceC1316q2
    public final /* synthetic */ void k(Long l10) {
        AbstractC1354y1.H(this, l10);
    }

    @Override // j$.util.stream.AbstractC1318r0, j$.util.stream.InterfaceC1320r2, j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        if (this.f29577a) {
            return;
        }
        LongPredicate longPredicate = null;
        longPredicate.test(j10);
        throw null;
    }
}
