package j$.util.stream;

import j$.util.C1368z;
import j$.util.Optional;
import j$.util.OptionalDouble;
import j$.util.OptionalInt;
import j$.util.OptionalLong;
import j$.util.function.BiConsumer$CC;
import j$.util.function.Predicate$CC;
import java.util.LinkedHashSet;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleFunction;
import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;

/* JADX INFO: renamed from: j$.util.stream.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1288l implements Supplier, BiConsumer, DoubleBinaryOperator, ObjDoubleConsumer, DoubleFunction, ToDoubleFunction, IntFunction, Predicate, ToIntFunction, IntBinaryOperator, ObjIntConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29526a;

    public /* synthetic */ C1288l(int i10) {
        this.f29526a = i10;
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i10) {
        ((j$.util.A) obj).accept(i10);
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f29526a) {
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f29526a) {
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d10) {
        return Double.valueOf(d10);
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d10, double d11) {
        switch (this.f29526a) {
            case 4:
                return Math.min(d10, d11);
            default:
                return Math.max(d10, d11);
        }
    }

    @Override // java.util.function.IntBinaryOperator
    public int applyAsInt(int i10, int i11) {
        return Math.min(i10, i11);
    }

    public /* synthetic */ Predicate negate() {
        switch (this.f29526a) {
        }
        return Predicate$CC.$default$negate(this);
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        switch (this.f29526a) {
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        switch (this.f29526a) {
            case 16:
                return ((OptionalDouble) obj).isPresent();
            case 17:
            case 19:
            default:
                return ((Optional) obj).isPresent();
            case 18:
                return ((OptionalInt) obj).isPresent();
            case 20:
                return ((OptionalLong) obj).isPresent();
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f29526a) {
            case 0:
                return new LinkedHashSet();
            case 5:
                return new double[4];
            case 14:
                return new double[3];
            case 17:
                return new E();
            case 19:
                return new F();
            case 21:
                return new G();
            default:
                return new H();
        }
    }

    @Override // java.util.function.ToDoubleFunction
    public double applyAsDouble(Object obj) {
        return ((Double) obj).doubleValue();
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d10) {
        switch (this.f29526a) {
            case 6:
                double[] dArr = (double[]) obj;
                dArr[2] = dArr[2] + 1.0d;
                Collectors.a(dArr, d10);
                dArr[3] = dArr[3] + d10;
                break;
            case 7:
            default:
                double[] dArr2 = (double[]) obj;
                Collectors.a(dArr2, d10);
                dArr2[2] = dArr2[2] + d10;
                break;
            case 8:
                ((C1368z) obj).accept(d10);
                break;
        }
    }

    @Override // java.util.function.ToIntFunction
    public int applyAsInt(Object obj) {
        return ((Integer) obj).intValue();
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f29526a) {
            case 1:
                ((LinkedHashSet) obj).add(obj2);
                break;
            case 2:
                ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
                break;
            case 3:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                Collectors.a(dArr, dArr2[0]);
                Collectors.a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                break;
            case 4:
            case 5:
            case 6:
            default:
                ((C1368z) obj).a((C1368z) obj2);
                break;
            case 7:
                double[] dArr3 = (double[]) obj;
                double[] dArr4 = (double[]) obj2;
                Collectors.a(dArr3, dArr4[0]);
                Collectors.a(dArr3, dArr4[1]);
                dArr3[2] = dArr3[2] + dArr4[2];
                dArr3[3] = dArr3[3] + dArr4[3];
                break;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i10) {
        switch (this.f29526a) {
            case 12:
                return new Double[i10];
            case 24:
                return new Object[i10];
            case 25:
                return new Integer[i10];
            default:
                return Integer.valueOf(i10);
        }
    }
}
