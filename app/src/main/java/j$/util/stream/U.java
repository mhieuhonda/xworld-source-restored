package j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public final class U extends AbstractC1291l2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231a f29389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(AbstractC1231a abstractC1231a, InterfaceC1320r2 interfaceC1320r2, int i10) {
        super(interfaceC1320r2);
        this.f29388b = i10;
        this.f29389c = abstractC1231a;
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        switch (this.f29388b) {
            case 5:
                this.f29528a.c(-1L);
                break;
            default:
                super.c(j10);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC1311p2, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        switch (this.f29388b) {
            case 0:
                this.f29528a.accept(((IntFunction) ((r) this.f29389c).f29576t).apply(i10));
                return;
            case 1:
                ((IntConsumer) ((V) this.f29389c).f29393t).accept(i10);
                this.f29528a.accept(i10);
                return;
            case 2:
                ((C1327t) this.f29389c).getClass();
                IntUnaryOperator intUnaryOperator = null;
                intUnaryOperator.applyAsInt(i10);
                throw null;
            case 3:
                ((C1332u) this.f29389c).getClass();
                IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i10);
                throw null;
            case 4:
                ((C1342w) this.f29389c).getClass();
                IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i10);
                throw null;
            default:
                ((C1327t) this.f29389c).getClass();
                IntPredicate intPredicate = null;
                intPredicate.test(i10);
                throw null;
        }
    }
}
