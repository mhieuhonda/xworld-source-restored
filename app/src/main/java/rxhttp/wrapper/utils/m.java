package rxhttp.wrapper.utils;

import com.google.common.base.Ascii;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f45378a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final void a(fe.d dVar, String str, int i10, int i11, boolean z10) throws EOFException {
        fe.d dVar2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || e0.contains$default((CharSequence) " \"<>^`{}|\\?#", (char) iCodePointAt, false, 2, (Object) null) || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (dVar2 == null) {
                        dVar2 = new fe.d();
                    }
                    dVar2.writeUtf8CodePoint(iCodePointAt);
                    while (!dVar2.exhausted()) {
                        byte b10 = dVar2.readByte();
                        dVar.writeByte(37);
                        char[] cArr = f45378a;
                        dVar.writeByte((int) cArr[((b10 & 255) >> 4) & 15]);
                        dVar.writeByte((int) cArr[b10 & Ascii.SI]);
                    }
                } else {
                    dVar.writeUtf8CodePoint(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    @NotNull
    public static final String canonicalizeForPath(@NotNull String str, boolean z10) throws EOFException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || e0.contains$default((CharSequence) " \"<>^`{}|\\?#", (char) iCodePointAt, false, 2, (Object) null) || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                fe.d dVar = new fe.d();
                dVar.writeUtf8(str, 0, iCharCount);
                a(dVar, str, iCharCount, length, z10);
                return dVar.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }
}
