package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A3 implements Consumer, IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29206a;

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0(Object obj) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1(Object obj) {
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        int i10 = this.f29206a;
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f29206a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i10) {
        switch (this.f29206a) {
            case 2:
                return new Integer[i10];
            case 3:
                return new Integer[i10];
            case 4:
                return new Long[i10];
            case 5:
                return new Long[i10];
            case 6:
                return new Double[i10];
            default:
                return new Double[i10];
        }
    }
}
