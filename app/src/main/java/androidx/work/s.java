package androidx.work;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo;
import j$.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {
    public static final long DEFAULT_BACKOFF_DELAY_MILLIS = 30000;

    @SuppressLint({"MinMaxConstant"})
    public static final long MAX_BACKOFF_MILLIS = 18000000;

    @SuppressLint({"MinMaxConstant"})
    public static final long MIN_BACKOFF_MILLIS = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UUID f15951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r6.r f15952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f15953c;

    public s(@NonNull UUID uuid, @NonNull r6.r rVar, @NonNull Set<String> set) {
        this.f15951a = uuid;
        this.f15952b = rVar;
        this.f15953c = set;
    }

    @NonNull
    public UUID getId() {
        return this.f15951a;
    }

    @NonNull
    public String getStringId() {
        return this.f15951a.toString();
    }

    @NonNull
    public Set<String> getTags() {
        return this.f15953c;
    }

    @NonNull
    public r6.r getWorkSpec() {
        return this.f15952b;
    }

    public static abstract class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public r6.r f15956c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Class f15958e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15954a = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Set f15957d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public UUID f15955b = UUID.randomUUID();

        public a(Class cls) {
            this.f15958e = cls;
            this.f15956c = new r6.r(this.f15955b.toString(), cls.getName());
            addTag(cls.getName());
        }

        public abstract s a();

        @NonNull
        public final a addTag(@NonNull String str) {
            this.f15957d.add(str);
            return b();
        }

        public abstract a b();

        @NonNull
        public final s build() {
            s sVarA = a();
            b bVar = this.f15956c.constraints;
            boolean z10 = (Build.VERSION.SDK_INT >= 24 && bVar.hasContentUriTriggers()) || bVar.requiresBatteryNotLow() || bVar.requiresCharging() || bVar.requiresDeviceIdle();
            r6.r rVar = this.f15956c;
            if (rVar.expedited) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (rVar.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f15955b = UUID.randomUUID();
            r6.r rVar2 = new r6.r(this.f15956c);
            this.f15956c = rVar2;
            rVar2.f45089id = this.f15955b.toString();
            return sVarA;
        }

        @NonNull
        public final a keepResultsForAtLeast(long j10, @NonNull TimeUnit timeUnit) {
            this.f15956c.minimumRetentionDuration = timeUnit.toMillis(j10);
            return b();
        }

        @NonNull
        public final a setBackoffCriteria(@NonNull BackoffPolicy backoffPolicy, long j10, @NonNull TimeUnit timeUnit) {
            this.f15954a = true;
            r6.r rVar = this.f15956c;
            rVar.backoffPolicy = backoffPolicy;
            rVar.setBackoffDelayDuration(timeUnit.toMillis(j10));
            return b();
        }

        @NonNull
        public final a setConstraints(@NonNull b bVar) {
            this.f15956c.constraints = bVar;
            return b();
        }

        @NonNull
        @SuppressLint({"MissingGetterMatchingBuilder"})
        public a setExpedited(@NonNull OutOfQuotaPolicy outOfQuotaPolicy) {
            r6.r rVar = this.f15956c;
            rVar.expedited = true;
            rVar.outOfQuotaPolicy = outOfQuotaPolicy;
            return b();
        }

        @NonNull
        public a setInitialDelay(long j10, @NonNull TimeUnit timeUnit) {
            this.f15956c.initialDelay = timeUnit.toMillis(j10);
            if (LongCompanionObject.MAX_VALUE - System.currentTimeMillis() > this.f15956c.initialDelay) {
                return b();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NonNull
        public final a setInitialRunAttemptCount(int i10) {
            this.f15956c.runAttemptCount = i10;
            return b();
        }

        @NonNull
        public final a setInitialState(@NonNull WorkInfo.State state) {
            this.f15956c.state = state;
            return b();
        }

        @NonNull
        public final a setInputData(@NonNull d dVar) {
            this.f15956c.input = dVar;
            return b();
        }

        @NonNull
        public final a setPeriodStartTime(long j10, @NonNull TimeUnit timeUnit) {
            this.f15956c.periodStartTime = timeUnit.toMillis(j10);
            return b();
        }

        @NonNull
        public final a setScheduleRequestedAt(long j10, @NonNull TimeUnit timeUnit) {
            this.f15956c.scheduleRequestedAt = timeUnit.toMillis(j10);
            return b();
        }

        @NonNull
        public final a keepResultsForAtLeast(@NonNull Duration duration) {
            this.f15956c.minimumRetentionDuration = duration.toMillis();
            return b();
        }

        @NonNull
        public final a setBackoffCriteria(@NonNull BackoffPolicy backoffPolicy, @NonNull Duration duration) {
            this.f15954a = true;
            r6.r rVar = this.f15956c;
            rVar.backoffPolicy = backoffPolicy;
            rVar.setBackoffDelayDuration(duration.toMillis());
            return b();
        }

        @NonNull
        public a setInitialDelay(@NonNull Duration duration) {
            this.f15956c.initialDelay = duration.toMillis();
            if (LongCompanionObject.MAX_VALUE - System.currentTimeMillis() > this.f15956c.initialDelay) {
                return b();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }
    }
}
