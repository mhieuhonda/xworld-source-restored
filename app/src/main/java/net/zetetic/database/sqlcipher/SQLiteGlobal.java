package net.zetetic.database.sqlcipher;

import android.os.StatFs;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.face.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteGlobal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f33875a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f33876b = 4096;

    public static String getDefaultJournalMode() {
        return "delete";
    }

    public static int getDefaultPageSize() {
        synchronized (f33875a) {
            try {
                if (f33876b == 0) {
                    f33876b = new StatFs("/data").getBlockSize();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 4096;
    }

    public static String getDefaultSyncMode() {
        return "normal";
    }

    public static int getJournalSizeLimit() {
        return ModuleDescriptor.MODULE_VERSION;
    }

    public static int getWALAutoCheckpoint() {
        return Math.max(1, 1000);
    }

    public static int getWALConnectionPoolSize() {
        return Math.max(2, 10);
    }

    public static String getWALSyncMode() {
        return "normal";
    }

    private static native int nativeReleaseMemory();

    public static int releaseMemory() {
        return nativeReleaseMemory();
    }
}
