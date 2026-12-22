package androidx.camera.core;

import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.x0;
import androidx.camera.core.t2;

/* JADX INFO: loaded from: classes.dex */
public interface t2 {
    public static final long DEFAULT_RETRY_TIMEOUT_IN_MILLIS = 6000;
    public static final t2 NEVER = new t2() { // from class: androidx.camera.core.r2
        @Override // androidx.camera.core.t2
        public /* synthetic */ long getTimeoutInMillis() {
            return s2.a(this);
        }

        @Override // androidx.camera.core.t2
        public final t2.c onRetryDecisionRequested(t2.b bVar) {
            return t2.c.NOT_RETRY;
        }
    };
    public static final t2 DEFAULT = new x0.b(s2.b());
    public static final t2 RETRY_UNAVAILABLE_CAMERA = new androidx.camera.core.impl.x0(s2.b());

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t2 f3387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3388b;

        public a(t2 t2Var) {
            this.f3387a = t2Var;
            this.f3388b = t2Var.getTimeoutInMillis();
        }

        public t2 build() {
            t2 t2Var = this.f3387a;
            return t2Var instanceof androidx.camera.core.impl.k3 ? ((androidx.camera.core.impl.k3) t2Var).copy(this.f3388b) : new t3(this.f3388b, t2Var);
        }

        public a setTimeoutInMillis(long j10) {
            this.f3388b = j10;
            return this;
        }
    }

    public interface b {
        public static final int STATUS_CAMERA_UNAVAILABLE = 2;
        public static final int STATUS_CONFIGURATION_FAIL = 1;
        public static final int STATUS_UNKNOWN_ERROR = 0;

        Throwable getCause();

        long getExecutedTimeInMillis();

        int getNumOfAttempts();

        int getStatus();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f3391c;
        public static final c NOT_RETRY = new c(false, 0);
        public static final c DEFAULT_DELAY_RETRY = new c(true);
        public static final c MINI_DELAY_RETRY = new c(true, 100);
        public static c COMPLETE_WITHOUT_FAILURE = new c(false, 0, true);

        public c(boolean z10) {
            this(z10, getDefaultRetryDelayInMillis());
        }

        public static long getDefaultRetryDelayInMillis() {
            return 500L;
        }

        public long getRetryDelayInMillis() {
            return this.f3389a;
        }

        public boolean shouldCompleteWithoutFailure() {
            return this.f3391c;
        }

        public boolean shouldRetry() {
            return this.f3390b;
        }

        public c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        public c(boolean z10, long j10, boolean z11) {
            this.f3390b = z10;
            this.f3389a = j10;
            if (z11) {
                androidx.core.util.i.checkArgument(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f3391c = z11;
        }
    }

    long getTimeoutInMillis();

    c onRetryDecisionRequested(b bVar);
}
