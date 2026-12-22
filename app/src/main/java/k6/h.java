package k6;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f30027a = androidx.work.j.tagWithPrefix("WrkDbPathHelper");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f30028b = {"-journal", "-shm", "-wal"};

    public static File a(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    @NonNull
    public static File getDatabasePath(@NonNull Context context) {
        return a(context, "androidx.work.workdb");
    }

    @NonNull
    public static File getDefaultDatabasePath(@NonNull Context context) {
        return context.getDatabasePath("androidx.work.workdb");
    }

    @NonNull
    public static String getWorkDatabaseName() {
        return "androidx.work.workdb";
    }

    public static void migrateDatabase(@NonNull Context context) {
        if (getDefaultDatabasePath(context).exists()) {
            androidx.work.j.get().debug(f30027a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map<File, File> mapMigrationPaths = migrationPaths(context);
            for (File file : mapMigrationPaths.keySet()) {
                File file2 = mapMigrationPaths.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        androidx.work.j.get().warning(f30027a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    androidx.work.j.get().debug(f30027a, file.renameTo(file2) ? String.format("Migrated %s to %s", file, file2) : String.format("Renaming %s to %s failed", file, file2), new Throwable[0]);
                }
            }
        }
    }

    @NonNull
    public static Map<File, File> migrationPaths(@NonNull Context context) {
        HashMap map = new HashMap();
        File defaultDatabasePath = getDefaultDatabasePath(context);
        File databasePath = getDatabasePath(context);
        map.put(defaultDatabasePath, databasePath);
        for (String str : f30028b) {
            map.put(new File(defaultDatabasePath.getPath() + str), new File(databasePath.getPath() + str));
        }
        return map;
    }
}
