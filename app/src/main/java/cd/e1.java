package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f16589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16590b;

    public e1(@NotNull long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16589a = bufferWithData;
        this.f16590b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(long j10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        long[] jArr = this.f16589a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16590b = position$kotlinx_serialization_core + 1;
        jArr[position$kotlinx_serialization_core] = j10;
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        long[] jArr = this.f16589a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, kotlin.ranges.f.coerceAtLeast(i10, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f16589a = jArrCopyOf;
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16590b;
    }

    @Override // cd.k2
    @NotNull
    public long[] build$kotlinx_serialization_core() {
        long[] jArrCopyOf = Arrays.copyOf(this.f16589a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }
}
