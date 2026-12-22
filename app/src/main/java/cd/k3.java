package cd;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k3 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f16642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16643b;

    public /* synthetic */ k3(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    /* JADX INFO: renamed from: append-VKZWuLQ$kotlinx_serialization_core, reason: not valid java name */
    public final void m3882appendVKZWuLQ$kotlinx_serialization_core(long j10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        long[] jArr = this.f16642a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16643b = position$kotlinx_serialization_core + 1;
        kotlin.s.m5030setk8EXiF4(jArr, position$kotlinx_serialization_core, j10);
    }

    @Override // cd.k2
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return kotlin.s.m5018boximpl(m3883buildY2RjT0g$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build-Y2RjT0g$kotlinx_serialization_core, reason: not valid java name */
    public long[] m3883buildY2RjT0g$kotlinx_serialization_core() {
        long[] jArrCopyOf = Arrays.copyOf(this.f16642a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return kotlin.s.m5020constructorimpl(jArrCopyOf);
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (kotlin.s.m5026getSizeimpl(this.f16642a) < i10) {
            long[] jArr = this.f16642a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, kotlin.ranges.f.coerceAtLeast(i10, kotlin.s.m5026getSizeimpl(jArr) * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f16642a = kotlin.s.m5020constructorimpl(jArrCopyOf);
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16643b;
    }

    public k3(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16642a = bufferWithData;
        this.f16643b = kotlin.s.m5026getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
