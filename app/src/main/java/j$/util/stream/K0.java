package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;

/* JADX INFO: loaded from: classes2.dex */
public final class K0 extends L0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f29299k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, LongFunction longFunction, BinaryOperator binaryOperator, int i10) {
        super(abstractC1354y1, spliterator, longFunction, binaryOperator);
        this.f29299k = i10;
    }

    @Override // j$.util.stream.L0, j$.util.stream.AbstractC1248d
    public final AbstractC1248d c(Spliterator spliterator) {
        switch (this.f29299k) {
        }
        return new L0(this, spliterator);
    }

    @Override // j$.util.stream.L0, j$.util.stream.AbstractC1248d
    public final /* bridge */ /* synthetic */ Object a() {
        switch (this.f29299k) {
        }
        return a();
    }
}
