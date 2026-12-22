package j$.util.stream;

import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: j$.util.stream.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1282j3 extends AbstractC1292l3 implements IntConsumer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f29517c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    public C1282j3(int i10) {
        this.f29517c = new int[i10];
    }

    @Override // j$.util.stream.AbstractC1292l3
    public final void a(Object obj, long j10) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i10 = 0; i10 < j10; i10++) {
            intConsumer.accept(this.f29517c[i10]);
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i10) {
        int i11 = this.f29529b;
        this.f29529b = i11 + 1;
        this.f29517c[i11] = i10;
    }
}
