package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f16631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16632b;

    public j(@NotNull byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16631a = bufferWithData;
        this.f16632b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(byte b10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        byte[] bArr = this.f16631a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16632b = position$kotlinx_serialization_core + 1;
        bArr[position$kotlinx_serialization_core] = b10;
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        byte[] bArr = this.f16631a;
        if (bArr.length < i10) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, kotlin.ranges.f.coerceAtLeast(i10, bArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.f16631a = bArrCopyOf;
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16632b;
    }

    @Override // cd.k2
    @NotNull
    public byte[] build$kotlinx_serialization_core() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f16631a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
