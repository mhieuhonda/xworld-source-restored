package r6;

import androidx.annotation.NonNull;
import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final long SCHEDULE_NOT_REQUESTED_YET = -1;
    public long backoffDelayDuration;

    @NonNull
    public BackoffPolicy backoffPolicy;

    @NonNull
    public androidx.work.b constraints;
    public boolean expedited;
    public long flexDuration;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NonNull
    public String f45089id;
    public long initialDelay;

    @NonNull
    public androidx.work.d input;
    public String inputMergerClassName;
    public long intervalDuration;
    public long minimumRetentionDuration;

    @NonNull
    public OutOfQuotaPolicy outOfQuotaPolicy;

    @NonNull
    public androidx.work.d output;
    public long periodStartTime;
    public int runAttemptCount;
    public long scheduleRequestedAt;

    @NonNull
    public WorkInfo.State state;

    @NonNull
    public String workerClassName;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f45088a = androidx.work.j.tagWithPrefix("WorkSpec");
    public static final v1.a WORK_INFO_MAPPER = new a();

    public class a implements v1.a {
        @Override // v1.a
        public List<WorkInfo> apply(List<c> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toWorkInfo());
            }
            return arrayList;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f45090id;
        public WorkInfo.State state;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.state != bVar.state) {
                return false;
            }
            return this.f45090id.equals(bVar.f45090id);
        }

        public int hashCode() {
            return (this.f45090id.hashCode() * 31) + this.state.hashCode();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f45091id;
        public androidx.work.d output;
        public List<androidx.work.d> progress;
        public int runAttemptCount;
        public WorkInfo.State state;
        public List<String> tags;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.runAttemptCount != cVar.runAttemptCount) {
                return false;
            }
            String str = this.f45091id;
            if (str == null ? cVar.f45091id != null : !str.equals(cVar.f45091id)) {
                return false;
            }
            if (this.state != cVar.state) {
                return false;
            }
            androidx.work.d dVar = this.output;
            if (dVar == null ? cVar.output != null : !dVar.equals(cVar.output)) {
                return false;
            }
            List<String> list = this.tags;
            if (list == null ? cVar.tags != null : !list.equals(cVar.tags)) {
                return false;
            }
            List<androidx.work.d> list2 = this.progress;
            List<androidx.work.d> list3 = cVar.progress;
            return list2 != null ? list2.equals(list3) : list3 == null;
        }

        public int hashCode() {
            String str = this.f45091id;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            WorkInfo.State state = this.state;
            int iHashCode2 = (iHashCode + (state != null ? state.hashCode() : 0)) * 31;
            androidx.work.d dVar = this.output;
            int iHashCode3 = (((iHashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.runAttemptCount) * 31;
            List<String> list = this.tags;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<androidx.work.d> list2 = this.progress;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        @NonNull
        public WorkInfo toWorkInfo() {
            List<androidx.work.d> list = this.progress;
            return new WorkInfo(UUID.fromString(this.f45091id), this.state, this.output, this.tags, (list == null || list.isEmpty()) ? androidx.work.d.EMPTY : this.progress.get(0), this.runAttemptCount);
        }
    }

    public r(@NonNull String str, @NonNull String str2) {
        this.state = WorkInfo.State.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.EMPTY;
        this.input = dVar;
        this.output = dVar;
        this.constraints = androidx.work.b.NONE;
        this.backoffPolicy = BackoffPolicy.EXPONENTIAL;
        this.backoffDelayDuration = 30000L;
        this.scheduleRequestedAt = -1L;
        this.outOfQuotaPolicy = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f45089id = str;
        this.workerClassName = str2;
    }

    public long calculateNextRunTime() {
        if (isBackedOff()) {
            return this.periodStartTime + Math.min(androidx.work.s.MAX_BACKOFF_MILLIS, this.backoffPolicy == BackoffPolicy.LINEAR ? this.backoffDelayDuration * ((long) this.runAttemptCount) : (long) Math.scalb(this.backoffDelayDuration, this.runAttemptCount - 1));
        }
        if (!isPeriodic()) {
            long jCurrentTimeMillis = this.periodStartTime;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.initialDelay;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j10 = this.periodStartTime;
        long j11 = j10 == 0 ? jCurrentTimeMillis2 + this.initialDelay : j10;
        long j12 = this.flexDuration;
        long j13 = this.intervalDuration;
        if (j12 != j13) {
            return j11 + j13 + (j10 == 0 ? j12 * (-1) : 0L);
        }
        return j11 + (j10 != 0 ? j13 : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.initialDelay != rVar.initialDelay || this.intervalDuration != rVar.intervalDuration || this.flexDuration != rVar.flexDuration || this.runAttemptCount != rVar.runAttemptCount || this.backoffDelayDuration != rVar.backoffDelayDuration || this.periodStartTime != rVar.periodStartTime || this.minimumRetentionDuration != rVar.minimumRetentionDuration || this.scheduleRequestedAt != rVar.scheduleRequestedAt || this.expedited != rVar.expedited || !this.f45089id.equals(rVar.f45089id) || this.state != rVar.state || !this.workerClassName.equals(rVar.workerClassName)) {
                return false;
            }
            String str = this.inputMergerClassName;
            if (str == null ? rVar.inputMergerClassName != null : !str.equals(rVar.inputMergerClassName)) {
                return false;
            }
            if (this.input.equals(rVar.input) && this.output.equals(rVar.output) && this.constraints.equals(rVar.constraints) && this.backoffPolicy == rVar.backoffPolicy && this.outOfQuotaPolicy == rVar.outOfQuotaPolicy) {
                return true;
            }
        }
        return false;
    }

    public boolean hasConstraints() {
        return !androidx.work.b.NONE.equals(this.constraints);
    }

    public int hashCode() {
        int iHashCode = ((((this.f45089id.hashCode() * 31) + this.state.hashCode()) * 31) + this.workerClassName.hashCode()) * 31;
        String str = this.inputMergerClassName;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.input.hashCode()) * 31) + this.output.hashCode()) * 31;
        long j10 = this.initialDelay;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.intervalDuration;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.flexDuration;
        int iHashCode3 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.constraints.hashCode()) * 31) + this.runAttemptCount) * 31) + this.backoffPolicy.hashCode()) * 31;
        long j13 = this.backoffDelayDuration;
        int i12 = (iHashCode3 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.periodStartTime;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.minimumRetentionDuration;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.scheduleRequestedAt;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.expedited ? 1 : 0)) * 31) + this.outOfQuotaPolicy.hashCode();
    }

    public boolean isBackedOff() {
        return this.state == WorkInfo.State.ENQUEUED && this.runAttemptCount > 0;
    }

    public boolean isPeriodic() {
        return this.intervalDuration != 0;
    }

    public void setBackoffDelayDuration(long j10) {
        if (j10 > androidx.work.s.MAX_BACKOFF_MILLIS) {
            androidx.work.j.get().warning(f45088a, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            j10 = 18000000;
        }
        if (j10 < 10000) {
            androidx.work.j.get().warning(f45088a, "Backoff delay duration less than minimum value", new Throwable[0]);
            j10 = 10000;
        }
        this.backoffDelayDuration = j10;
    }

    public void setPeriodic(long j10) {
        if (j10 < androidx.work.m.MIN_PERIODIC_INTERVAL_MILLIS) {
            androidx.work.j.get().warning(f45088a, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf(androidx.work.m.MIN_PERIODIC_INTERVAL_MILLIS)), new Throwable[0]);
            j10 = 900000;
        }
        setPeriodic(j10, j10);
    }

    @NonNull
    public String toString() {
        return "{WorkSpec: " + this.f45089id + "}";
    }

    public void setPeriodic(long j10, long j11) {
        if (j10 < androidx.work.m.MIN_PERIODIC_INTERVAL_MILLIS) {
            androidx.work.j.get().warning(f45088a, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf(androidx.work.m.MIN_PERIODIC_INTERVAL_MILLIS)), new Throwable[0]);
            j10 = 900000;
        }
        if (j11 < androidx.work.m.MIN_PERIODIC_FLEX_MILLIS) {
            androidx.work.j.get().warning(f45088a, String.format("Flex duration lesser than minimum allowed value; Changed to %s", Long.valueOf(androidx.work.m.MIN_PERIODIC_FLEX_MILLIS)), new Throwable[0]);
            j11 = 300000;
        }
        if (j11 > j10) {
            androidx.work.j.get().warning(f45088a, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j10)), new Throwable[0]);
            j11 = j10;
        }
        this.intervalDuration = j10;
        this.flexDuration = j11;
    }

    public r(@NonNull r rVar) {
        this.state = WorkInfo.State.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.EMPTY;
        this.input = dVar;
        this.output = dVar;
        this.constraints = androidx.work.b.NONE;
        this.backoffPolicy = BackoffPolicy.EXPONENTIAL;
        this.backoffDelayDuration = 30000L;
        this.scheduleRequestedAt = -1L;
        this.outOfQuotaPolicy = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f45089id = rVar.f45089id;
        this.workerClassName = rVar.workerClassName;
        this.state = rVar.state;
        this.inputMergerClassName = rVar.inputMergerClassName;
        this.input = new androidx.work.d(rVar.input);
        this.output = new androidx.work.d(rVar.output);
        this.initialDelay = rVar.initialDelay;
        this.intervalDuration = rVar.intervalDuration;
        this.flexDuration = rVar.flexDuration;
        this.constraints = new androidx.work.b(rVar.constraints);
        this.runAttemptCount = rVar.runAttemptCount;
        this.backoffPolicy = rVar.backoffPolicy;
        this.backoffDelayDuration = rVar.backoffDelayDuration;
        this.periodStartTime = rVar.periodStartTime;
        this.minimumRetentionDuration = rVar.minimumRetentionDuration;
        this.scheduleRequestedAt = rVar.scheduleRequestedAt;
        this.expedited = rVar.expedited;
        this.outOfQuotaPolicy = rVar.outOfQuotaPolicy;
    }
}
