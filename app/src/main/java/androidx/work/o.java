package androidx.work;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface o {
    void cancel(@NonNull Runnable runnable);

    void scheduleWithDelay(long j10, @NonNull Runnable runnable);
}
