package w3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47327b;

    public a(Object obj, Object obj2) {
        this.f47326a = obj;
        this.f47327b = obj2;
    }

    public final boolean getHasNext() {
        return this.f47327b != x3.c.INSTANCE;
    }

    public final boolean getHasPrevious() {
        return this.f47326a != x3.c.INSTANCE;
    }

    public final Object getNext() {
        return this.f47327b;
    }

    public final Object getPrevious() {
        return this.f47326a;
    }

    @NotNull
    public final a withNext(Object obj) {
        return new a(this.f47326a, obj);
    }

    @NotNull
    public final a withPrevious(Object obj) {
        return new a(obj, this.f47327b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        x3.c cVar = x3.c.INSTANCE;
        this(cVar, cVar);
    }

    public a(Object obj) {
        this(obj, x3.c.INSTANCE);
    }
}
