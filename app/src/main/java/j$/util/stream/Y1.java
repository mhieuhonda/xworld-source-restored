package j$.util.stream;

/* JADX INFO: loaded from: classes2.dex */
public final class Y1 extends Z1 {
    @Override // j$.util.stream.U1, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f29406b);
    }

    @Override // j$.util.stream.T1
    public final void l(T1 t12) {
        this.f29406b += ((Z1) t12).f29406b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f29406b++;
    }
}
