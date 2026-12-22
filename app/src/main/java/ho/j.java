package ho;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rxhttp.wrapper.utils.n;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f25544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f25547e;

    public j(int i10, @NotNull i callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f25543a = i10;
        this.f25544b = callback;
    }

    public final void onProgress(long j10, long j11) {
        if (j10 != -1) {
            this.f25545c += j10;
        }
        boolean z10 = this.f25545c == j11 || j10 == -1;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f25546d >= this.f25543a || z10) {
            n nVar = this.f25547e;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speeder");
                nVar = null;
            }
            this.f25544b.onProgress(this.f25545c, z10 ? this.f25545c : j11, nVar.updateSpeed(this.f25545c, jElapsedRealtime, z10));
            this.f25546d = jElapsedRealtime;
        }
    }

    public final void onStart(long j10) {
        this.f25545c = j10;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f25546d = jElapsedRealtime;
        this.f25547e = new n(j10, jElapsedRealtime);
    }
}
