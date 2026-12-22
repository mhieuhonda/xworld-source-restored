package j$.util.function;

import java.util.Comparator;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f29150b;

    public /* synthetic */ b(Comparator comparator, int i10) {
        this.f29149a = i10;
        this.f29150b = comparator;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f29149a) {
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f29149a) {
            case 0:
                if (this.f29150b.compare(obj, obj2) < 0) {
                    break;
                }
                break;
            default:
                if (this.f29150b.compare(obj, obj2) > 0) {
                    break;
                }
                break;
        }
        return obj2;
    }
}
