package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;

/* JADX INFO: loaded from: classes2.dex */
public class L0 extends AbstractC1248d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC1354y1 f29307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LongFunction f29308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BinaryOperator f29309j;

    @Override // j$.util.stream.AbstractC1248d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC1248d abstractC1248d = this.f29448d;
        if (abstractC1248d != null) {
            this.f29450f = (F0) this.f29309j.apply((F0) ((L0) abstractC1248d).f29450f, (F0) ((L0) this.f29449e).f29450f);
        }
        super.onCompletion(countedCompleter);
    }

    public L0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, LongFunction longFunction, BinaryOperator binaryOperator) {
        super(abstractC1354y1, spliterator);
        this.f29307h = abstractC1354y1;
        this.f29308i = longFunction;
        this.f29309j = binaryOperator;
    }

    public L0(L0 l02, Spliterator spliterator) {
        super(l02, spliterator);
        this.f29307h = l02.f29307h;
        this.f29308i = l02.f29308i;
        this.f29309j = l02.f29309j;
    }

    @Override // j$.util.stream.AbstractC1248d
    public AbstractC1248d c(Spliterator spliterator) {
        return new L0(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1248d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final F0 a() {
        InterfaceC1348x0 interfaceC1348x0 = (InterfaceC1348x0) this.f29308i.apply(this.f29307h.h0(this.f29446b));
        this.f29307h.v0(this.f29446b, interfaceC1348x0);
        return interfaceC1348x0.build();
    }
}
