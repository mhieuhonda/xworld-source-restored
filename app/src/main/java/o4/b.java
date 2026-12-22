package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int Infinity = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34024a;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f34021b = {18, 20, 17, 15};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f34022c = {65535, 262143, 32767, 8191};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34023d = {32767, 8191, 65535, 262143};

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int i10) {
            if (i10 < 8191) {
                return 13;
            }
            if (i10 < 32767) {
                return 15;
            }
            if (i10 < 65535) {
                return 16;
            }
            if (i10 < 262143) {
                return 18;
            }
            throw new IllegalArgumentException("Can't represent a size of " + i10 + " in Constraints");
        }

        /* JADX INFO: renamed from: createConstraints-Zbe2FdA$ui_unit_release, reason: not valid java name */
        public final long m5589createConstraintsZbe2FdA$ui_unit_release(int i10, int i11, int i12, int i13) {
            long j10;
            int i14 = i13 == Integer.MAX_VALUE ? i12 : i13;
            int iA = a(i14);
            int i15 = i11 == Integer.MAX_VALUE ? i10 : i11;
            int iA2 = a(i15);
            if (iA + iA2 > 31) {
                throw new IllegalArgumentException("Can't represent a width of " + i15 + " and height of " + i14 + " in Constraints");
            }
            if (iA2 == 13) {
                j10 = 3;
            } else if (iA2 == 18) {
                j10 = 1;
            } else if (iA2 == 15) {
                j10 = 2;
            } else {
                if (iA2 != 16) {
                    throw new IllegalStateException("Should only have the provided constants.");
                }
                j10 = 0;
            }
            int i16 = i11 == Integer.MAX_VALUE ? 0 : i11 + 1;
            int i17 = i13 != Integer.MAX_VALUE ? i13 + 1 : 0;
            int i18 = b.f34021b[(int) j10];
            return b.m5572constructorimpl((((long) i16) << 33) | j10 | (((long) i10) << 2) | (((long) i12) << i18) | (((long) i17) << (i18 + 31)));
        }

        /* JADX INFO: renamed from: fixed-JhjzzOo, reason: not valid java name */
        public final long m5590fixedJhjzzOo(int i10, int i11) {
            if (i10 >= 0 && i11 >= 0) {
                return m5589createConstraintsZbe2FdA$ui_unit_release(i10, i10, i11, i11);
            }
            throw new IllegalArgumentException(("width(" + i10 + ") and height(" + i11 + ") must be >= 0").toString());
        }

        /* JADX INFO: renamed from: fixedHeight-OenEA2s, reason: not valid java name */
        public final long m5591fixedHeightOenEA2s(int i10) {
            if (i10 >= 0) {
                return m5589createConstraintsZbe2FdA$ui_unit_release(0, Integer.MAX_VALUE, i10, i10);
            }
            throw new IllegalArgumentException(("height(" + i10 + ") must be >= 0").toString());
        }

        /* JADX INFO: renamed from: fixedWidth-OenEA2s, reason: not valid java name */
        public final long m5592fixedWidthOenEA2s(int i10) {
            if (i10 >= 0) {
                return m5589createConstraintsZbe2FdA$ui_unit_release(i10, i10, 0, Integer.MAX_VALUE);
            }
            throw new IllegalArgumentException(("width(" + i10 + ") must be >= 0").toString());
        }

        public a() {
        }
    }

    public /* synthetic */ b(long j10) {
        this.f34024a = j10;
    }

    public static final int a(long j10) {
        return (int) (j10 & 3);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b m5571boximpl(long j10) {
        return new b(j10);
    }

    /* JADX INFO: renamed from: copy-Zbe2FdA, reason: not valid java name */
    public static final long m5573copyZbe2FdA(long j10, int i10, int i11, int i12, int i13) {
        if (i12 < 0 || i10 < 0) {
            throw new IllegalArgumentException(("minHeight(" + i12 + ") and minWidth(" + i10 + ") must be >= 0").toString());
        }
        if (i11 < i10 && i11 != Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("maxWidth(" + i11 + ") must be >= minWidth(" + i10 + ')').toString());
        }
        if (i13 >= i12 || i13 == Integer.MAX_VALUE) {
            return Companion.m5589createConstraintsZbe2FdA$ui_unit_release(i10, i11, i12, i13);
        }
        throw new IllegalArgumentException(("maxHeight(" + i13 + ") must be >= minHeight(" + i12 + ')').toString());
    }

    /* JADX INFO: renamed from: copy-Zbe2FdA$default, reason: not valid java name */
    public static /* synthetic */ long m5574copyZbe2FdA$default(long j10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = m5584getMinWidthimpl(j10);
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            i11 = m5582getMaxWidthimpl(j10);
        }
        int i16 = i11;
        if ((i14 & 4) != 0) {
            i12 = m5583getMinHeightimpl(j10);
        }
        int i17 = i12;
        if ((i14 & 8) != 0) {
            i13 = m5581getMaxHeightimpl(j10);
        }
        return m5573copyZbe2FdA(j10, i15, i16, i17, i13);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5575equalsimpl(long j10, Object obj) {
        return (obj instanceof b) && j10 == ((b) obj).m5588unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5576equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getHasBoundedHeight-impl, reason: not valid java name */
    public static final boolean m5577getHasBoundedHeightimpl(long j10) {
        int iA = a(j10);
        return (((int) (j10 >> (f34021b[iA] + 31))) & f34023d[iA]) != 0;
    }

    /* JADX INFO: renamed from: getHasBoundedWidth-impl, reason: not valid java name */
    public static final boolean m5578getHasBoundedWidthimpl(long j10) {
        return (((int) (j10 >> 33)) & f34022c[a(j10)]) != 0;
    }

    /* JADX INFO: renamed from: getHasFixedHeight-impl, reason: not valid java name */
    public static final boolean m5579getHasFixedHeightimpl(long j10) {
        return m5581getMaxHeightimpl(j10) == m5583getMinHeightimpl(j10);
    }

    /* JADX INFO: renamed from: getHasFixedWidth-impl, reason: not valid java name */
    public static final boolean m5580getHasFixedWidthimpl(long j10) {
        return m5582getMaxWidthimpl(j10) == m5584getMinWidthimpl(j10);
    }

    /* JADX INFO: renamed from: getMaxHeight-impl, reason: not valid java name */
    public static final int m5581getMaxHeightimpl(long j10) {
        int iA = a(j10);
        int i10 = ((int) (j10 >> (f34021b[iA] + 31))) & f34023d[iA];
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    /* JADX INFO: renamed from: getMaxWidth-impl, reason: not valid java name */
    public static final int m5582getMaxWidthimpl(long j10) {
        int i10 = ((int) (j10 >> 33)) & f34022c[a(j10)];
        if (i10 == 0) {
            return Integer.MAX_VALUE;
        }
        return i10 - 1;
    }

    /* JADX INFO: renamed from: getMinHeight-impl, reason: not valid java name */
    public static final int m5583getMinHeightimpl(long j10) {
        int iA = a(j10);
        return ((int) (j10 >> f34021b[iA])) & f34023d[iA];
    }

    /* JADX INFO: renamed from: getMinWidth-impl, reason: not valid java name */
    public static final int m5584getMinWidthimpl(long j10) {
        return ((int) (j10 >> 2)) & f34022c[a(j10)];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5585hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: isZero-impl, reason: not valid java name */
    public static final boolean m5586isZeroimpl(long j10) {
        return m5582getMaxWidthimpl(j10) == 0 || m5581getMaxHeightimpl(j10) == 0;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5587toStringimpl(long j10) {
        int iM5582getMaxWidthimpl = m5582getMaxWidthimpl(j10);
        String strValueOf = iM5582getMaxWidthimpl == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM5582getMaxWidthimpl);
        int iM5581getMaxHeightimpl = m5581getMaxHeightimpl(j10);
        return "Constraints(minWidth = " + m5584getMinWidthimpl(j10) + ", maxWidth = " + strValueOf + ", minHeight = " + m5583getMinHeightimpl(j10) + ", maxHeight = " + (iM5581getMaxHeightimpl != Integer.MAX_VALUE ? String.valueOf(iM5581getMaxHeightimpl) : "Infinity") + ')';
    }

    public boolean equals(Object obj) {
        return m5575equalsimpl(this.f34024a, obj);
    }

    public int hashCode() {
        return m5585hashCodeimpl(this.f34024a);
    }

    @NotNull
    public String toString() {
        return m5587toStringimpl(this.f34024a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5588unboximpl() {
        return this.f34024a;
    }

    public static /* synthetic */ void getHasFixedHeight$annotations() {
    }

    public static /* synthetic */ void getHasFixedWidth$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    public static /* synthetic */ void isZero$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5572constructorimpl(long j10) {
        return j10;
    }
}
