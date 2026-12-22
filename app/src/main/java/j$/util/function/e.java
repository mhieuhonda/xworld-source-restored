package j$.util.function;

import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f29157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function f29158c;

    public /* synthetic */ e(Function function, Function function2, int i10) {
        this.f29156a = i10;
        this.f29157b = function;
        this.f29158c = function2;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: andThen */
    public final /* synthetic */ Function mo4908andThen(Function function) {
        switch (this.f29156a) {
        }
        return Function$CC.$default$andThen(this, function);
    }

    public final /* synthetic */ Function compose(Function function) {
        switch (this.f29156a) {
        }
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f29156a) {
            case 0:
                return this.f29158c.apply(this.f29157b.apply(obj));
            default:
                return this.f29157b.apply(this.f29158c.apply(obj));
        }
    }
}
