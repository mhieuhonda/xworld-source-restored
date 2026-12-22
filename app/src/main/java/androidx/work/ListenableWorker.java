package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ListenableWorker {

    @NonNull
    private Context mAppContext;
    private boolean mRunInForeground;
    private volatile boolean mStopped;
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        public static final class C0235a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f15720a;

            public C0235a() {
                this(d.EMPTY);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0235a.class != obj.getClass()) {
                    return false;
                }
                return this.f15720a.equals(((C0235a) obj).f15720a);
            }

            @Override // androidx.work.ListenableWorker.a
            @NonNull
            public d getOutputData() {
                return this.f15720a;
            }

            public int hashCode() {
                return (C0235a.class.getName().hashCode() * 31) + this.f15720a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f15720a + kotlinx.serialization.json.internal.b.END_OBJ;
            }

            public C0235a(@NonNull d dVar) {
                this.f15720a = dVar;
            }
        }

        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            @Override // androidx.work.ListenableWorker.a
            @NonNull
            public d getOutputData() {
                return d.EMPTY;
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f15721a;

            public c() {
                this(d.EMPTY);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f15721a.equals(((c) obj).f15721a);
            }

            @Override // androidx.work.ListenableWorker.a
            @NonNull
            public d getOutputData() {
                return this.f15721a;
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f15721a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f15721a + kotlinx.serialization.json.internal.b.END_OBJ;
            }

            public c(@NonNull d dVar) {
                this.f15721a = dVar;
            }
        }

        @NonNull
        public static a failure() {
            return new C0235a();
        }

        @NonNull
        public static a retry() {
            return new b();
        }

        @NonNull
        public static a success() {
            return new c();
        }

        @NonNull
        public abstract d getOutputData();

        @NonNull
        public static a failure(@NonNull d dVar) {
            return new C0235a(dVar);
        }

        @NonNull
        public static a success(@NonNull d dVar) {
            return new c(dVar);
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.getBackgroundExecutor();
    }

    @NonNull
    public ListenableFuture<e> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.a aVarCreate = androidx.work.impl.utils.futures.a.create();
        aVarCreate.setException(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return aVarCreate;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.getId();
    }

    @NonNull
    public final d getInputData() {
        return this.mWorkerParams.getInputData();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.getNetwork();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.getRunAttemptCount();
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.getTags();
    }

    @NonNull
    public t6.a getTaskExecutor() {
        return this.mWorkerParams.getTaskExecutor();
    }

    @NonNull
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.getTriggeredContentAuthorities();
    }

    @NonNull
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.getTriggeredContentUris();
    }

    @NonNull
    public t getWorkerFactory() {
        return this.mWorkerParams.getWorkerFactory();
    }

    public boolean isRunInForeground() {
        return this.mRunInForeground;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    @NonNull
    public final ListenableFuture<Void> setForegroundAsync(@NonNull e eVar) {
        this.mRunInForeground = true;
        return this.mWorkerParams.getForegroundUpdater().setForegroundAsync(getApplicationContext(), getId(), eVar);
    }

    @NonNull
    public ListenableFuture<Void> setProgressAsync(@NonNull d dVar) {
        return this.mWorkerParams.getProgressUpdater().updateProgress(getApplicationContext(), getId(), dVar);
    }

    public void setRunInForeground(boolean z10) {
        this.mRunInForeground = z10;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    @NonNull
    public abstract ListenableFuture<a> startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
