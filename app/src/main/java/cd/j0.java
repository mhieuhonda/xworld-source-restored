package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f16633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16634b;

    public j0(@NotNull float[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16633a = bufferWithData;
        this.f16634b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(float f10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        float[] fArr = this.f16633a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16634b = position$kotlinx_serialization_core + 1;
        fArr[position$kotlinx_serialization_core] = f10;
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        float[] fArr = this.f16633a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, kotlin.ranges.f.coerceAtLeast(i10, fArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.f16633a = fArrCopyOf;
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16634b;
    }

    @Override // cd.k2
    @NotNull
    public float[] build$kotlinx_serialization_core() {
        float[] fArrCopyOf = Arrays.copyOf(this.f16633a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }
}
