package j$.util.stream;

import j$.util.OptionalLong;
import j$.util.function.LongConsumer$CC;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends I implements InterfaceC1316q2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f29258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f29259d;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return LongConsumer$CC.$default$andThen(this, longConsumer);
    }

    @Override // j$.util.stream.I, j$.util.stream.InterfaceC1320r2, j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        n(Long.valueOf(j10));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f29275a) {
            return OptionalLong.of(((Long) this.f29276b).longValue());
        }
        return null;
    }

    static {
        EnumC1267g3 enumC1267g3 = EnumC1267g3.LONG_VALUE;
        f29258c = new D(true, enumC1267g3, OptionalLong.empty(), new C1288l(20), new C1288l(21));
        f29259d = new D(false, enumC1267g3, OptionalLong.empty(), new C1288l(20), new C1288l(21));
    }
}
