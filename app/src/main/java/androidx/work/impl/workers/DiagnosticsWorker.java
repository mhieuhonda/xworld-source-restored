package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import r6.i;
import r6.m;
import r6.r;
import r6.s;
import r6.v;

/* JADX INFO: loaded from: classes3.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15946a = j.tagWithPrefix("DiagnosticsWrkr");

    public DiagnosticsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String a(r rVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", rVar.f45089id, rVar.workerClassName, num, rVar.state.name(), str, str2);
    }

    public static String b(m mVar, v vVar, r6.j jVar, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            i systemIdInfo = jVar.getSystemIdInfo(rVar.f45089id);
            sb2.append(a(rVar, TextUtils.join(",", mVar.getNamesForWorkSpecId(rVar.f45089id)), systemIdInfo != null ? Integer.valueOf(systemIdInfo.systemId) : null, TextUtils.join(",", vVar.getTagsForWorkSpecId(rVar.f45089id))));
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a doWork() {
        WorkDatabase workDatabase = k6.j.getInstance(getApplicationContext()).getWorkDatabase();
        s sVarWorkSpecDao = workDatabase.workSpecDao();
        m mVarWorkNameDao = workDatabase.workNameDao();
        v vVarWorkTagDao = workDatabase.workTagDao();
        r6.j jVarSystemIdInfoDao = workDatabase.systemIdInfoDao();
        List<r> recentlyCompletedWork = sVarWorkSpecDao.getRecentlyCompletedWork(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<r> runningWork = sVarWorkSpecDao.getRunningWork();
        List<r> allEligibleWorkSpecsForScheduling = sVarWorkSpecDao.getAllEligibleWorkSpecsForScheduling(200);
        if (recentlyCompletedWork != null && !recentlyCompletedWork.isEmpty()) {
            j jVar = j.get();
            String str = f15946a;
            jVar.info(str, "Recently completed work:\n\n", new Throwable[0]);
            j.get().info(str, b(mVarWorkNameDao, vVarWorkTagDao, jVarSystemIdInfoDao, recentlyCompletedWork), new Throwable[0]);
        }
        if (runningWork != null && !runningWork.isEmpty()) {
            j jVar2 = j.get();
            String str2 = f15946a;
            jVar2.info(str2, "Running work:\n\n", new Throwable[0]);
            j.get().info(str2, b(mVarWorkNameDao, vVarWorkTagDao, jVarSystemIdInfoDao, runningWork), new Throwable[0]);
        }
        if (allEligibleWorkSpecsForScheduling != null && !allEligibleWorkSpecsForScheduling.isEmpty()) {
            j jVar3 = j.get();
            String str3 = f15946a;
            jVar3.info(str3, "Enqueued work:\n\n", new Throwable[0]);
            j.get().info(str3, b(mVarWorkNameDao, vVarWorkTagDao, jVarSystemIdInfoDao, allEligibleWorkSpecsForScheduling), new Throwable[0]);
        }
        return ListenableWorker.a.success();
    }
}
