package j$.util;

import j$.util.Map;
import j$.util.function.BiFunction$CC;
import j$.util.function.BiPredicate$CC;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.AbstractC1231a;
import j$.util.stream.C1284k0;
import j$.util.stream.C1289l0;
import j$.util.stream.C1317q3;
import j$.util.stream.C1331t3;
import j$.util.stream.C1341v3;
import j$.util.stream.Collectors;
import j$.util.stream.DoubleStream;
import j$.util.stream.EnumC1257e3;
import j$.util.stream.InterfaceC1320r2;
import j$.util.stream.L3;
import j$.util.stream.LongStream;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1229q implements Consumer, BiPredicate, Predicate, Supplier, Function, BinaryOperator, DoubleFunction, LongFunction, BooleanSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29198b;

    public /* synthetic */ C1229q(int i10) {
        this.f29197a = i10;
    }

    public /* synthetic */ C1229q(int i10, Object obj) {
        this.f29197a = i10;
        this.f29198b = obj;
    }

    public /* synthetic */ BiPredicate and(BiPredicate biPredicate) {
        return BiPredicate$CC.$default$and(this, biPredicate);
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        return Predicate$CC.$default$and(this, predicate);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return BiFunction$CC.$default$andThen(this, function);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f29197a) {
            case 0:
                break;
            case 10:
                break;
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: andThen */
    public /* synthetic */ Function mo4908andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    public /* synthetic */ BiPredicate negate() {
        return BiPredicate$CC.$default$negate(this);
    }

    /* JADX INFO: renamed from: negate, reason: collision with other method in class */
    public /* synthetic */ Predicate m4909negate() {
        return Predicate$CC.$default$negate(this);
    }

    public /* synthetic */ BiPredicate or(BiPredicate biPredicate) {
        return BiPredicate$CC.$default$or(this, biPredicate);
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        return !((Predicate) this.f29198b).test(obj);
    }

    @Override // java.util.function.BiPredicate
    public boolean test(Object obj, Object obj2) {
        return !((BiPredicate) this.f29198b).test(obj, obj2);
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d10) {
        Object objApply = ((DoubleFunction) this.f29198b).apply(d10);
        if (objApply == null) {
            return null;
        }
        if (objApply instanceof DoubleStream) {
            return j$.util.stream.C.e((DoubleStream) objApply);
        }
        if (objApply instanceof java.util.stream.DoubleStream) {
            return j$.util.stream.B.e((java.util.stream.DoubleStream) objApply);
        }
        C1219g.a(objApply.getClass(), "java.util.stream.DoubleStream");
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j10) {
        Object objApply = ((LongFunction) this.f29198b).apply(j10);
        if (objApply == null) {
            return null;
        }
        if (objApply instanceof LongStream) {
            return C1289l0.e((LongStream) objApply);
        }
        if (objApply instanceof java.util.stream.LongStream) {
            return C1284k0.e((java.util.stream.LongStream) objApply);
        }
        C1219g.a(objApply.getClass(), "java.util.stream.LongStream");
        throw null;
    }

    @Override // java.util.function.BooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f29197a) {
            case 13:
                C1317q3 c1317q3 = (C1317q3) this.f29198b;
                return c1317q3.f29496d.tryAdvance(c1317q3.f29497e);
            case 14:
                C1331t3 c1331t3 = (C1331t3) this.f29198b;
                return c1331t3.f29496d.tryAdvance(c1331t3.f29497e);
            case 15:
                C1341v3 c1341v3 = (C1341v3) this.f29198b;
                return c1341v3.f29496d.tryAdvance(c1341v3.f29497e);
            default:
                L3 l32 = (L3) this.f29198b;
                return l32.f29496d.tryAdvance(l32.f29497e);
        }
    }

    public void a(EnumC1257e3 enumC1257e3) {
        ((EnumMap) ((java.util.Map) this.f29198b)).put(enumC1257e3, 1);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f29197a) {
            case 3:
                return ((AbstractC1231a) this.f29198b).H0(0);
            case 4:
                return (Spliterator) this.f29198b;
            default:
                CharSequence charSequence = (CharSequence) this.f29198b;
                java.util.Set set = Collectors.f29233a;
                return new StringJoiner(charSequence, "", "");
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        BinaryOperator binaryOperator = (BinaryOperator) this.f29198b;
        java.util.Map map = (java.util.Map) obj;
        java.util.Set set = Collectors.f29233a;
        for (Map.Entry entry : ((java.util.Map) obj2).entrySet()) {
            Map.EL.merge(map, entry.getKey(), entry.getValue(), binaryOperator);
        }
        return map;
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        switch (this.f29197a) {
            case 0:
                ((Consumer) this.f29198b).accept(new r((Map.Entry) obj));
                break;
            case 10:
                ((InterfaceC1320r2) this.f29198b).accept(obj);
                break;
            default:
                ((java.util.List) this.f29198b).add(obj);
                break;
        }
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Supplier supplier = (Supplier) this.f29198b;
        java.util.Set set = Collectors.f29233a;
        return supplier.get();
    }
}
