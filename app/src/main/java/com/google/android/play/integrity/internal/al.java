package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class al extends au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18721b;

    public al(int i10, int i11) {
        aj.b(i11, i10, FirebaseAnalytics.Param.INDEX);
        this.f18720a = i10;
        this.f18721b = i11;
    }

    public abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f18721b < this.f18720a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18721b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18721b;
        this.f18721b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18721b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18721b - 1;
        this.f18721b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18721b - 1;
    }
}
