package j$.util;

import j$.util.function.IntConsumer$CC;
import j$.util.stream.InterfaceC1320r2;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements IntConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f28996b;

    public /* synthetic */ G(Consumer consumer, int i10) {
        this.f28995a = i10;
        this.f28996b = consumer;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i10) {
        switch (this.f28995a) {
            case 0:
                this.f28996b.accept(Integer.valueOf(i10));
                break;
            default:
                ((InterfaceC1320r2) this.f28996b).accept(i10);
                break;
        }
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f28995a) {
        }
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }
}
