package yb;

import java.util.NoSuchElementException;
import kotlin.collections.w0;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47881d;

    public h(int i10, int i11, int i12) {
        this.f47878a = i12;
        this.f47879b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f47880c = z10;
        this.f47881d = z10 ? i10 : i11;
    }

    public final int getStep() {
        return this.f47878a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47880c;
    }

    @Override // kotlin.collections.w0
    public int nextInt() {
        int i10 = this.f47881d;
        if (i10 != this.f47879b) {
            this.f47881d = this.f47878a + i10;
            return i10;
        }
        if (!this.f47880c) {
            throw new NoSuchElementException();
        }
        this.f47880c = false;
        return i10;
    }
}
