package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;

/* JADX INFO: renamed from: j$.util.stream.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1244c0 extends AbstractC1296m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231a f29441c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1244c0(AbstractC1231a abstractC1231a, InterfaceC1320r2 interfaceC1320r2, int i10) {
        super(interfaceC1320r2);
        this.f29440b = i10;
        this.f29441c = abstractC1231a;
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        switch (this.f29440b) {
            case 4:
                this.f29536a.c(-1L);
                break;
            default:
                super.c(j10);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        switch (this.f29440b) {
            case 0:
                this.f29536a.accept(((LongFunction) ((r) this.f29441c).f29576t).apply(j10));
                return;
            case 1:
                this.f29536a.accept(((LongUnaryOperator) ((C1254e0) this.f29441c).f29455t).applyAsLong(j10));
                return;
            case 2:
                ((C1327t) this.f29441c).getClass();
                LongToIntFunction longToIntFunction = null;
                longToIntFunction.applyAsInt(j10);
                throw null;
            case 3:
                ((C1342w) this.f29441c).getClass();
                LongToDoubleFunction longToDoubleFunction = null;
                longToDoubleFunction.applyAsDouble(j10);
                throw null;
            case 4:
                ((C1332u) this.f29441c).getClass();
                LongPredicate longPredicate = null;
                longPredicate.test(j10);
                throw null;
            default:
                ((LongConsumer) ((C1254e0) this.f29441c).f29455t).accept(j10);
                this.f29536a.accept(j10);
                return;
        }
    }
}
