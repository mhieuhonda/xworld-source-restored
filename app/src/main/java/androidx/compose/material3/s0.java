package androidx.compose.material3;

import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s0 {
    /* JADX INFO: renamed from: getDisplayMode-jFl-4v0 */
    int mo1281getDisplayModejFl4v0();

    long getDisplayedMonthMillis();

    @NotNull
    a3 getSelectableDates();

    Long getSelectedEndDateMillis();

    Long getSelectedStartDateMillis();

    @NotNull
    IntRange getYearRange();

    /* JADX INFO: renamed from: setDisplayMode-vCnGnXg */
    void mo1282setDisplayModevCnGnXg(int i10);

    void setDisplayedMonthMillis(long j10);

    void setSelection(Long l10, Long l11);
}
