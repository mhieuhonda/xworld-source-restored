package r6;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f45121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.b f45122b;

    public class a extends androidx.room.b {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        public void bind(f6.i iVar, u uVar) {
            String str = uVar.tag;
            if (str == null) {
                iVar.bindNull(1);
            } else {
                iVar.bindString(1, str);
            }
            String str2 = uVar.workSpecId;
            if (str2 == null) {
                iVar.bindNull(2);
            } else {
                iVar.bindString(2, str2);
            }
        }
    }

    public w(RoomDatabase roomDatabase) {
        this.f45121a = roomDatabase;
        this.f45122b = new a(roomDatabase);
    }

    @Override // r6.v
    public List<String> getTagsForWorkSpecId(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45121a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45121a, kVarAcquire, false, null);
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

    @Override // r6.v
    public List<String> getWorkSpecIdsWithTag(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45121a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45121a, kVarAcquire, false, null);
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

    @Override // r6.v
    public void insert(u uVar) {
        this.f45121a.assertNotSuspendingTransaction();
        this.f45121a.beginTransaction();
        try {
            this.f45122b.insert(uVar);
            this.f45121a.setTransactionSuccessful();
        } finally {
            this.f45121a.endTransaction();
        }
    }
}
