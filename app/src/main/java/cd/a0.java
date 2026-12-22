package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f16566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16567b;

    public a0(@NotNull double[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16566a = bufferWithData;
        this.f16567b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(double d10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        double[] dArr = this.f16566a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16567b = position$kotlinx_serialization_core + 1;
        dArr[position$kotlinx_serialization_core] = d10;
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        double[] dArr = this.f16566a;
        if (dArr.length < i10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, kotlin.ranges.f.coerceAtLeast(i10, dArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
            this.f16566a = dArrCopyOf;
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16567b;
    }

    @Override // cd.k2
    @NotNull
    public double[] build$kotlinx_serialization_core() {
        double[] dArrCopyOf = Arrays.copyOf(this.f16566a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }
}
