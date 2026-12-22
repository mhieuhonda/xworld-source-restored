package j$.util.stream;

import j$.util.C1229q;
import j$.util.Map;
import j$.util.Objects;
import j$.util.function.BiConsumer$CC;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.stream.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1273i implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f29503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29505d;

    public /* synthetic */ C1273i(Function function, Object obj, Object obj2, int i10) {
        this.f29502a = i10;
        this.f29503b = function;
        this.f29504c = obj;
        this.f29505d = obj2;
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f29502a) {
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i10 = this.f29502a;
        Object obj3 = this.f29505d;
        Object obj4 = this.f29504c;
        Function function = this.f29503b;
        switch (i10) {
            case 0:
                Set set = Collectors.f29233a;
                Map.EL.merge((java.util.Map) obj, function.apply(obj2), ((Function) obj4).apply(obj2), (BinaryOperator) obj3);
                break;
            default:
                Set set2 = Collectors.f29233a;
                ((BiConsumer) obj3).accept(Map.EL.computeIfAbsent((java.util.Map) obj, Objects.requireNonNull(function.apply(obj2), "element cannot be mapped to a null key"), new C1229q(5, (Supplier) obj4)), obj2);
                break;
        }
    }
}
