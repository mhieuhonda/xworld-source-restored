package r6;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f45081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.b f45082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.room.o f45083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.room.o f45084d;

    public class a extends androidx.room.b {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        public void bind(f6.i iVar, o oVar) throws Throwable {
            String str = oVar.mWorkSpecId;
            if (str == null) {
                iVar.bindNull(1);
            } else {
                iVar.bindString(1, str);
            }
            byte[] byteArrayInternal = androidx.work.d.toByteArrayInternal(oVar.mProgress);
            if (byteArrayInternal == null) {
                iVar.bindNull(2);
            } else {
                iVar.bindBlob(2, byteArrayInternal);
            }
        }
    }

    public class b extends androidx.room.o {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    public class c extends androidx.room.o {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.o
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public q(RoomDatabase roomDatabase) {
        this.f45081a = roomDatabase;
        this.f45082b = new a(roomDatabase);
        this.f45083c = new b(roomDatabase);
        this.f45084d = new c(roomDatabase);
    }

    @Override // r6.p
    public void delete(String str) {
        this.f45081a.assertNotSuspendingTransaction();
        f6.i iVarAcquire = this.f45083c.acquire();
        if (str == null) {
            iVarAcquire.bindNull(1);
        } else {
            iVarAcquire.bindString(1, str);
        }
        this.f45081a.beginTransaction();
        try {
            iVarAcquire.executeUpdateDelete();
            this.f45081a.setTransactionSuccessful();
        } finally {
            this.f45081a.endTransaction();
            this.f45083c.release(iVarAcquire);
        }
    }

    @Override // r6.p
    public void deleteAll() {
        this.f45081a.assertNotSuspendingTransaction();
        f6.i iVarAcquire = this.f45084d.acquire();
        this.f45081a.beginTransaction();
        try {
            iVarAcquire.executeUpdateDelete();
            this.f45081a.setTransactionSuccessful();
        } finally {
            this.f45081a.endTransaction();
            this.f45084d.release(iVarAcquire);
        }
    }

    @Override // r6.p
    public androidx.work.d getProgressForWorkSpecId(String str) {
        androidx.room.k kVarAcquire = androidx.room.k.acquire("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
        if (str == null) {
            kVarAcquire.bindNull(1);
        } else {
            kVarAcquire.bindString(1, str);
        }
        this.f45081a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45081a, kVarAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? androidx.work.d.fromByteArray(cursorQuery.getBlob(0)) : null;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.p
    public List<androidx.work.d> getProgressForWorkSpecIds(List<String> list) {
        StringBuilder sbNewStringBuilder = c6.f.newStringBuilder();
        sbNewStringBuilder.append("SELECT progress FROM WorkProgress WHERE work_spec_id IN (");
        int size = list.size();
        c6.f.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        androidx.room.k kVarAcquire = androidx.room.k.acquire(sbNewStringBuilder.toString(), size);
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                kVarAcquire.bindNull(i10);
            } else {
                kVarAcquire.bindString(i10, str);
            }
            i10++;
        }
        this.f45081a.assertNotSuspendingTransaction();
        Cursor cursorQuery = c6.c.query(this.f45081a, kVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(androidx.work.d.fromByteArray(cursorQuery.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            kVarAcquire.release();
        }
    }

    @Override // r6.p
    public void insert(o oVar) {
        this.f45081a.assertNotSuspendingTransaction();
        this.f45081a.beginTransaction();
        try {
            this.f45082b.insert(oVar);
            this.f45081a.setTransactionSuccessful();
        } finally {
            this.f45081a.endTransaction();
        }
    }
}
