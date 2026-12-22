package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: renamed from: j$.util.stream.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1313q extends AbstractC1286k2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231a f29567c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1313q(AbstractC1231a abstractC1231a, InterfaceC1320r2 interfaceC1320r2, int i10) {
        super(interfaceC1320r2);
        this.f29566b = i10;
        this.f29567c = abstractC1231a;
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        switch (this.f29566b) {
            case 4:
                this.f29524a.c(-1L);
                break;
            default:
                super.c(j10);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC1306o2, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        switch (this.f29566b) {
            case 0:
                this.f29524a.accept(((DoubleFunction) ((r) this.f29567c).f29576t).apply(d10));
                return;
            case 1:
                this.f29524a.accept(((DoubleUnaryOperator) ((C1322s) this.f29567c).f29582t).applyAsDouble(d10));
                return;
            case 2:
                ((C1327t) this.f29567c).getClass();
                DoubleToIntFunction doubleToIntFunction = null;
                doubleToIntFunction.applyAsInt(d10);
                throw null;
            case 3:
                ((C1332u) this.f29567c).getClass();
                DoubleToLongFunction doubleToLongFunction = null;
                doubleToLongFunction.applyAsLong(d10);
                throw null;
            case 4:
                ((C1342w) this.f29567c).getClass();
                DoublePredicate doublePredicate = null;
                doublePredicate.test(d10);
                throw null;
            default:
                ((DoubleConsumer) ((C1322s) this.f29567c).f29582t).accept(d10);
                this.f29524a.accept(d10);
                return;
        }
    }
}
