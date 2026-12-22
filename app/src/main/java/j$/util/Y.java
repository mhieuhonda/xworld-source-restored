package j$.util;

import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class Y implements Iterator, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29038a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Spliterator f29040c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public Y(Spliterator spliterator) {
        this.f29040c = spliterator;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f29038a = true;
        this.f29039b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f29038a) {
            this.f29040c.tryAdvance(this);
        }
        return this.f29038a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f29038a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f29038a = false;
        return this.f29039b;
    }
}
