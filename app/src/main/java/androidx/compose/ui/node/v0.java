package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f9672b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.collection.b[] f9673c = new androidx.compose.runtime.collection.b[16];

    public final boolean isNotEmpty() {
        int i10 = this.f9671a;
        return i10 > 0 && this.f9672b[i10 - 1] >= 0;
    }

    public final Object pop() {
        int i10 = this.f9671a;
        if (i10 <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int i11 = i10 - 1;
        int i12 = this.f9672b[i11];
        androidx.compose.runtime.collection.b bVar = this.f9673c[i11];
        Intrinsics.checkNotNull(bVar);
        if (i12 > 0) {
            this.f9672b[i11] = r3[i11] - 1;
        } else if (i12 == 0) {
            this.f9673c[i11] = null;
            this.f9671a--;
        }
        return bVar.getContent()[i12];
    }

    public final void push(@NotNull androidx.compose.runtime.collection.b bVar) {
        if (bVar.isEmpty()) {
            return;
        }
        int i10 = this.f9671a;
        int[] iArr = this.f9672b;
        if (i10 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f9672b = iArrCopyOf;
            androidx.compose.runtime.collection.b[] bVarArr = this.f9673c;
            Object[] objArrCopyOf = Arrays.copyOf(bVarArr, bVarArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f9673c = (androidx.compose.runtime.collection.b[]) objArrCopyOf;
        }
        this.f9672b[i10] = bVar.getSize() - 1;
        this.f9673c[i10] = bVar;
        this.f9671a++;
    }
}
