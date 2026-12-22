package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j4 implements Comparable {
    public static final int MaxExponent = 15;
    public static final int MinExponent = -14;
    public static final int Size = 16;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f8807n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f8808a;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final short f8795b = m2582constructorimpl((short) 5120);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final short f8796c = m2582constructorimpl((short) -1025);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final short f8797d = m2582constructorimpl((short) 31743);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final short f8798e = m2582constructorimpl((short) 1024);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final short f8799f = m2582constructorimpl((short) 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final short f8800g = m2582constructorimpl((short) 32256);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final short f8801h = m2582constructorimpl((short) -1024);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final short f8802i = m2582constructorimpl(ShortCompanionObject.MIN_VALUE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final short f8803j = m2582constructorimpl((short) 31744);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final short f8804k = m2582constructorimpl((short) 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final short f8805l = m2581constructorimpl(1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final short f8806m = m2581constructorimpl(-1.0f);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final short a(float f10) {
            int i10;
            int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
            int i11 = iFloatToRawIntBits >>> 31;
            int i12 = (iFloatToRawIntBits >>> 23) & 255;
            int i13 = 8388607 & iFloatToRawIntBits;
            int i14 = 31;
            int i15 = 0;
            if (i12 != 255) {
                int i16 = i12 - 112;
                if (i16 >= 31) {
                    i14 = 49;
                } else if (i16 > 0) {
                    i15 = i13 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i10 = (((i16 << 10) | i15) + 1) | (i11 << 15);
                        return (short) i10;
                    }
                    i14 = i16;
                } else if (i16 >= -10) {
                    int i17 = (8388608 | i13) >> (1 - i16);
                    if ((i17 & 4096) != 0) {
                        i17 += 8192;
                    }
                    i14 = 0;
                    i15 = i17 >> 13;
                } else {
                    i14 = 0;
                }
            } else if (i13 != 0) {
                i15 = 512;
            }
            i10 = (i11 << 15) | (i14 << 10) | i15;
            return (short) i10;
        }

        public final int b(short s10) {
            return (s10 & ShortCompanionObject.MIN_VALUE) != 0 ? 32768 - (s10 & kotlin.u.MAX_VALUE) : s10 & kotlin.u.MAX_VALUE;
        }

        /* JADX INFO: renamed from: getEpsilon-slo4al4, reason: not valid java name */
        public final short m2609getEpsilonslo4al4() {
            return j4.f8795b;
        }

        /* JADX INFO: renamed from: getLowestValue-slo4al4, reason: not valid java name */
        public final short m2610getLowestValueslo4al4() {
            return j4.f8796c;
        }

        /* JADX INFO: renamed from: getMaxValue-slo4al4, reason: not valid java name */
        public final short m2611getMaxValueslo4al4() {
            return j4.f8797d;
        }

        /* JADX INFO: renamed from: getMinNormal-slo4al4, reason: not valid java name */
        public final short m2612getMinNormalslo4al4() {
            return j4.f8798e;
        }

        /* JADX INFO: renamed from: getMinValue-slo4al4, reason: not valid java name */
        public final short m2613getMinValueslo4al4() {
            return j4.f8799f;
        }

        /* JADX INFO: renamed from: getNaN-slo4al4, reason: not valid java name */
        public final short m2614getNaNslo4al4() {
            return j4.f8800g;
        }

        /* JADX INFO: renamed from: getNegativeInfinity-slo4al4, reason: not valid java name */
        public final short m2615getNegativeInfinityslo4al4() {
            return j4.f8801h;
        }

        /* JADX INFO: renamed from: getNegativeZero-slo4al4, reason: not valid java name */
        public final short m2616getNegativeZeroslo4al4() {
            return j4.f8802i;
        }

        /* JADX INFO: renamed from: getPositiveInfinity-slo4al4, reason: not valid java name */
        public final short m2617getPositiveInfinityslo4al4() {
            return j4.f8803j;
        }

        /* JADX INFO: renamed from: getPositiveZero-slo4al4, reason: not valid java name */
        public final short m2618getPositiveZeroslo4al4() {
            return j4.f8804k;
        }

        public a() {
        }
    }

    static {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        f8807n = Float.intBitsToFloat(1056964608);
    }

    public /* synthetic */ j4(short s10) {
        this.f8808a = s10;
    }

    /* JADX INFO: renamed from: absoluteValue-slo4al4, reason: not valid java name */
    public static final short m2576absoluteValueslo4al4(short s10) {
        return m2582constructorimpl((short) (s10 & ShortCompanionObject.MAX_VALUE));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ j4 m2577boximpl(short s10) {
        return new j4(s10);
    }

    /* JADX INFO: renamed from: ceil-slo4al4, reason: not valid java name */
    public static final short m2578ceilslo4al4(short s10) {
        int i10 = 65535 & s10;
        int i11 = s10 & ShortCompanionObject.MAX_VALUE;
        if (i11 < 15360) {
            i10 = ((-((~(i10 >> 15)) & (i11 == 0 ? 0 : 1))) & 15360) | (s10 & ShortCompanionObject.MIN_VALUE);
        } else if (i11 < 25600) {
            int i12 = (1 << (25 - (i11 >> 10))) - 1;
            i10 = (i10 + (((i10 >> 15) - 1) & i12)) & (~i12);
        }
        return m2582constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m2582constructorimpl(short s10) {
        return s10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2583equalsimpl(short s10, Object obj) {
        return (obj instanceof j4) && s10 == ((j4) obj).m2608unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2584equalsimpl0(short s10, short s11) {
        return s10 == s11;
    }

    /* JADX INFO: renamed from: floor-slo4al4, reason: not valid java name */
    public static final short m2585floorslo4al4(short s10) {
        int i10 = s10 & kotlin.u.MAX_VALUE;
        int i11 = s10 & ShortCompanionObject.MAX_VALUE;
        if (i11 < 15360) {
            i10 = (s10 & ShortCompanionObject.MIN_VALUE) | ((i10 <= 32768 ? 0 : 65535) & 15360);
        } else if (i11 < 25600) {
            int i12 = (1 << (25 - (i11 >> 10))) - 1;
            i10 = (i10 + ((-(i10 >> 15)) & i12)) & (~i12);
        }
        return m2582constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: getExponent-impl, reason: not valid java name */
    public static final int m2586getExponentimpl(short s10) {
        return ((s10 >>> 10) & 31) - 15;
    }

    /* JADX INFO: renamed from: getSign-slo4al4, reason: not valid java name */
    public static final short m2587getSignslo4al4(short s10) {
        return m2592isNaNimpl(s10) ? f8800g : m2579compareTo41bOqos(s10, f8802i) < 0 ? f8806m : m2579compareTo41bOqos(s10, f8804k) > 0 ? f8805l : s10;
    }

    /* JADX INFO: renamed from: getSignificand-impl, reason: not valid java name */
    public static final int m2588getSignificandimpl(short s10) {
        return s10 & 1023;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2589hashCodeimpl(short s10) {
        return s10;
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m2590isFiniteimpl(short s10) {
        return (s10 & ShortCompanionObject.MAX_VALUE) != 31744;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m2591isInfiniteimpl(short s10) {
        return (s10 & ShortCompanionObject.MAX_VALUE) == 31744;
    }

    /* JADX INFO: renamed from: isNaN-impl, reason: not valid java name */
    public static final boolean m2592isNaNimpl(short s10) {
        return (s10 & ShortCompanionObject.MAX_VALUE) > 31744;
    }

    /* JADX INFO: renamed from: isNormalized-impl, reason: not valid java name */
    public static final boolean m2593isNormalizedimpl(short s10) {
        int i10 = s10 & 31744;
        return (i10 == 0 || i10 == 31744) ? false : true;
    }

    /* JADX INFO: renamed from: round-slo4al4, reason: not valid java name */
    public static final short m2594roundslo4al4(short s10) {
        int i10 = s10 & kotlin.u.MAX_VALUE;
        int i11 = s10 & ShortCompanionObject.MAX_VALUE;
        if (i11 < 15360) {
            i10 = (s10 & ShortCompanionObject.MIN_VALUE) | ((i11 < 14336 ? 0 : 65535) & 15360);
        } else if (i11 < 25600) {
            int i12 = i11 >> 10;
            i10 = (i10 + (1 << (24 - i12))) & (~((1 << (25 - i12)) - 1));
        }
        return m2582constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: toBits-impl, reason: not valid java name */
    public static final int m2595toBitsimpl(short s10) {
        return m2592isNaNimpl(s10) ? f8800g : s10 & kotlin.u.MAX_VALUE;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    public static final byte m2596toByteimpl(short s10) {
        return (byte) m2598toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m2597toDoubleimpl(short s10) {
        return m2598toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    public static final float m2598toFloatimpl(short s10) {
        int i10;
        int i11;
        int i12;
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= androidx.core.view.accessibility.b.TYPE_WINDOWS_CHANGED;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - f8807n;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        int i18 = (i12 << 23) | (i13 << 16) | i11;
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat(i18);
    }

    @NotNull
    /* JADX INFO: renamed from: toHexString-impl, reason: not valid java name */
    public static final String m2599toHexStringimpl(short s10) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 65535 & s10;
        int i11 = i10 >>> 15;
        int i12 = (i10 >>> 10) & 31;
        int i13 = s10 & 1023;
        if (i12 != 31) {
            if (i11 == 1) {
                sb2.append('-');
            }
            if (i12 != 0) {
                sb2.append("0x1.");
                String string = Integer.toString(i13, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                sb2.append(new Regex("0{2,}$").replaceFirst(string, ""));
                sb2.append('p');
                sb2.append(String.valueOf(i12 - 15));
            } else if (i13 == 0) {
                sb2.append("0x0.0p0");
            } else {
                sb2.append("0x0.");
                String string2 = Integer.toString(i13, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string2, "toString(this, checkRadix(radix))");
                sb2.append(new Regex("0{2,}$").replaceFirst(string2, ""));
                sb2.append("p-14");
            }
        } else if (i13 == 0) {
            if (i11 != 0) {
                sb2.append('-');
            }
            sb2.append("Infinity");
        } else {
            sb2.append("NaN");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m2600toIntimpl(short s10) {
        return (int) m2598toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m2601toLongimpl(short s10) {
        return (long) m2598toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toRawBits-impl, reason: not valid java name */
    public static final int m2602toRawBitsimpl(short s10) {
        return s10 & kotlin.u.MAX_VALUE;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    public static final short m2603toShortimpl(short s10) {
        return (short) m2598toFloatimpl(s10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2604toStringimpl(short s10) {
        return String.valueOf(m2598toFloatimpl(s10));
    }

    /* JADX INFO: renamed from: trunc-slo4al4, reason: not valid java name */
    public static final short m2605truncslo4al4(short s10) {
        int i10 = 65535 & s10;
        int i11 = s10 & ShortCompanionObject.MAX_VALUE;
        if (i11 < 15360) {
            i10 = Short.MIN_VALUE & s10;
        } else if (i11 < 25600) {
            i10 &= ~((1 << (25 - (i11 >> 10))) - 1);
        }
        return m2582constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: withSign-qCeQghg, reason: not valid java name */
    public static final short m2606withSignqCeQghg(short s10, short s11) {
        return m2582constructorimpl((short) ((s10 & ShortCompanionObject.MAX_VALUE) | (s11 & ShortCompanionObject.MIN_VALUE)));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m2607compareTo41bOqos(((j4) obj).m2608unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-41bOqos, reason: not valid java name */
    public int m2607compareTo41bOqos(short s10) {
        return m2579compareTo41bOqos(this.f8808a, s10);
    }

    public boolean equals(Object obj) {
        return m2583equalsimpl(this.f8808a, obj);
    }

    public final short getHalfValue() {
        return this.f8808a;
    }

    public int hashCode() {
        return m2589hashCodeimpl(this.f8808a);
    }

    @NotNull
    public String toString() {
        return m2604toStringimpl(this.f8808a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m2608unboximpl() {
        return this.f8808a;
    }

    /* JADX INFO: renamed from: compareTo-41bOqos, reason: not valid java name */
    public static int m2579compareTo41bOqos(short s10, short s11) {
        if (m2592isNaNimpl(s10)) {
            return !m2592isNaNimpl(s11) ? 1 : 0;
        }
        if (m2592isNaNimpl(s11)) {
            return -1;
        }
        a aVar = Companion;
        return Intrinsics.compare(aVar.b(s10), aVar.b(s11));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m2581constructorimpl(float f10) {
        return m2582constructorimpl(Companion.a(f10));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m2580constructorimpl(double d10) {
        return m2581constructorimpl((float) d10);
    }
}
