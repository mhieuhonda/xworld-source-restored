package r6;

import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import androidx.work.WorkInfo;
import java.util.List;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public interface s {
    void delete(String str);

    List<r> getAllEligibleWorkSpecsForScheduling(int i10);

    List<String> getAllUnfinishedWork();

    List<String> getAllWorkSpecIds();

    g0 getAllWorkSpecIdsLiveData();

    List<r> getEligibleWorkForScheduling(int i10);

    List<androidx.work.d> getInputsFromPrerequisites(String str);

    List<r> getRecentlyCompletedWork(long j10);

    List<r> getRunningWork();

    g0 getScheduleRequestedAtLiveData(@NonNull String str);

    List<r> getScheduledWork();

    WorkInfo.State getState(String str);

    List<String> getUnfinishedWorkWithName(@NonNull String str);

    List<String> getUnfinishedWorkWithTag(@NonNull String str);

    r getWorkSpec(String str);

    List<r.b> getWorkSpecIdAndStatesForName(String str);

    r[] getWorkSpecs(List<String> list);

    r.c getWorkStatusPojoForId(String str);

    List<r.c> getWorkStatusPojoForIds(List<String> list);

    List<r.c> getWorkStatusPojoForName(String str);

    List<r.c> getWorkStatusPojoForTag(String str);

    g0 getWorkStatusPojoLiveDataForIds(List<String> list);

    g0 getWorkStatusPojoLiveDataForName(String str);

    g0 getWorkStatusPojoLiveDataForTag(String str);

    boolean hasUnfinishedWork();

    int incrementWorkSpecRunAttemptCount(String str);

    void insertWorkSpec(r rVar);

    int markWorkSpecScheduled(@NonNull String str, long j10);

    void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();

    int resetScheduledState();

    int resetWorkSpecRunAttemptCount(String str);

    void setOutput(String str, androidx.work.d dVar);

    void setPeriodStartTime(String str, long j10);

    int setState(WorkInfo.State state, String... strArr);
}
