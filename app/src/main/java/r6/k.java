package r6;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f45073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.b f45074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.room.o f45075c;

    public class a extends androidx.room.b {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        public void bind(f6.i iVar, i iVar2) {
            String str = iVar2.workSpecId;
            if (str == null) {
                iVar.bindNull(1);
            } else {
                iVar.bindString(1, str);
            }
            iVar.bindLong(2, iVar2.systemId);
        }
    }

    public class b extends androidx.room.o {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(RoomDatabase roomDatabase) {
        this.f45073a = roomDatabase;
        this.f45074b = new a(roomDatabase);
        this.f45075c = new b(roomDatabase);
    }

    @Override // r6.j
    public i getSystemIdInfo(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45073a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45073a, kVarAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? new i(cursorQuery.getString(c6.b.getColumnIndexOrThrow(cursorQuery, "work_spec_id")), cursorQuery.getInt(c6.b.getColumnIndexOrThrow(cursorQuery, "system_id"))) : null;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.j
    public List<String> getWorkSpecIds() {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f45073a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45073a, kVarAcquire, false, null);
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

    @Override // r6.j
    public void insertSystemIdInfo(i iVar) {
        this.f45073a.assertNotSuspendingTransaction();
        this.f45073a.beginTransaction();
        try {
            this.f45074b.insert(iVar);
            this.f45073a.setTransactionSuccessful();
        } finally {
            this.f45073a.endTransaction();
        }
    }

    @Override // r6.j
    public void removeSystemIdInfo(String str) {
        this.f45073a.assertNotSuspendingTransaction();
        f6.i iVarAcquire = this.f45075c.acquire();
        if (str == null) {
            iVarAcquire.bindNull(1);
        } else {
            iVarAcquire.bindString(1, str);
        }
        this.f45073a.beginTransaction();
        try {
            iVarAcquire.executeUpdateDelete();
            this.f45073a.setTransactionSuccessful();
        } finally {
            this.f45073a.endTransaction();
            this.f45075c.release(iVarAcquire);
        }
    }
}
