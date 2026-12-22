package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f16680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16681b;

    public t0(@NotNull int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16680a = bufferWithData;
        this.f16681b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(int i10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int[] iArr = this.f16680a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16681b = position$kotlinx_serialization_core + 1;
        iArr[position$kotlinx_serialization_core] = i10;
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        int[] iArr = this.f16680a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, kotlin.ranges.f.coerceAtLeast(i10, iArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f16680a = iArrCopyOf;
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16681b;
    }

    @Override // cd.k2
    @NotNull
    public int[] build$kotlinx_serialization_core() {
        int[] iArrCopyOf = Arrays.copyOf(this.f16680a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }
}
