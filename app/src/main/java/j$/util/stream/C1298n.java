package j$.util.stream;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* JADX INFO: renamed from: j$.util.stream.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1298n extends AbstractC1301n2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f29539c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1298n(AbstractC1231a abstractC1231a, InterfaceC1320r2 interfaceC1320r2, int i10) {
        super(interfaceC1320r2);
        this.f29538b = i10;
        this.f29539c = abstractC1231a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1298n(InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29538b = 0;
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public void end() {
        switch (this.f29538b) {
            case 0:
                this.f29539c = null;
                this.f29543a.end();
                break;
            default:
                super.end();
                break;
        }
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        switch (this.f29538b) {
            case 0:
                this.f29539c = new HashSet();
                this.f29543a.c(-1L);
                break;
            case 1:
            default:
                super.c(j10);
                break;
            case 2:
                this.f29543a.c(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f29538b) {
            case 0:
                if (!((Set) this.f29539c).contains(obj)) {
                    ((Set) this.f29539c).add(obj);
                    this.f29543a.accept(obj);
                }
                break;
            case 1:
                ((Consumer) ((r) this.f29539c).f29576t).accept(obj);
                this.f29543a.accept(obj);
                break;
            case 2:
                if (((Predicate) ((r) this.f29539c).f29576t).test(obj)) {
                    this.f29543a.accept(obj);
                }
                break;
            case 3:
                this.f29543a.accept(((C1251d2) this.f29539c).f29452t.apply(obj));
                break;
            case 4:
                this.f29543a.accept(((ToIntFunction) ((V) this.f29539c).f29393t).applyAsInt(obj));
                break;
            case 5:
                this.f29543a.accept(((ToLongFunction) ((C1254e0) this.f29539c).f29455t).applyAsLong(obj));
                break;
            default:
                this.f29543a.accept(((ToDoubleFunction) ((C1322s) this.f29539c).f29582t).applyAsDouble(obj));
                break;
        }
    }
}
