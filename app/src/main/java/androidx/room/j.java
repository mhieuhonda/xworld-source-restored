package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import f6.f;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.a f15047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15050d;

    public static class b {
        public final String expectedFoundMsg;
        public final boolean isValid;

        public b(boolean z10, String str) {
            this.isValid = z10;
            this.expectedFoundMsg = str;
        }
    }

    public j(@NonNull androidx.room.a aVar, @NonNull a aVar2, @NonNull String str, @NonNull String str2) {
        super(aVar2.version);
        this.f15047a = aVar;
        this.f15048b = aVar2;
        this.f15049c = str;
        this.f15050d = str2;
    }

    public static boolean d(f6.e eVar) {
        Cursor cursorQuery = eVar.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorQuery.moveToFirst()) {
                if (cursorQuery.getInt(0) == 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            cursorQuery.close();
        }
    }

    public static boolean e(f6.e eVar) {
        Cursor cursorQuery = eVar.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = false;
            if (cursorQuery.moveToFirst()) {
                if (cursorQuery.getInt(0) != 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            cursorQuery.close();
        }
    }

    public final void b(f6.e eVar) {
        if (!e(eVar)) {
            b bVarOnValidateSchema = this.f15048b.onValidateSchema(eVar);
            if (bVarOnValidateSchema.isValid) {
                this.f15048b.onPostMigrate(eVar);
                f(eVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarOnValidateSchema.expectedFoundMsg);
            }
        }
        Cursor cursorQuery = eVar.query(new f6.a(i.READ_QUERY));
        try {
            String string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
            cursorQuery.close();
            if (!this.f15049c.equals(string) && !this.f15050d.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    public final void c(f6.e eVar) {
        eVar.execSQL(i.CREATE_QUERY);
    }

    public final void f(f6.e eVar) {
        c(eVar);
        eVar.execSQL(i.createInsertQuery(this.f15049c));
    }

    @Override // f6.f.a
    public void onConfigure(f6.e eVar) {
        super.onConfigure(eVar);
    }

    @Override // f6.f.a
    public void onCreate(f6.e eVar) {
        boolean zD = d(eVar);
        this.f15048b.createAllTables(eVar);
        if (!zD) {
            b bVarOnValidateSchema = this.f15048b.onValidateSchema(eVar);
            if (!bVarOnValidateSchema.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarOnValidateSchema.expectedFoundMsg);
            }
        }
        f(eVar);
        this.f15048b.onCreate(eVar);
    }

    @Override // f6.f.a
    public void onDowngrade(f6.e eVar, int i10, int i11) {
        onUpgrade(eVar, i10, i11);
    }

    @Override // f6.f.a
    public void onOpen(f6.e eVar) {
        super.onOpen(eVar);
        b(eVar);
        this.f15048b.onOpen(eVar);
        this.f15047a = null;
    }

    @Override // f6.f.a
    public void onUpgrade(f6.e eVar, int i10, int i11) {
        List<b6.a> listFindMigrationPath;
        androidx.room.a aVar = this.f15047a;
        if (aVar == null || (listFindMigrationPath = aVar.migrationContainer.findMigrationPath(i10, i11)) == null) {
            androidx.room.a aVar2 = this.f15047a;
            if (aVar2 != null && !aVar2.isMigrationRequired(i10, i11)) {
                this.f15048b.dropAllTables(eVar);
                this.f15048b.createAllTables(eVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f15048b.onPreMigrate(eVar);
        Iterator<b6.a> it = listFindMigrationPath.iterator();
        while (it.hasNext()) {
            it.next().migrate(eVar);
        }
        b bVarOnValidateSchema = this.f15048b.onValidateSchema(eVar);
        if (bVarOnValidateSchema.isValid) {
            this.f15048b.onPostMigrate(eVar);
            f(eVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + bVarOnValidateSchema.expectedFoundMsg);
        }
    }

    public j(@NonNull androidx.room.a aVar, @NonNull a aVar2, @NonNull String str) {
        this(aVar, aVar2, "", str);
    }

    public static abstract class a {
        public final int version;

        public a(int i10) {
            this.version = i10;
        }

        public abstract void createAllTables(f6.e eVar);

        public abstract void dropAllTables(f6.e eVar);

        public abstract void onCreate(f6.e eVar);

        public abstract void onOpen(f6.e eVar);

        @NonNull
        public b onValidateSchema(@NonNull f6.e eVar) {
            validateMigration(eVar);
            return new b(true, null);
        }

        @Deprecated
        public void validateMigration(f6.e eVar) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }

        public void onPostMigrate(f6.e eVar) {
        }

        public void onPreMigrate(f6.e eVar) {
        }
    }
}
