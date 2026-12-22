package k6;

import androidx.annotation.NonNull;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public interface e {
    public static final int MAX_GREEDY_SCHEDULER_LIMIT = 200;
    public static final int MAX_SCHEDULER_LIMIT = 50;

    void cancel(@NonNull String str);

    boolean hasLimitedSchedulingSlots();

    void schedule(@NonNull r... rVarArr);
}
