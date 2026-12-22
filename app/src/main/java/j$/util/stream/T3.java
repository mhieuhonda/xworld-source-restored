package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class T3 extends N3 implements Consumer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1247c3 f29387c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f29326a;
        if (i10 == 0) {
            this.f29386b = obj;
            this.f29326a = i10 + 1;
        } else {
            if (i10 > 0) {
                if (this.f29387c == null) {
                    C1247c3 c1247c3 = new C1247c3();
                    this.f29387c = c1247c3;
                    c1247c3.accept(this.f29386b);
                    this.f29326a++;
                }
                this.f29387c.accept(obj);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        if (this.f29326a != -2) {
            return false;
        }
        consumer.accept(this.f29386b);
        this.f29326a = -1;
        return true;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        if (this.f29326a == -2) {
            consumer.accept(this.f29386b);
            this.f29326a = -1;
        }
    }
}
