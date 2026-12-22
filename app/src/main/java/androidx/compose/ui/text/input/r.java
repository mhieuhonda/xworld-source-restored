package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m3514updateRangeAfterDeletepWDy79M(long j10, long j11) {
        int iM3324getLengthimpl;
        int iM3326getMinimpl = androidx.compose.ui.text.d0.m3326getMinimpl(j10);
        int iM3325getMaximpl = androidx.compose.ui.text.d0.m3325getMaximpl(j10);
        if (androidx.compose.ui.text.d0.m3330intersects5zctL8(j11, j10)) {
            if (androidx.compose.ui.text.d0.m3318contains5zctL8(j11, j10)) {
                iM3326getMinimpl = androidx.compose.ui.text.d0.m3326getMinimpl(j11);
                iM3325getMaximpl = iM3326getMinimpl;
            } else {
                if (androidx.compose.ui.text.d0.m3318contains5zctL8(j10, j11)) {
                    iM3324getLengthimpl = androidx.compose.ui.text.d0.m3324getLengthimpl(j11);
                } else if (androidx.compose.ui.text.d0.m3319containsimpl(j11, iM3326getMinimpl)) {
                    iM3326getMinimpl = androidx.compose.ui.text.d0.m3326getMinimpl(j11);
                    iM3324getLengthimpl = androidx.compose.ui.text.d0.m3324getLengthimpl(j11);
                } else {
                    iM3325getMaximpl = androidx.compose.ui.text.d0.m3326getMinimpl(j11);
                }
                iM3325getMaximpl -= iM3324getLengthimpl;
            }
        } else if (iM3325getMaximpl > androidx.compose.ui.text.d0.m3326getMinimpl(j11)) {
            iM3326getMinimpl -= androidx.compose.ui.text.d0.m3324getLengthimpl(j11);
            iM3324getLengthimpl = androidx.compose.ui.text.d0.m3324getLengthimpl(j11);
            iM3325getMaximpl -= iM3324getLengthimpl;
        }
        return androidx.compose.ui.text.e0.TextRange(iM3326getMinimpl, iM3325getMaximpl);
    }
}
