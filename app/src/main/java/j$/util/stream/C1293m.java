package j$.util.stream;

import j$.util.Spliterator;

/* JADX INFO: renamed from: j$.util.stream.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1293m extends AbstractC1301n2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29530b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f29532d;

    public /* synthetic */ C1293m(InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1293m(X3 x32, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29532d = x32;
        this.f29531c = true;
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        switch (this.f29530b) {
            case 0:
                this.f29531c = false;
                this.f29532d = null;
                this.f29543a.c(-1L);
                break;
            case 1:
                this.f29543a.c(-1L);
                break;
            default:
                this.f29543a.c(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* JADX INFO: renamed from: accept */
    public final void n(Object obj) {
        switch (this.f29530b) {
            case 0:
                InterfaceC1320r2 interfaceC1320r2 = this.f29543a;
                if (obj == null) {
                    if (this.f29531c) {
                        return;
                    }
                    this.f29531c = true;
                    this.f29532d = null;
                    interfaceC1320r2.n((Object) null);
                    return;
                }
                Object obj2 = this.f29532d;
                if (obj2 == null || !obj.equals(obj2)) {
                    this.f29532d = obj;
                    interfaceC1320r2.n(obj);
                    return;
                }
                return;
            case 1:
                Stream stream = (Stream) ((C1251d2) this.f29532d).f29452t.apply(obj);
                if (stream != null) {
                    try {
                        boolean z10 = this.f29531c;
                        InterfaceC1320r2 interfaceC1320r22 = this.f29543a;
                        if (!z10) {
                            ((Stream) stream.sequential()).forEach(interfaceC1320r22);
                        } else {
                            Spliterator<T> spliterator = ((Stream) stream.sequential()).spliterator();
                            while (!interfaceC1320r22.f() && spliterator.tryAdvance(interfaceC1320r22)) {
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            stream.close();
                            break;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                    break;
                }
                if (stream != null) {
                    stream.close();
                    return;
                }
                return;
            default:
                if (this.f29531c) {
                    boolean zTest = ((X3) this.f29532d).f29400s.test(obj);
                    this.f29531c = zTest;
                    if (zTest) {
                        this.f29543a.n(obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public boolean f() {
        switch (this.f29530b) {
            case 1:
                this.f29531c = true;
                return this.f29543a.f();
            case 2:
                return !this.f29531c || this.f29543a.f();
            default:
                return super.f();
        }
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public void end() {
        switch (this.f29530b) {
            case 0:
                this.f29531c = false;
                this.f29532d = null;
                this.f29543a.end();
                break;
            default:
                super.end();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1293m(C1251d2 c1251d2, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29532d = c1251d2;
    }
}
