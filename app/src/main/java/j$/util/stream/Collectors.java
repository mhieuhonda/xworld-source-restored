package j$.util.stream;

import j$.util.C1229q;
import j$.util.stream.Collector;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final class Collectors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f29233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f29234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f29235c;

    static {
        Collector.Characteristics characteristics = Collector.Characteristics.CONCURRENT;
        Collector.Characteristics characteristics2 = Collector.Characteristics.UNORDERED;
        Collector.Characteristics characteristics3 = Collector.Characteristics.IDENTITY_FINISH;
        Collections.unmodifiableSet(EnumSet.of(characteristics, characteristics2, characteristics3));
        Collections.unmodifiableSet(EnumSet.of(characteristics, characteristics2));
        f29233a = Collections.unmodifiableSet(EnumSet.of(characteristics3));
        f29234b = Collections.unmodifiableSet(EnumSet.of(characteristics2, characteristics3));
        f29235c = Collections.EMPTY_SET;
        Collections.unmodifiableSet(EnumSet.of(characteristics2));
    }

    public static <T> Collector<T, ?, List<T>> toList() {
        return new C1283k(new j$.time.d(17), new j$.time.d(18), new j$.time.d(23), f29233a);
    }

    public static <T> Collector<T, ?, Set<T>> toSet() {
        return new C1283k(new j$.time.d(20), new j$.time.d(21), new j$.time.d(28), f29234b);
    }

    public static Collector<CharSequence, ?, String> joining(CharSequence charSequence) {
        return new C1283k(new C1229q(6, charSequence), new j$.time.d(25), new j$.time.d(26), new j$.time.d(27), f29235c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, A, R, RR> Collector<T, A, RR> collectingAndThen(Collector<T, A, R> collector, Function<R, RR> function) {
        Set setCharacteristics = collector.characteristics();
        Collector.Characteristics characteristics = Collector.Characteristics.IDENTITY_FINISH;
        if (setCharacteristics.contains(characteristics)) {
            if (setCharacteristics.size() == 1) {
                setCharacteristics = f29235c;
            } else {
                EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setCharacteristics);
                enumSetCopyOf.remove(characteristics);
                setCharacteristics = Collections.unmodifiableSet(enumSetCopyOf);
            }
        }
        return new C1283k(collector.supplier(), collector.accumulator(), collector.combiner(), collector.finisher().mo4908andThen(function), setCharacteristics);
    }

    public static void a(double[] dArr, double d10) {
        double d11 = d10 - dArr[1];
        double d12 = dArr[0];
        double d13 = d12 + d11;
        dArr[1] = (d13 - d12) - d11;
        dArr[0] = d13;
    }

    public static <T, K> Collector<T, ?, Map<K, List<T>>> groupingBy(Function<? super T, ? extends K> function) {
        Collector list = toList();
        j$.time.d dVar = new j$.time.d(29);
        C1273i c1273i = new C1273i(function, list.supplier(), list.accumulator(), 1);
        C1229q c1229q = new C1229q(7, list.combiner());
        return list.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH) ? new C1283k(dVar, c1273i, c1229q, f29233a) : new C1283k(dVar, c1273i, c1229q, new C1278j(list.finisher(), 1), f29235c);
    }

    public static <T, K, U, M extends Map<K, U>> Collector<T, ?, M> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends U> function2, BinaryOperator<U> binaryOperator, Supplier<M> supplier) {
        return new C1283k(supplier, new C1273i(function, function2, binaryOperator, 0), new C1229q(7, binaryOperator), f29233a);
    }
}
