package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8334a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8335b;

    public final void clear() {
        this.f8335b = 0;
    }

    public final int getSize() {
        return this.f8335b;
    }

    public final int indexOf(int i10) {
        int i11 = this.f8335b;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f8334a[i12] == i10) {
                return i12;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.f8335b == 0;
    }

    public final boolean isNotEmpty() {
        return this.f8335b != 0;
    }

    public final int peek() {
        return this.f8334a[this.f8335b - 1];
    }

    public final int peek2() {
        return this.f8334a[this.f8335b - 2];
    }

    public final int peekOr(int i10) {
        return this.f8335b > 0 ? peek() : i10;
    }

    public final int pop() {
        int[] iArr = this.f8334a;
        int i10 = this.f8335b - 1;
        this.f8335b = i10;
        return iArr[i10];
    }

    public final void push(int i10) {
        int i11 = this.f8335b;
        int[] iArr = this.f8334a;
        if (i11 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f8334a = iArrCopyOf;
        }
        int[] iArr2 = this.f8334a;
        int i12 = this.f8335b;
        this.f8335b = i12 + 1;
        iArr2[i12] = i10;
    }

    public final int peek(int i10) {
        return this.f8334a[i10];
    }
}
