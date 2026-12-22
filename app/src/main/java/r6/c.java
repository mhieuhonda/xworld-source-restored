package r6;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f45062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.b f45063b;

    public class a extends androidx.room.b {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        public void bind(f6.i iVar, r6.a aVar) {
            String str = aVar.workSpecId;
            if (str == null) {
                iVar.bindNull(1);
            } else {
                iVar.bindString(1, str);
            }
            String str2 = aVar.prerequisiteId;
            if (str2 == null) {
                iVar.bindNull(2);
            } else {
                iVar.bindString(2, str2);
            }
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.f45062a = roomDatabase;
        this.f45063b = new a(roomDatabase);
    }

    @Override // r6.b
    public List<String> getDependentWorkIds(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45062a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45062a, kVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.b
    public List<String> getPrerequisites(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45062a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45062a, kVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.b
    public boolean hasCompletedAllPrerequisites(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45062a.assertNotSuspendingTransaction();
        boolean z10 = false;
        Cursor cursorQuery = c6.c.query(this.f45062a, kVarAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                z10 = cursorQuery.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.b
    public boolean hasDependents(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45062a.assertNotSuspendingTransaction();
        boolean z10 = false;
        Cursor cursorQuery = c6.c.query(this.f45062a, kVarAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                z10 = cursorQuery.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.b
    public void insertDependency(r6.a aVar) {
        this.f45062a.assertNotSuspendingTransaction();
        this.f45062a.beginTransaction();
        try {
            this.f45063b.insert(aVar);
            this.f45062a.setTransactionSuccessful();
        } finally {
            this.f45062a.endTransaction();
        }
    }
}
