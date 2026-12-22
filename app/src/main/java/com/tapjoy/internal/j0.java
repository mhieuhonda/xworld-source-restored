package com.tapjoy.internal;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public class j0<E> extends i0<E> implements l0<E>, Flushable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0<E> f22804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList<E> f22805b = new LinkedList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList<E> f22806c = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22808e;

    public j0(l0<E> l0Var) {
        this.f22804a = l0Var;
        int size = l0Var.size();
        this.f22807d = size;
        this.f22808e = size == 0;
    }

    @Override // com.tapjoy.internal.l0
    public void b(int i10) {
        if (i10 < 1 || i10 > this.f22807d) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 <= this.f22805b.size()) {
            a.a(this.f22805b, i10);
            this.f22804a.b(i10);
        } else {
            this.f22805b.clear();
            int size = (this.f22806c.size() + i10) - this.f22807d;
            if (size < 0) {
                this.f22804a.b(i10);
            } else {
                this.f22804a.clear();
                this.f22808e = true;
                if (size > 0) {
                    a.a(this.f22806c, size);
                }
            }
        }
        this.f22807d -= i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } finally {
            l0<E> l0Var = this.f22804a;
            if (l0Var instanceof Closeable) {
                ((Closeable) l0Var).close();
            }
        }
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f22806c.isEmpty()) {
            return;
        }
        this.f22804a.addAll(this.f22806c);
        if (this.f22808e) {
            this.f22805b.addAll(this.f22806c);
        }
        this.f22806c.clear();
    }

    @Override // com.tapjoy.internal.l0
    public E get(int i10) {
        if (i10 < 0 || i10 >= this.f22807d) {
            throw new IndexOutOfBoundsException();
        }
        int size = this.f22805b.size();
        if (i10 < size) {
            return this.f22805b.get(i10);
        }
        if (this.f22808e) {
            return this.f22806c.get(i10 - size);
        }
        if (i10 >= this.f22804a.size()) {
            return this.f22806c.get(i10 - this.f22804a.size());
        }
        E e10 = null;
        while (size <= i10) {
            e10 = this.f22804a.get(size);
            this.f22805b.add(e10);
            size++;
        }
        if (this.f22806c.size() + i10 + 1 == this.f22807d) {
            this.f22808e = true;
        }
        return e10;
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        this.f22806c.add(e10);
        this.f22807d++;
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        if (this.f22807d < 1) {
            return null;
        }
        if (!this.f22805b.isEmpty()) {
            return this.f22805b.element();
        }
        if (this.f22808e) {
            return this.f22806c.element();
        }
        E ePeek = this.f22804a.peek();
        this.f22805b.add(ePeek);
        if (this.f22807d == this.f22806c.size() + this.f22805b.size()) {
            this.f22808e = true;
        }
        return ePeek;
    }

    @Override // java.util.Queue
    public E poll() {
        E eRemove;
        if (this.f22807d < 1) {
            return null;
        }
        if (!this.f22805b.isEmpty()) {
            eRemove = this.f22805b.remove();
            this.f22804a.b(1);
        } else if (this.f22808e) {
            eRemove = this.f22806c.remove();
        } else {
            eRemove = this.f22804a.remove();
            if (this.f22807d == this.f22806c.size() + 1) {
                this.f22808e = true;
            }
        }
        this.f22807d--;
        return eRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f22807d;
    }
}
