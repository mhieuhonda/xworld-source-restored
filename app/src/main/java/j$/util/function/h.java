package j$.util.function;

import java.util.function.LongUnaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements LongUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LongUnaryOperator f29164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LongUnaryOperator f29165c;

    public /* synthetic */ h(LongUnaryOperator longUnaryOperator, LongUnaryOperator longUnaryOperator2, int i10) {
        this.f29163a = i10;
        this.f29164b = longUnaryOperator;
        this.f29165c = longUnaryOperator2;
    }

    public final /* synthetic */ LongUnaryOperator andThen(LongUnaryOperator longUnaryOperator) {
        switch (this.f29163a) {
        }
        return LongUnaryOperator$CC.$default$andThen(this, longUnaryOperator);
    }

    public final /* synthetic */ LongUnaryOperator compose(LongUnaryOperator longUnaryOperator) {
        switch (this.f29163a) {
        }
        return LongUnaryOperator$CC.$default$compose(this, longUnaryOperator);
    }

    @Override // java.util.function.LongUnaryOperator
    public final long applyAsLong(long j10) {
        switch (this.f29163a) {
            case 0:
                return this.f29165c.applyAsLong(this.f29164b.applyAsLong(j10));
            default:
                return this.f29164b.applyAsLong(this.f29165c.applyAsLong(j10));
        }
    }
}
