package androidx.room;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import f6.f;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f14995a;
    public final boolean allowDestructiveMigrationOnDowngrade;
    public final boolean allowMainThreadQueries;
    public final List<RoomDatabase.b> callbacks;

    @NonNull
    public final Context context;
    public final String copyFromAssetPath;
    public final File copyFromFile;
    public final RoomDatabase.JournalMode journalMode;

    @NonNull
    public final RoomDatabase.c migrationContainer;
    public final boolean multiInstanceInvalidation;
    public final String name;

    @NonNull
    public final Executor queryExecutor;
    public final boolean requireMigration;

    @NonNull
    public final f.c sqliteOpenHelperFactory;

    @NonNull
    public final Executor transactionExecutor;

    @Deprecated
    public a(@NonNull Context context, String str, @NonNull f.c cVar, @NonNull RoomDatabase.c cVar2, List<RoomDatabase.b> list, boolean z10, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, boolean z11, Set<Integer> set) {
        this(context, str, cVar, cVar2, list, z10, journalMode, executor, executor, false, z11, false, set, null, null);
    }

    public boolean isMigrationRequired(int i10, int i11) {
        Set set;
        return (i10 <= i11 || !this.allowDestructiveMigrationOnDowngrade) && this.requireMigration && ((set = this.f14995a) == null || !set.contains(Integer.valueOf(i10)));
    }

    @Deprecated
    public boolean isMigrationRequiredFrom(int i10) {
        return isMigrationRequired(i10, i10 + 1);
    }

    @Deprecated
    public a(@NonNull Context context, String str, @NonNull f.c cVar, @NonNull RoomDatabase.c cVar2, List<RoomDatabase.b> list, boolean z10, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, @NonNull Executor executor2, boolean z11, boolean z12, boolean z13, Set<Integer> set) {
        this(context, str, cVar, cVar2, list, z10, journalMode, executor, executor2, z11, z12, z13, set, null, null);
    }

    public a(@NonNull Context context, String str, @NonNull f.c cVar, @NonNull RoomDatabase.c cVar2, List<RoomDatabase.b> list, boolean z10, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, @NonNull Executor executor2, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file) {
        this.sqliteOpenHelperFactory = cVar;
        this.context = context;
        this.name = str;
        this.migrationContainer = cVar2;
        this.callbacks = list;
        this.allowMainThreadQueries = z10;
        this.journalMode = journalMode;
        this.queryExecutor = executor;
        this.transactionExecutor = executor2;
        this.multiInstanceInvalidation = z11;
        this.requireMigration = z12;
        this.allowDestructiveMigrationOnDowngrade = z13;
        this.f14995a = set;
        this.copyFromAssetPath = str2;
        this.copyFromFile = file;
    }
}
