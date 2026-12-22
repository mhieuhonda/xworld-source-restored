package cd;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h3 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f16622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16623b;

    public /* synthetic */ h3(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    /* JADX INFO: renamed from: append-WZ4Q5Ns$kotlinx_serialization_core, reason: not valid java name */
    public final void m3874appendWZ4Q5Ns$kotlinx_serialization_core(int i10) {
        k2.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int[] iArr = this.f16622a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f16623b = position$kotlinx_serialization_core + 1;
        kotlin.q.m4990setVXSXFK8(iArr, position$kotlinx_serialization_core, i10);
    }

    @Override // cd.k2
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return kotlin.q.m4978boximpl(m3875buildhP7Qyg$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build--hP7Qyg$kotlinx_serialization_core, reason: not valid java name */
    public int[] m3875buildhP7Qyg$kotlinx_serialization_core() {
        int[] iArrCopyOf = Arrays.copyOf(this.f16622a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return kotlin.q.m4980constructorimpl(iArrCopyOf);
    }

    @Override // cd.k2
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (kotlin.q.m4986getSizeimpl(this.f16622a) < i10) {
            int[] iArr = this.f16622a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, kotlin.ranges.f.coerceAtLeast(i10, kotlin.q.m4986getSizeimpl(iArr) * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f16622a = kotlin.q.m4980constructorimpl(iArrCopyOf);
        }
    }

    @Override // cd.k2
    public int getPosition$kotlinx_serialization_core() {
        return this.f16623b;
    }

    public h3(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f16622a = bufferWithData;
        this.f16623b = kotlin.q.m4986getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
