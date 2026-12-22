package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class I implements V3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29276b;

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

    @Override // java.util.function.Consumer
    /* JADX INFO: renamed from: accept, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void n(Object obj) {
        if (this.f29275a) {
            return;
        }
        this.f29275a = true;
        this.f29276b = obj;
    }

    @Override // j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return this.f29275a;
    }
}
