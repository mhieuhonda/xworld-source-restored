package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final String INSERT_PREFERENCE = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    public static final int VERSION_1 = 1;
    public static final int VERSION_10 = 10;
    public static final int VERSION_11 = 11;
    public static final int VERSION_12 = 12;
    public static final int VERSION_2 = 2;
    public static final int VERSION_3 = 3;
    public static final int VERSION_4 = 4;
    public static final int VERSION_5 = 5;
    public static final int VERSION_6 = 6;
    public static final int VERSION_7 = 7;
    public static final int VERSION_8 = 8;
    public static final int VERSION_9 = 9;

    @NonNull
    public static b6.a MIGRATION_1_2 = new C0237a(1, 2);

    @NonNull
    public static b6.a MIGRATION_3_4 = new b(3, 4);

    @NonNull
    public static b6.a MIGRATION_4_5 = new c(4, 5);

    @NonNull
    public static b6.a MIGRATION_6_7 = new d(6, 7);

    @NonNull
    public static b6.a MIGRATION_7_8 = new e(7, 8);

    @NonNull
    public static b6.a MIGRATION_8_9 = new f(8, 9);

    @NonNull
    public static b6.a MIGRATION_11_12 = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    public class C0237a extends b6.a {
        public C0237a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            eVar.execSQL("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            eVar.execSQL("DROP TABLE IF EXISTS alarmInfo");
            eVar.execSQL("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    public class b extends b6.a {
        public b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    public class c extends b6.a {
        public c(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            eVar.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    public class d extends b6.a {
        public d(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    public class e extends b6.a {
        public e(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    public class f extends b6.a {
        public f(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public class g extends b6.a {
        public g(int i10, int i11) {
            super(i10, i11);
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static class h extends b6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15801a;

        public h(@NonNull Context context, int i10, int i11) {
            super(i10, i11);
            this.f15801a = context;
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            if (this.endVersion >= 10) {
                eVar.execSQL(a.INSERT_PREFERENCE, new Object[]{s6.i.KEY_RESCHEDULE_NEEDED, 1});
            } else {
                this.f15801a.getSharedPreferences(s6.i.PREFERENCES_FILE_NAME, 0).edit().putBoolean(s6.i.KEY_RESCHEDULE_NEEDED, true).apply();
            }
        }
    }

    public static class i extends b6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15802a;

        public i(@NonNull Context context) {
            super(9, 10);
            this.f15802a = context;
        }

        @Override // b6.a
        public void migrate(@NonNull f6.e eVar) {
            eVar.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            s6.i.migrateLegacyPreferences(this.f15802a, eVar);
            s6.f.migrateLegacyIdGenerator(this.f15802a, eVar);
        }
    }
}
