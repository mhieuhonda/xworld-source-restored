package j$.util;

import j$.util.function.DoubleConsumer$CC;
import j$.util.stream.InterfaceC1320r2;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements DoubleConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f28992b;

    public /* synthetic */ D(Consumer consumer, int i10) {
        this.f28991a = i10;
        this.f28992b = consumer;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d10) {
        switch (this.f28991a) {
            case 0:
                this.f28992b.accept(Double.valueOf(d10));
                break;
            default:
                ((InterfaceC1320r2) this.f28992b).accept(d10);
                break;
        }
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f28991a) {
        }
        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
    }
}
