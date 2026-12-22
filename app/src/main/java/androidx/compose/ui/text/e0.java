package androidx.compose.ui.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    public static final long TextRange(int i10, int i11) {
        return d0.m3317constructorimpl(a(i10, i11));
    }

    public static final long a(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i10 + ", end: " + i11 + kotlinx.serialization.json.internal.b.END_LIST).toString());
        }
        if (i11 >= 0) {
            return (((long) i11) & 4294967295L) | (((long) i10) << 32);
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i10 + ", end: " + i11 + kotlinx.serialization.json.internal.b.END_LIST).toString());
    }

    /* JADX INFO: renamed from: coerceIn-8ffj60Q, reason: not valid java name */
    public static final long m3342coerceIn8ffj60Q(long j10, int i10, int i11) {
        int iCoerceIn = kotlin.ranges.f.coerceIn(d0.m3328getStartimpl(j10), i10, i11);
        int iCoerceIn2 = kotlin.ranges.f.coerceIn(d0.m3323getEndimpl(j10), i10, i11);
        return (iCoerceIn == d0.m3328getStartimpl(j10) && iCoerceIn2 == d0.m3323getEndimpl(j10)) ? j10 : TextRange(iCoerceIn, iCoerceIn2);
    }

    @NotNull
    /* JADX INFO: renamed from: substring-FDrldGo, reason: not valid java name */
    public static final String m3343substringFDrldGo(@NotNull CharSequence charSequence, long j10) {
        return charSequence.subSequence(d0.m3326getMinimpl(j10), d0.m3325getMaximpl(j10)).toString();
    }

    public static final long TextRange(int i10) {
        return TextRange(i10, i10);
    }
}
