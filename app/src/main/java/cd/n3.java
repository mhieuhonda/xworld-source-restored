package cd;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n3 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f16651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16652b;

    public /* synthetic */ n3(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    /* JADX INFO: renamed from: append-xj2QHRw$kotlinx_serialization_core, reason: not valid java name */
    public final void m3890appendxj2QHRw$kotlinx_serialization_core(short s10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        short[] sArr = this.f16651a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16652b = position$kotlinx_serialization_core + 1;
        kotlin.v.m5185set01HTLdE(sArr, position$kotlinx_serialization_core, s10);
    }

    @Override // cd.k2
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return kotlin.v.m5173boximpl(m3891buildamswpOA$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build-amswpOA$kotlinx_serialization_core, reason: not valid java name */
    public short[] m3891buildamswpOA$kotlinx_serialization_core() {
        short[] sArrCopyOf = Arrays.copyOf(this.f16651a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return kotlin.v.m5175constructorimpl(sArrCopyOf);
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (kotlin.v.m5181getSizeimpl(this.f16651a) < i10) {
            short[] sArr = this.f16651a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, kotlin.ranges.f.coerceAtLeast(i10, kotlin.v.m5181getSizeimpl(sArr) * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f16651a = kotlin.v.m5175constructorimpl(sArrCopyOf);
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16652b;
    }

    public n3(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16651a = bufferWithData;
        this.f16652b = kotlin.v.m5181getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
