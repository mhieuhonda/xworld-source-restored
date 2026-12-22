package s6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    public static final int INITIAL_ID = 0;
    public static final String NEXT_ALARM_MANAGER_ID_KEY = "next_alarm_manager_id";
    public static final String NEXT_JOB_SCHEDULER_ID_KEY = "next_job_scheduler_id";
    public static final String PREFERENCE_FILE_KEY = "androidx.work.util.id";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase f45490a;

    public f(@NonNull WorkDatabase workDatabase) {
        this.f45490a = workDatabase;
    }

    public static void migrateLegacyIdGenerator(@NonNull Context context, @NonNull f6.e eVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFERENCE_FILE_KEY, 0);
        if (sharedPreferences.contains(NEXT_JOB_SCHEDULER_ID_KEY) || sharedPreferences.contains(NEXT_JOB_SCHEDULER_ID_KEY)) {
            int i10 = sharedPreferences.getInt(NEXT_JOB_SCHEDULER_ID_KEY, 0);
            int i11 = sharedPreferences.getInt(NEXT_ALARM_MANAGER_ID_KEY, 0);
            eVar.beginTransaction();
            try {
                eVar.execSQL(androidx.work.impl.a.INSERT_PREFERENCE, new Object[]{NEXT_JOB_SCHEDULER_ID_KEY, Integer.valueOf(i10)});
                eVar.execSQL(androidx.work.impl.a.INSERT_PREFERENCE, new Object[]{NEXT_ALARM_MANAGER_ID_KEY, Integer.valueOf(i11)});
                sharedPreferences.edit().clear().apply();
                eVar.setTransactionSuccessful();
            } finally {
                eVar.endTransaction();
            }
        }
    }

    public final int a(String str) {
        this.f45490a.beginTransaction();
        try {
            Long longValue = this.f45490a.preferenceDao().getLongValue(str);
            int i10 = 0;
            int iIntValue = longValue != null ? longValue.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i10 = iIntValue + 1;
            }
            b(str, i10);
            this.f45490a.setTransactionSuccessful();
            this.f45490a.endTransaction();
            return iIntValue;
        } catch (Throwable th2) {
            this.f45490a.endTransaction();
            throw th2;
        }
    }

    public final void b(String str, int i10) {
        this.f45490a.preferenceDao().insertPreference(new r6.d(str, i10));
    }

    public int nextAlarmManagerId() {
        int iA;
        synchronized (f.class) {
            iA = a(NEXT_ALARM_MANAGER_ID_KEY);
        }
        return iA;
    }

    public int nextJobSchedulerIdWithRange(int i10, int i11) {
        synchronized (f.class) {
            int iA = a(NEXT_JOB_SCHEDULER_ID_KEY);
            if (iA < i10 || iA > i11) {
                b(NEXT_JOB_SCHEDULER_ID_KEY, i10 + 1);
            } else {
                i10 = iA;
            }
        }
        return i10;
    }
}
