package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f9607a;

    public /* synthetic */ c(int[] iArr) {
        this.f9607a = iArr;
    }

    public static final int a(int[] iArr) {
        return iArr.length / 2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c m3094boximpl(int[] iArr) {
        return new c(iArr);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int[] m3095constructorimpl(@NotNull int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3096equalsimpl(int[] iArr, Object obj) {
        return (obj instanceof c) && Intrinsics.areEqual(iArr, ((c) obj).m3102unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3097equalsimpl0(int[] iArr, int[] iArr2) {
        return Intrinsics.areEqual(iArr, iArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final int m3098getimpl(int[] iArr, int i10) {
        return iArr[i10 + a(iArr)];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3099hashCodeimpl(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m3100setimpl(int[] iArr, int i10, int i11) {
        iArr[i10 + a(iArr)] = i11;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3101toStringimpl(int[] iArr) {
        return "CenteredArray(data=" + Arrays.toString(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m3096equalsimpl(this.f9607a, obj);
    }

    public int hashCode() {
        return m3099hashCodeimpl(this.f9607a);
    }

    public String toString() {
        return m3101toStringimpl(this.f9607a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int[] m3102unboximpl() {
        return this.f9607a;
    }
}
