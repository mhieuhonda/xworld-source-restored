package cd;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e3 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f16592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16593b;

    public /* synthetic */ e3(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }

    /* JADX INFO: renamed from: append-7apg3OU$kotlinx_serialization_core, reason: not valid java name */
    public final void m3866append7apg3OU$kotlinx_serialization_core(byte b10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        byte[] bArr = this.f16592a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16593b = position$kotlinx_serialization_core + 1;
        kotlin.o.m4965setVurrAj0(bArr, position$kotlinx_serialization_core, b10);
    }

    @Override // cd.k2
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return kotlin.o.m4953boximpl(m3867buildTcUX1vc$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build-TcUX1vc$kotlinx_serialization_core, reason: not valid java name */
    public byte[] m3867buildTcUX1vc$kotlinx_serialization_core() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f16592a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return kotlin.o.m4955constructorimpl(bArrCopyOf);
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (kotlin.o.m4961getSizeimpl(this.f16592a) < i10) {
            byte[] bArr = this.f16592a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, kotlin.ranges.f.coerceAtLeast(i10, kotlin.o.m4961getSizeimpl(bArr) * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.f16592a = kotlin.o.m4955constructorimpl(bArrCopyOf);
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16593b;
    }

    public e3(byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16592a = bufferWithData;
        this.f16593b = kotlin.o.m4961getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
