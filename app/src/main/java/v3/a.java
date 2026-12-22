package v3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f47003c;

    public a(Object obj, Object obj2, Object obj3) {
        this.f47001a = obj;
        this.f47002b = obj2;
        this.f47003c = obj3;
    }

    public final boolean getHasNext() {
        return this.f47003c != x3.c.INSTANCE;
    }

    public final boolean getHasPrevious() {
        return this.f47002b != x3.c.INSTANCE;
    }

    public final Object getNext() {
        return this.f47003c;
    }

    public final Object getPrevious() {
        return this.f47002b;
    }

    public final Object getValue() {
        return this.f47001a;
    }

    @NotNull
    public final a withNext(Object obj) {
        return new a(this.f47001a, this.f47002b, obj);
    }

    @NotNull
    public final a withPrevious(Object obj) {
        return new a(this.f47001a, obj, this.f47003c);
    }

    @NotNull
    public final a withValue(Object obj) {
        return new a(obj, this.f47002b, this.f47003c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Object obj) {
        x3.c cVar = x3.c.INSTANCE;
        this(obj, cVar, cVar);
    }

    public a(Object obj, Object obj2) {
        this(obj, obj2, x3.c.INSTANCE);
    }
}
