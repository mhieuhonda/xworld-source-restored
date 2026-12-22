package j$.util.stream;

import j$.util.Spliterator;
import java.util.Deque;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.stream.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1270h1 extends AbstractC1275i1 {
    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        F0 f0A;
        if (!c()) {
            return false;
        }
        boolean zTryAdvance = this.f29509d.tryAdvance(consumer);
        if (!zTryAdvance) {
            if (this.f29508c == null && (f0A = AbstractC1275i1.a(this.f29510e)) != null) {
                Spliterator spliterator = f0A.spliterator();
                this.f29509d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f29506a = null;
        }
        return zTryAdvance;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f29506a == null) {
            return;
        }
        if (this.f29509d == null) {
            Spliterator spliterator = this.f29508c;
            if (spliterator == null) {
                Deque dequeB = b();
                while (true) {
                    F0 f0A = AbstractC1275i1.a(dequeB);
                    if (f0A != null) {
                        f0A.forEach(consumer);
                    } else {
                        this.f29506a = null;
                        return;
                    }
                }
            } else {
                spliterator.forEachRemaining(consumer);
            }
        } else {
            while (tryAdvance(consumer)) {
            }
        }
    }
}
