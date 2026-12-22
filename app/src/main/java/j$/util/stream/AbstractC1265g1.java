package j$.util.stream;

import j$.util.Spliterator;
import java.util.Deque;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* JADX INFO: renamed from: j$.util.stream.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1265g1 extends AbstractC1275i1 implements Spliterator.OfPrimitive {
    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(Object obj) {
        E0 e02;
        if (!c()) {
            return false;
        }
        boolean zTryAdvance = ((Spliterator.OfPrimitive) this.f29509d).tryAdvance(obj);
        if (!zTryAdvance) {
            if (this.f29508c == null && (e02 = (E0) AbstractC1275i1.a(this.f29510e)) != null) {
                Spliterator.OfPrimitive ofPrimitiveSpliterator = e02.spliterator();
                this.f29509d = ofPrimitiveSpliterator;
                return ofPrimitiveSpliterator.tryAdvance(obj);
            }
            this.f29506a = null;
        }
        return zTryAdvance;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(Object obj) {
        if (this.f29506a == null) {
            return;
        }
        if (this.f29509d == null) {
            Spliterator spliterator = this.f29508c;
            if (spliterator == null) {
                Deque dequeB = b();
                while (true) {
                    E0 e02 = (E0) AbstractC1275i1.a(dequeB);
                    if (e02 != null) {
                        e02.g(obj);
                    } else {
                        this.f29506a = null;
                        return;
                    }
                }
            } else {
                ((Spliterator.OfPrimitive) spliterator).forEachRemaining(obj);
            }
        } else {
            while (tryAdvance(obj)) {
            }
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
