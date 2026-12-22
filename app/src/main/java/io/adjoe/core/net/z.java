package io.adjoe.core.net;

import android.app.usage.UsageStats;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final class z implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Long.valueOf(((UsageStats) obj2).getLastTimeUsed()).compareTo(Long.valueOf(((UsageStats) obj).getLastTimeUsed()));
    }
}
