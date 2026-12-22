package k6;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.work.o;

/* JADX INFO: loaded from: classes3.dex */
public class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f29998a;

    public a() {
        this.f29998a = androidx.core.os.h.createAsync(Looper.getMainLooper());
    }

    @Override // androidx.work.o
    public void cancel(@NonNull Runnable runnable) {
        this.f29998a.removeCallbacks(runnable);
    }

    @NonNull
    public Handler getHandler() {
        return this.f29998a;
    }

    @Override // androidx.work.o
    public void scheduleWithDelay(long j10, @NonNull Runnable runnable) {
        this.f29998a.postDelayed(runnable, j10);
    }

    public a(@NonNull Handler handler) {
        this.f29998a = handler;
    }
}
