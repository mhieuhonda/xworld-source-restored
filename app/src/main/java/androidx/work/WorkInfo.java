package androidx.work;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UUID f15722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public State f15723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f15724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f15725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f15726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15727f;

    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public WorkInfo(@NonNull UUID uuid, @NonNull State state, @NonNull d dVar, @NonNull List<String> list, @NonNull d dVar2, int i10) {
        this.f15722a = uuid;
        this.f15723b = state;
        this.f15724c = dVar;
        this.f15725d = new HashSet(list);
        this.f15726e = dVar2;
        this.f15727f = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WorkInfo.class != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f15727f == workInfo.f15727f && this.f15722a.equals(workInfo.f15722a) && this.f15723b == workInfo.f15723b && this.f15724c.equals(workInfo.f15724c) && this.f15725d.equals(workInfo.f15725d)) {
            return this.f15726e.equals(workInfo.f15726e);
        }
        return false;
    }

    @NonNull
    public UUID getId() {
        return this.f15722a;
    }

    @NonNull
    public d getOutputData() {
        return this.f15724c;
    }

    @NonNull
    public d getProgress() {
        return this.f15726e;
    }

    public int getRunAttemptCount() {
        return this.f15727f;
    }

    @NonNull
    public State getState() {
        return this.f15723b;
    }

    @NonNull
    public Set<String> getTags() {
        return this.f15725d;
    }

    public int hashCode() {
        return (((((((((this.f15722a.hashCode() * 31) + this.f15723b.hashCode()) * 31) + this.f15724c.hashCode()) * 31) + this.f15725d.hashCode()) * 31) + this.f15726e.hashCode()) * 31) + this.f15727f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f15722a + "', mState=" + this.f15723b + ", mOutputData=" + this.f15724c + ", mTags=" + this.f15725d + ", mProgress=" + this.f15726e + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
