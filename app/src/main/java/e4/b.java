package e4;

import androidx.compose.ui.input.pointer.y;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f24321b = new long[2];

    public final boolean add(long j10) {
        if (contains(j10)) {
            return false;
        }
        set(this.f24320a, j10);
        return true;
    }

    /* JADX INFO: renamed from: add-0FcD4WY, reason: not valid java name */
    public final boolean m4828add0FcD4WY(long j10) {
        return add(j10);
    }

    public final void clear() {
        this.f24320a = 0;
    }

    public final boolean contains(long j10) {
        int i10 = this.f24320a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f24321b[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: contains-0FcD4WY, reason: not valid java name */
    public final boolean m4829contains0FcD4WY(long j10) {
        return contains(j10);
    }

    /* JADX INFO: renamed from: get-_I2yYro, reason: not valid java name */
    public final long m4830get_I2yYro(int i10) {
        return y.m2942constructorimpl(this.f24321b[i10]);
    }

    public final int getLastIndex() {
        return getSize() - 1;
    }

    public final int getSize() {
        return this.f24320a;
    }

    public final boolean isEmpty() {
        return this.f24320a == 0;
    }

    public final boolean remove(long j10) {
        int i10 = this.f24320a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (j10 == m4830get_I2yYro(i11)) {
                removeAt(i11);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: remove-0FcD4WY, reason: not valid java name */
    public final boolean m4831remove0FcD4WY(long j10) {
        return remove(j10);
    }

    public final boolean removeAt(int i10) {
        int i11 = this.f24320a;
        if (i10 >= i11) {
            return false;
        }
        int i12 = i11 - 1;
        while (i10 < i12) {
            long[] jArr = this.f24321b;
            int i13 = i10 + 1;
            jArr[i10] = jArr[i13];
            i10 = i13;
        }
        this.f24320a--;
        return true;
    }

    public final void set(int i10, long j10) {
        long[] jArr = this.f24321b;
        if (i10 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10 + 1, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.f24321b = jArrCopyOf;
        }
        this.f24321b[i10] = j10;
        if (i10 >= this.f24320a) {
            this.f24320a = i10 + 1;
        }
    }

    /* JADX INFO: renamed from: set-DmW0f2w, reason: not valid java name */
    public final void m4832setDmW0f2w(int i10, long j10) {
        set(i10, j10);
    }
}
