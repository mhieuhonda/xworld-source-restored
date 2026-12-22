package okio.internal;

import com.google.common.base.Ascii;
import fe.f1;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes7.dex */
public abstract class w {
    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull String str) {
        int i10;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt2 = str.charAt(i11);
            if (Intrinsics.compare((int) cCharAt2, 128) >= 0) {
                int length2 = str.length();
                int i12 = i11;
                while (i11 < length2) {
                    char cCharAt3 = str.charAt(i11);
                    if (Intrinsics.compare((int) cCharAt3, 128) < 0) {
                        int i13 = i12 + 1;
                        bArr[i12] = (byte) cCharAt3;
                        i11++;
                        while (true) {
                            i12 = i13;
                            if (i11 >= length2 || Intrinsics.compare((int) str.charAt(i11), 128) >= 0) {
                                break;
                            }
                            i13 = i12 + 1;
                            bArr[i12] = (byte) str.charAt(i11);
                            i11++;
                        }
                    } else {
                        if (Intrinsics.compare((int) cCharAt3, 2048) < 0) {
                            bArr[i12] = (byte) ((cCharAt3 >> 6) | 192);
                            i12 += 2;
                            bArr[i12 + 1] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (55296 > cCharAt3 || cCharAt3 >= 57344) {
                            bArr[i12] = (byte) ((cCharAt3 >> '\f') | 224);
                            bArr[i12 + 1] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            i12 += 3;
                            bArr[i12 + 2] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (Intrinsics.compare((int) cCharAt3, com.fasterxml.jackson.core.base.a.SURR1_LAST) > 0 || length2 <= (i10 = i11 + 1) || 56320 > (cCharAt = str.charAt(i10)) || cCharAt >= 57344) {
                            bArr[i12] = f1.REPLACEMENT_BYTE;
                            i11++;
                            i12++;
                        } else {
                            int iCharAt = ((cCharAt3 << '\n') + str.charAt(i10)) - 56613888;
                            bArr[i12] = (byte) ((iCharAt >> 18) | 240);
                            bArr[i12 + 1] = (byte) (((iCharAt >> 12) & 63) | 128);
                            bArr[i12 + 2] = (byte) (((iCharAt >> 6) & 63) | 128);
                            i12 += 4;
                            bArr[i12 + 3] = (byte) ((iCharAt & 63) | 128);
                            i11 += 2;
                        }
                        i11++;
                    }
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i12);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return bArrCopyOf;
            }
            bArr[i11] = (byte) cCharAt2;
            i11++;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, str.length());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        return bArrCopyOf2;
    }

    @NotNull
    public static final String commonToUtf8String(@NotNull byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = i10;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (i17 < 0 || i11 > bArr.length || i17 > i11) {
            throw new ArrayIndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i17 + " endIndex=" + i11);
        }
        char[] cArr = new char[i11 - i17];
        int i18 = 0;
        while (i17 < i11) {
            byte b10 = bArr[i17];
            if (b10 >= 0) {
                i12 = i18 + 1;
                cArr[i18] = (char) b10;
                i17++;
                while (i17 < i11) {
                    byte b11 = bArr[i17];
                    if (b11 < 0) {
                        break;
                    }
                    i17++;
                    cArr[i12] = (char) b11;
                    i12++;
                }
                Unit unit = Unit.INSTANCE;
            } else {
                if ((b10 >> 5) == -2) {
                    int i19 = i17 + 1;
                    if (i11 <= i19) {
                        i12 = i18 + 1;
                        cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                    } else {
                        byte b12 = bArr[i19];
                        if ((b12 & c.a.NIL) == 128) {
                            int i20 = (b10 << 6) ^ (b12 ^ 3968);
                            if (i20 < 128) {
                                i12 = i18 + 1;
                                cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                            } else {
                                i12 = i18 + 1;
                                cArr[i18] = (char) i20;
                            }
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            i12 = i18 + 1;
                            cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                        }
                    }
                    Unit unit3 = Unit.INSTANCE;
                } else if ((b10 >> 4) == -2) {
                    int i21 = i17 + 2;
                    if (i11 <= i21) {
                        i12 = i18 + 1;
                        cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                        Unit unit4 = Unit.INSTANCE;
                        int i22 = i17 + 1;
                        i13 = (i11 <= i22 || (bArr[i22] & c.a.NIL) != 128) ? 1 : 2;
                    } else {
                        byte b13 = bArr[i17 + 1];
                        if ((b13 & c.a.NIL) == 128) {
                            byte b14 = bArr[i21];
                            if ((b14 & c.a.NIL) == 128) {
                                int i23 = (b10 << Ascii.FF) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                if (i23 < 2048) {
                                    i12 = i18 + 1;
                                    cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                                } else if (55296 > i23 || i23 >= 57344) {
                                    i12 = i18 + 1;
                                    cArr[i18] = (char) i23;
                                } else {
                                    i12 = i18 + 1;
                                    cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                                }
                                Unit unit5 = Unit.INSTANCE;
                                i13 = 3;
                            } else {
                                i12 = i18 + 1;
                                cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                                Unit unit6 = Unit.INSTANCE;
                            }
                        } else {
                            i12 = i18 + 1;
                            cArr[i18] = (char) f1.REPLACEMENT_CODE_POINT;
                            Unit unit7 = Unit.INSTANCE;
                        }
                    }
                } else {
                    if ((b10 >> 3) == -2) {
                        int i24 = i17 + 3;
                        if (i11 <= i24) {
                            i14 = i18 + 1;
                            cArr[i18] = f1.REPLACEMENT_CHARACTER;
                            Unit unit8 = Unit.INSTANCE;
                            int i25 = i17 + 1;
                            if (i11 > i25 && (bArr[i25] & c.a.NIL) == 128) {
                                int i26 = i17 + 2;
                                i16 = (i11 <= i26 || (bArr[i26] & c.a.NIL) != 128) ? 2 : 3;
                            }
                            i16 = 1;
                        } else {
                            byte b15 = bArr[i17 + 1];
                            if ((b15 & c.a.NIL) == 128) {
                                byte b16 = bArr[i17 + 2];
                                if ((b16 & c.a.NIL) == 128) {
                                    byte b17 = bArr[i24];
                                    if ((b17 & c.a.NIL) == 128) {
                                        int i27 = (b10 << Ascii.DC2) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << Ascii.FF));
                                        if (i27 > 1114111) {
                                            i14 = i18 + 1;
                                            cArr[i18] = f1.REPLACEMENT_CHARACTER;
                                        } else if ((55296 > i27 || i27 >= 57344) && i27 >= 65536) {
                                            if (i27 != 65533) {
                                                cArr[i18] = (char) ((i27 >>> 10) + f1.HIGH_SURROGATE_HEADER);
                                                i15 = i18 + 2;
                                                cArr[i18 + 1] = (char) ((i27 & 1023) + 56320);
                                            } else {
                                                cArr[i18] = f1.REPLACEMENT_CHARACTER;
                                                i15 = i18 + 1;
                                            }
                                            Unit unit9 = Unit.INSTANCE;
                                            i14 = i15;
                                            i16 = 4;
                                        } else {
                                            i14 = i18 + 1;
                                            cArr[i18] = f1.REPLACEMENT_CHARACTER;
                                        }
                                        Unit unit10 = Unit.INSTANCE;
                                        i16 = 4;
                                    } else {
                                        i14 = i18 + 1;
                                        cArr[i18] = f1.REPLACEMENT_CHARACTER;
                                        Unit unit11 = Unit.INSTANCE;
                                    }
                                } else {
                                    i14 = i18 + 1;
                                    cArr[i18] = f1.REPLACEMENT_CHARACTER;
                                    Unit unit12 = Unit.INSTANCE;
                                }
                            } else {
                                i14 = i18 + 1;
                                cArr[i18] = f1.REPLACEMENT_CHARACTER;
                                Unit unit13 = Unit.INSTANCE;
                                i16 = 1;
                            }
                        }
                        i17 += i16;
                    } else {
                        i14 = i18 + 1;
                        cArr[i18] = f1.REPLACEMENT_CHARACTER;
                        i17++;
                    }
                    i18 = i14;
                }
                i17 += i13;
            }
            i18 = i12;
        }
        return z.concatToString(cArr, 0, i18);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        return commonToUtf8String(bArr, i10, i11);
    }
}
