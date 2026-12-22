package j$.util.function;

import java.util.function.BiPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements BiPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BiPredicate f29147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BiPredicate f29148c;

    public /* synthetic */ a(BiPredicate biPredicate, BiPredicate biPredicate2, int i10) {
        this.f29146a = i10;
        this.f29147b = biPredicate;
        this.f29148c = biPredicate2;
    }

    public final /* synthetic */ BiPredicate and(BiPredicate biPredicate) {
        switch (this.f29146a) {
        }
        return BiPredicate$CC.$default$and(this, biPredicate);
    }

    public final /* synthetic */ BiPredicate negate() {
        switch (this.f29146a) {
        }
        return BiPredicate$CC.$default$negate(this);
    }

    public final /* synthetic */ BiPredicate or(BiPredicate biPredicate) {
        switch (this.f29146a) {
        }
        return BiPredicate$CC.$default$or(this, biPredicate);
    }

    @Override // java.util.function.BiPredicate
    public final boolean test(Object obj, Object obj2) {
        switch (this.f29146a) {
            case 0:
                return this.f29147b.test(obj, obj2) || this.f29148c.test(obj, obj2);
            default:
                return this.f29147b.test(obj, obj2) && this.f29148c.test(obj, obj2);
        }
    }
}
