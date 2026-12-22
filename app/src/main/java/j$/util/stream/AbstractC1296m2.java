package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.LongConsumer$CC;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: renamed from: j$.util.stream.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1296m2 implements InterfaceC1316q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1320r2 f29536a;

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void accept(double d10) {
        AbstractC1354y1.C();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void accept(int i10) {
        AbstractC1354y1.J();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        k((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return LongConsumer$CC.$default$andThen(this, longConsumer);
    }

    @Override // j$.util.stream.InterfaceC1316q2
    public final /* synthetic */ void k(Long l10) {
        AbstractC1354y1.H(this, l10);
    }

    public AbstractC1296m2(InterfaceC1320r2 interfaceC1320r2) {
        this.f29536a = (InterfaceC1320r2) Objects.requireNonNull(interfaceC1320r2);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void c(long j10) {
        this.f29536a.c(j10);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public void end() {
        this.f29536a.end();
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public boolean f() {
        return this.f29536a.f();
    }
}
