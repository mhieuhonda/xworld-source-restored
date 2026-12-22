package j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.stream.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1283k implements Collector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Supplier f29518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BiConsumer f29519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BinaryOperator f29520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function f29521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f29522e;

    public C1283k(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator, Function function, Set set) {
        this.f29518a = supplier;
        this.f29519b = biConsumer;
        this.f29520c = binaryOperator;
        this.f29521d = function;
        this.f29522e = set;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1283k(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator, Set set) {
        this(supplier, biConsumer, binaryOperator, new j$.time.d(24), set);
        Set set2 = Collectors.f29233a;
    }

    @Override // j$.util.stream.Collector
    public final BiConsumer accumulator() {
        return this.f29519b;
    }

    @Override // j$.util.stream.Collector
    public final Supplier supplier() {
        return this.f29518a;
    }

    @Override // j$.util.stream.Collector
    public final BinaryOperator combiner() {
        return this.f29520c;
    }

    @Override // j$.util.stream.Collector
    public final Function finisher() {
        return this.f29521d;
    }

    @Override // j$.util.stream.Collector
    public final Set characteristics() {
        return this.f29522e;
    }
}
