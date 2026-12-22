package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.q;
import androidx.compose.ui.text.style.s;
import o4.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    /* JADX INFO: renamed from: finalConstraints-tfFHcEY, reason: not valid java name */
    public static final long m917finalConstraintstfFHcEY(long j10, boolean z10, int i10, float f10) {
        return o4.c.Constraints$default(0, m919finalMaxWidthtfFHcEY(j10, z10, i10, f10), 0, o4.b.m5581getMaxHeightimpl(j10), 5, null);
    }

    /* JADX INFO: renamed from: finalMaxLines-xdlQI24, reason: not valid java name */
    public static final int m918finalMaxLinesxdlQI24(boolean z10, int i10, int i11) {
        if (z10 || !s.m3754equalsimpl0(i10, s.Companion.m3762getEllipsisgIe3tQ8())) {
            return kotlin.ranges.f.coerceAtLeast(i11, 1);
        }
        return 1;
    }

    /* JADX INFO: renamed from: finalMaxWidth-tfFHcEY, reason: not valid java name */
    public static final int m919finalMaxWidthtfFHcEY(long j10, boolean z10, int i10, float f10) {
        int iM5582getMaxWidthimpl = ((z10 || s.m3754equalsimpl0(i10, s.Companion.m3762getEllipsisgIe3tQ8())) && o4.b.m5578getHasBoundedWidthimpl(j10)) ? o4.b.m5582getMaxWidthimpl(j10) : Integer.MAX_VALUE;
        return o4.b.m5584getMinWidthimpl(j10) == iM5582getMaxWidthimpl ? iM5582getMaxWidthimpl : kotlin.ranges.f.coerceIn(q.ceilToIntPx(f10), o4.b.m5584getMinWidthimpl(j10), iM5582getMaxWidthimpl);
    }

    public static final long fixedCoerceHeightAndWidthForBits(@NotNull b.a aVar, int i10, int i11) {
        int iMin = Math.min(i10, 262142);
        return aVar.m5590fixedJhjzzOo(iMin, iMin < 8191 ? Math.min(i11, 262142) : iMin < 32767 ? Math.min(i11, 65534) : iMin < 65535 ? Math.min(i11, 32766) : Math.min(i11, 8190));
    }
}
