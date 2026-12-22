package kotlin.time;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.face.ModuleDescriptor;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.r;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q {
    public static final int NANOS_PER_SECOND = 1000000000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f32590a = {1, 10, 100, 1000, ModuleDescriptor.MODULE_VERSION, AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength, g.NANOS_IN_MILLIS, f3.b.DEFAULT_VIDEO_BITRATE_FHD, 100000000, 1000000000};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f32591b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f32592c = {3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f32593d = {1, 2, 4, 5, 7, 8};

    public static final String g(Instant instant) throws IOException {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        w wVarFromInstant = w.Companion.fromInstant(instant);
        int year = wVarFromInstant.getYear();
        int i10 = 0;
        if (Math.abs(year) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (year >= 0) {
                sb3.append(year + ModuleDescriptor.MODULE_VERSION);
                Intrinsics.checkNotNullExpressionValue(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(year - ModuleDescriptor.MODULE_VERSION);
                Intrinsics.checkNotNullExpressionValue(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (year >= 10000) {
                sb2.append('+');
            }
            sb2.append(year);
        }
        sb2.append('-');
        h(sb2, sb2, wVarFromInstant.getMonth());
        sb2.append('-');
        h(sb2, sb2, wVarFromInstant.getDay());
        sb2.append('T');
        h(sb2, sb2, wVarFromInstant.getHour());
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        h(sb2, sb2, wVarFromInstant.getMinute());
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        h(sb2, sb2, wVarFromInstant.getSecond());
        if (wVarFromInstant.getNanosecond() != 0) {
            sb2.append(he.e.EXTENSION_SEPARATOR);
            while (true) {
                int nanosecond = wVarFromInstant.getNanosecond();
                iArr = f32590a;
                int i11 = i10 + 1;
                if (nanosecond % iArr[i11] != 0) {
                    break;
                }
                i10 = i11;
            }
            int i12 = i10 - (i10 % 3);
            String strValueOf = String.valueOf((wVarFromInstant.getNanosecond() / iArr[i12]) + iArr[9 - i12]);
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        sb2.append('Z');
        return sb2.toString();
    }

    public static final void h(Appendable appendable, StringBuilder sb2, int i10) throws IOException {
        if (i10 < 10) {
            appendable.append('0');
        }
        sb2.append(i10);
    }

    public static final int i(int i10, boolean z10) {
        return i10 != 2 ? (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31 : z10 ? 29 : 28;
    }

    public static /* synthetic */ void isDistantFuture$annotations(Instant instant) {
    }

    public static /* synthetic */ void isDistantPast$annotations(Instant instant) {
    }

    public static final boolean isLeapYear(int i10) {
        if ((i10 & 3) == 0) {
            return i10 % 100 != 0 || i10 % 400 == 0;
        }
        return false;
    }

    public static final r j(CharSequence charSequence) {
        int i10;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new r.a("An empty string is not a valid Instant", charSequence);
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i10 = 1;
        } else {
            i10 = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i14 = i10;
        while (i14 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i14)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i14) - '0');
            i14++;
        }
        int i15 = i14 - i10;
        if (i15 > 10) {
            return r(charSequence, "Expected at most 10 digits for the year number, got " + i15 + " digits");
        }
        if (i15 == 10 && Intrinsics.compare((int) charSequence.charAt(i10), 50) >= 0) {
            return r(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i15 + " digits");
        }
        if (i15 < 4) {
            return r(charSequence, "The year number must be padded to 4 digits, got " + i15 + " digits");
        }
        if (cCharAt3 == '+' && i15 == 4) {
            return r(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i15 != 4) {
            return r(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i16 = iCharAt;
        int i17 = i14 + 16;
        if (charSequence.length() < i17) {
            return r(charSequence, "The input string is too short");
        }
        r.a aVarK = k(charSequence, "'-'", i14, new Function1() { // from class: kotlin.time.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.l(((Character) obj).charValue()));
            }
        });
        if (aVarK != null) {
            return aVarK;
        }
        r.a aVarK2 = k(charSequence, "'-'", i14 + 3, new Function1() { // from class: kotlin.time.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.n(((Character) obj).charValue()));
            }
        });
        if (aVarK2 != null) {
            return aVarK2;
        }
        r.a aVarK3 = k(charSequence, "'T' or 't'", i14 + 6, new Function1() { // from class: kotlin.time.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.o(((Character) obj).charValue()));
            }
        });
        if (aVarK3 != null) {
            return aVarK3;
        }
        r.a aVarK4 = k(charSequence, "':'", i14 + 9, new Function1() { // from class: kotlin.time.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.p(((Character) obj).charValue()));
            }
        });
        if (aVarK4 != null) {
            return aVarK4;
        }
        r.a aVarK5 = k(charSequence, "':'", i14 + 12, new Function1() { // from class: kotlin.time.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.q(((Character) obj).charValue()));
            }
        });
        if (aVarK5 != null) {
            return aVarK5;
        }
        for (int i18 : f32591b) {
            r.a aVarK6 = k(charSequence, "an ASCII digit", i18 + i14, new Function1() { // from class: kotlin.time.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(q.m(((Character) obj).charValue()));
                }
            });
            if (aVarK6 != null) {
                return aVarK6;
            }
        }
        int iS = s(charSequence, i14 + 1);
        int iS2 = s(charSequence, i14 + 4);
        int iS3 = s(charSequence, i14 + 7);
        int iS4 = s(charSequence, i14 + 10);
        int iS5 = s(charSequence, i14 + 13);
        int i19 = i14 + 15;
        if (charSequence.charAt(i19) == '.') {
            i19 = i17;
            int iCharAt2 = 0;
            while (i19 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i19)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i19) - '0');
                i19++;
            }
            int i20 = i19 - i17;
            if (1 > i20 || i20 >= 10) {
                return r(charSequence, "1..9 digits are supported for the fraction of the second, got " + i20 + " digits");
            }
            i11 = iCharAt2 * f32590a[9 - i20];
        } else {
            i11 = 0;
        }
        if (i19 >= charSequence.length()) {
            return r(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i19);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i19;
            if (length > 9) {
                return r(charSequence, "The UTC offset string \"" + t(charSequence.subSequence(i19, charSequence.length()).toString(), 16) + "\" is too long");
            }
            if (length % 3 != 0) {
                return r(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i19, charSequence.length()).toString() + '\"');
            }
            for (int i21 : f32592c) {
                int i22 = i19 + i21;
                if (i22 >= charSequence.length()) {
                    break;
                }
                if (charSequence.charAt(i22) != ':') {
                    return r(charSequence, "Expected ':' at index " + i22 + ", got '" + charSequence.charAt(i22) + '\'');
                }
            }
            int[] iArr = f32593d;
            int length2 = iArr.length;
            int i23 = 0;
            while (i23 < length2) {
                int i24 = iArr[i23] + i19;
                if (i24 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i24);
                int[] iArr2 = iArr;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    return r(charSequence, "Expected an ASCII digit at index " + i24 + ", got '" + charSequence.charAt(i24) + '\'');
                }
                i23++;
                iArr = iArr2;
            }
            int iS6 = s(charSequence, i19 + 1);
            i12 = 3;
            int iS7 = length > 3 ? s(charSequence, i19 + 4) : 0;
            int iS8 = length > 6 ? s(charSequence, i19 + 7) : 0;
            if (iS7 > 59) {
                return r(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iS7);
            }
            if (iS8 > 59) {
                return r(charSequence, "Expected offset-second-of-minute in 0..59, got " + iS8);
            }
            if (iS6 > 17 && (iS6 != 18 || iS7 != 0 || iS8 != 0)) {
                return r(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i19, charSequence.length()).toString());
            }
            i13 = (cCharAt4 == '-' ? -1 : 1) * ((iS6 * 3600) + (iS7 * 60) + iS8);
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return r(charSequence, "Expected the UTC offset at position " + i19 + ", got '" + cCharAt4 + '\'');
            }
            int i25 = i19 + 1;
            if (charSequence.length() != i25) {
                return r(charSequence, "Extra text after the instant at position " + i25);
            }
            i13 = 0;
            i12 = 3;
        }
        if (1 > iS || iS >= 13) {
            return r(charSequence, "Expected a month number in 1..12, got " + iS);
        }
        if (1 > iS2 || iS2 > i(iS, isLeapYear(i16))) {
            return r(charSequence, "Expected a valid day-of-month for month " + iS + " of year " + i16 + ", got " + iS2);
        }
        if (iS3 > 23) {
            return r(charSequence, "Expected hour in 0..23, got " + iS3);
        }
        if (iS4 > 59) {
            return r(charSequence, "Expected minute-of-hour in 0..59, got " + iS4);
        }
        if (iS5 > 59) {
            return r(charSequence, "Expected second-of-minute in 0..59, got " + iS5);
        }
        w wVar = new w(i16, iS, iS2, iS3, iS4, iS5, i11);
        long year = wVar.getYear();
        long j10 = ((long) 365) * year;
        long month = (year >= 0 ? j10 + (((((long) i12) + year) / ((long) 4)) - ((((long) 99) + year) / ((long) 100))) + ((year + ((long) 399)) / ((long) 400)) : j10 - (((year / ((long) (-4))) - (year / ((long) (-100)))) + (year / ((long) (-400))))) + ((long) (((wVar.getMonth() * 367) - 362) / 12)) + ((long) (wVar.getDay() - 1));
        if (wVar.getMonth() > 2) {
            month = !isLeapYear(wVar.getYear()) ? month - 2 : (-1) + month;
        }
        return new r.b((((month - ((long) 719528)) * ((long) 86400)) + ((long) (((wVar.getHour() * 3600) + (wVar.getMinute() * 60)) + wVar.getSecond()))) - ((long) i13), wVar.getNanosecond());
    }

    public static final r.a k(CharSequence charSequence, String str, int i10, Function1 function1) {
        char cCharAt = charSequence.charAt(i10);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return r(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i10);
    }

    public static final boolean l(char c10) {
        return c10 == '-';
    }

    public static final boolean m(char c10) {
        return '0' <= c10 && c10 < ':';
    }

    public static final boolean n(char c10) {
        return c10 == '-';
    }

    public static final boolean o(char c10) {
        return c10 == 'T' || c10 == 't';
    }

    public static final boolean p(char c10) {
        return c10 == ':';
    }

    public static final boolean q(char c10) {
        return c10 == ':';
    }

    public static final r.a r(CharSequence charSequence, String str) {
        return new r.a(str + " when parsing an Instant from \"" + t(charSequence, 64) + '\"', charSequence);
    }

    public static final int s(CharSequence charSequence, int i10) {
        return ((charSequence.charAt(i10) - '0') * 10) + (charSequence.charAt(i10 + 1) - '0');
    }

    public static final String t(CharSequence charSequence, int i10) {
        if (charSequence.length() <= i10) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i10).toString() + "...";
    }
}
