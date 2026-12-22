package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f9660a;

    public /* synthetic */ r1(int[] iArr) {
        this.f9660a = iArr;
    }

    public static final boolean a(int[] iArr) {
        return m3154getEndYimpl(iArr) - m3157getStartYimpl(iArr) != m3153getEndXimpl(iArr) - m3156getStartXimpl(iArr);
    }

    /* JADX INFO: renamed from: addDiagonalToStack-impl, reason: not valid java name */
    public static final void m3147addDiagonalToStackimpl(int[] iArr, @NotNull t tVar) {
        if (!a(iArr)) {
            tVar.pushDiagonal(m3156getStartXimpl(iArr), m3157getStartYimpl(iArr), m3153getEndXimpl(iArr) - m3156getStartXimpl(iArr));
            return;
        }
        if (m3155getReverseimpl(iArr)) {
            tVar.pushDiagonal(m3156getStartXimpl(iArr), m3157getStartYimpl(iArr), m3152getDiagonalSizeimpl(iArr));
        } else if (b(iArr)) {
            tVar.pushDiagonal(m3156getStartXimpl(iArr), m3157getStartYimpl(iArr) + 1, m3152getDiagonalSizeimpl(iArr));
        } else {
            tVar.pushDiagonal(m3156getStartXimpl(iArr) + 1, m3157getStartYimpl(iArr), m3152getDiagonalSizeimpl(iArr));
        }
    }

    public static final boolean b(int[] iArr) {
        return m3154getEndYimpl(iArr) - m3157getStartYimpl(iArr) > m3153getEndXimpl(iArr) - m3156getStartXimpl(iArr);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ r1 m3148boximpl(int[] iArr) {
        return new r1(iArr);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int[] m3149constructorimpl(@NotNull int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3150equalsimpl(int[] iArr, Object obj) {
        return (obj instanceof r1) && Intrinsics.areEqual(iArr, ((r1) obj).m3160unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3151equalsimpl0(int[] iArr, int[] iArr2) {
        return Intrinsics.areEqual(iArr, iArr2);
    }

    /* JADX INFO: renamed from: getDiagonalSize-impl, reason: not valid java name */
    public static final int m3152getDiagonalSizeimpl(int[] iArr) {
        return Math.min(m3153getEndXimpl(iArr) - m3156getStartXimpl(iArr), m3154getEndYimpl(iArr) - m3157getStartYimpl(iArr));
    }

    /* JADX INFO: renamed from: getEndX-impl, reason: not valid java name */
    public static final int m3153getEndXimpl(int[] iArr) {
        return iArr[2];
    }

    /* JADX INFO: renamed from: getEndY-impl, reason: not valid java name */
    public static final int m3154getEndYimpl(int[] iArr) {
        return iArr[3];
    }

    /* JADX INFO: renamed from: getReverse-impl, reason: not valid java name */
    public static final boolean m3155getReverseimpl(int[] iArr) {
        return iArr[4] != 0;
    }

    /* JADX INFO: renamed from: getStartX-impl, reason: not valid java name */
    public static final int m3156getStartXimpl(int[] iArr) {
        return iArr[0];
    }

    /* JADX INFO: renamed from: getStartY-impl, reason: not valid java name */
    public static final int m3157getStartYimpl(int[] iArr) {
        return iArr[1];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3158hashCodeimpl(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3159toStringimpl(int[] iArr) {
        return "Snake(" + m3156getStartXimpl(iArr) + kotlinx.serialization.json.internal.b.COMMA + m3157getStartYimpl(iArr) + kotlinx.serialization.json.internal.b.COMMA + m3153getEndXimpl(iArr) + kotlinx.serialization.json.internal.b.COMMA + m3154getEndYimpl(iArr) + kotlinx.serialization.json.internal.b.COMMA + m3155getReverseimpl(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m3150equalsimpl(this.f9660a, obj);
    }

    @NotNull
    public final int[] getData() {
        return this.f9660a;
    }

    public int hashCode() {
        return m3158hashCodeimpl(this.f9660a);
    }

    @NotNull
    public String toString() {
        return m3159toStringimpl(this.f9660a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int[] m3160unboximpl() {
        return this.f9660a;
    }
}
