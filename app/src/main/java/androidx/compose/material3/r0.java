package androidx.compose.material3;

import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface r0 {
    /* JADX INFO: renamed from: getDisplayMode-jFl-4v0 */
    int mo1269getDisplayModejFl4v0();

    long getDisplayedMonthMillis();

    @NotNull
    a3 getSelectableDates();

    Long getSelectedDateMillis();

    @NotNull
    IntRange getYearRange();

    /* JADX INFO: renamed from: setDisplayMode-vCnGnXg */
    void mo1270setDisplayModevCnGnXg(int i10);

    void setDisplayedMonthMillis(long j10);

    void setSelectedDateMillis(Long l10);
}
