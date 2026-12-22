package androidx.camera.core.impl;

import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.t2;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.t2 f3000a;

    public class a implements androidx.camera.core.t2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f3001a;

        public a(long j10) {
            this.f3001a = j10;
        }

        @Override // androidx.camera.core.t2
        public long getTimeoutInMillis() {
            return this.f3001a;
        }

        @Override // androidx.camera.core.t2
        public t2.c onRetryDecisionRequested(t2.b bVar) {
            return bVar.getStatus() == 1 ? t2.c.NOT_RETRY : t2.c.DEFAULT_DELAY_RETRY;
        }
    }

    public static final class b implements k3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.t2 f3003a;

        public b(long j10) {
            this.f3003a = new x0(j10);
        }

        @Override // androidx.camera.core.impl.k3
        public androidx.camera.core.t2 copy(long j10) {
            return new b(j10);
        }

        @Override // androidx.camera.core.impl.k3, androidx.camera.core.t2
        public long getTimeoutInMillis() {
            return this.f3003a.getTimeoutInMillis();
        }

        @Override // androidx.camera.core.impl.k3, androidx.camera.core.t2
        public t2.c onRetryDecisionRequested(t2.b bVar) {
            if (this.f3003a.onRetryDecisionRequested(bVar).shouldRetry()) {
                return t2.c.DEFAULT_DELAY_RETRY;
            }
            Throwable cause = bVar.getCause();
            if (cause instanceof CameraValidator.CameraIdListIncorrectException) {
                androidx.camera.core.e2.e("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) cause).getAvailableCameraCount() > 0) {
                    return t2.c.COMPLETE_WITHOUT_FAILURE;
                }
            }
            return t2.c.NOT_RETRY;
        }
    }

    public x0(long j10) {
        this.f3000a = new t3(j10, new a(j10));
    }

    @Override // androidx.camera.core.impl.k3
    public androidx.camera.core.t2 copy(long j10) {
        return new x0(j10);
    }

    @Override // androidx.camera.core.impl.k3, androidx.camera.core.t2
    public long getTimeoutInMillis() {
        return this.f3000a.getTimeoutInMillis();
    }

    @Override // androidx.camera.core.impl.k3, androidx.camera.core.t2
    public t2.c onRetryDecisionRequested(t2.b bVar) {
        return this.f3000a.onRetryDecisionRequested(bVar);
    }
}
