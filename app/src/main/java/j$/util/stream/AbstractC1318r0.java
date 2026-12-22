package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.stream.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1318r0 implements InterfaceC1320r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29578b;

    @Override // j$.util.stream.InterfaceC1320r2
    public /* synthetic */ void accept(double d10) {
        AbstractC1354y1.C();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public /* synthetic */ void accept(int i10) {
        AbstractC1354y1.J();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC1320r2, j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public /* synthetic */ void accept(long j10) {
        AbstractC1354y1.K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void c(long j10) {
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final /* synthetic */ void end() {
    }

    public AbstractC1318r0(EnumC1323s0 enumC1323s0) {
        this.f29578b = !enumC1323s0.f29585b;
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return this.f29577a;
    }
}
