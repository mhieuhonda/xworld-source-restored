package j$.util;

import j$.util.function.LongConsumer$CC;
import j$.util.stream.InterfaceC1320r2;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements LongConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f29000b;

    public /* synthetic */ J(Consumer consumer, int i10) {
        this.f28999a = i10;
        this.f29000b = consumer;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j10) {
        switch (this.f28999a) {
            case 0:
                this.f29000b.accept(Long.valueOf(j10));
                break;
            default:
                ((InterfaceC1320r2) this.f29000b).accept(j10);
                break;
        }
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f28999a) {
        }
        return LongConsumer$CC.$default$andThen(this, longConsumer);
    }
}
