package j$.util.stream;

import j$.util.OptionalDouble;
import j$.util.function.DoubleConsumer$CC;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends I implements InterfaceC1306o2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f29246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f29247d;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
    }

    @Override // j$.util.stream.I, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        n(Double.valueOf(d10));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f29275a) {
            return OptionalDouble.of(((Double) this.f29276b).doubleValue());
        }
        return null;
    }

    static {
        EnumC1267g3 enumC1267g3 = EnumC1267g3.DOUBLE_VALUE;
        f29246c = new D(true, enumC1267g3, OptionalDouble.empty(), new C1288l(16), new C1288l(17));
        f29247d = new D(false, enumC1267g3, OptionalDouble.empty(), new C1288l(16), new C1288l(17));
    }
}
