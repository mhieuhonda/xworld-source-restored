package yb;

import java.util.NoSuchElementException;
import kotlin.collections.d0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47869d;

    public a(char c10, char c11, int i10) {
        this.f47866a = i10;
        this.f47867b = c11;
        boolean z10 = false;
        if (i10 <= 0 ? Intrinsics.compare((int) c10, (int) c11) >= 0 : Intrinsics.compare((int) c10, (int) c11) <= 0) {
            z10 = true;
        }
        this.f47868c = z10;
        this.f47869d = z10 ? c10 : c11;
    }

    public final int getStep() {
        return this.f47866a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47868c;
    }

    @Override // kotlin.collections.d0
    public char nextChar() {
        int i10 = this.f47869d;
        if (i10 != this.f47867b) {
            this.f47869d = this.f47866a + i10;
        } else {
            if (!this.f47868c) {
                throw new NoSuchElementException();
            }
            this.f47868c = false;
        }
        return (char) i10;
    }
}
