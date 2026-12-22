package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t2 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f16684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16685b;

    public t2(@NotNull short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16684a = bufferWithData;
        this.f16685b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(short s10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        short[] sArr = this.f16684a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16685b = position$kotlinx_serialization_core + 1;
        sArr[position$kotlinx_serialization_core] = s10;
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        short[] sArr = this.f16684a;
        if (sArr.length < i10) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, kotlin.ranges.f.coerceAtLeast(i10, sArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f16684a = sArrCopyOf;
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16685b;
    }

    @Override // cd.k2
    @NotNull
    public short[] build$kotlinx_serialization_core() {
        short[] sArrCopyOf = Arrays.copyOf(this.f16684a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }
}
