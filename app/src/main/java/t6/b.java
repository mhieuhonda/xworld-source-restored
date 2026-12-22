package t6;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import s6.n;

/* JADX INFO: loaded from: classes3.dex */
public class b implements t6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f45913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f45914b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f45915c = new a();

    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            b.this.postToMainThread(runnable);
        }
    }

    public b(@NonNull Executor executor) {
        this.f45913a = new n(executor);
    }

    @Override // t6.a
    public void executeOnBackgroundThread(Runnable runnable) {
        this.f45913a.execute(runnable);
    }

    @Override // t6.a
    @NonNull
    public n getBackgroundExecutor() {
        return this.f45913a;
    }

    @Override // t6.a
    public Executor getMainThreadExecutor() {
        return this.f45915c;
    }

    @Override // t6.a
    public void postToMainThread(Runnable runnable) {
        this.f45914b.post(runnable);
    }
}
