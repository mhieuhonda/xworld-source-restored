package j$.util.stream;

import j$.util.OptionalInt;
import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends I implements InterfaceC1311p2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f29253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f29254d;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.I, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        n(Integer.valueOf(i10));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f29275a) {
            return OptionalInt.of(((Integer) this.f29276b).intValue());
        }
        return null;
    }

    static {
        EnumC1267g3 enumC1267g3 = EnumC1267g3.INT_VALUE;
        f29253c = new D(true, enumC1267g3, OptionalInt.empty(), new C1288l(18), new C1288l(19));
        f29254d = new D(false, enumC1267g3, OptionalInt.empty(), new C1288l(18), new C1288l(19));
    }
}
