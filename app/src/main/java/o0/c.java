package o0;

import Sudchar.Sudbyte;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final j f33979Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final k f33980Sudif = new k();

    public c(Context context) {
        this.f33979Suddo = new j(context.getApplicationContext());
        new b(this).start();
    }

    @Override // o0.d
    public final g Suddo(k0.e eVar) throws Sudbyte {
        g gVarSuddo = this.f33980Sudif.Suddo(eVar);
        this.f33979Suddo.Suddo(gVarSuddo);
        return gVarSuddo;
    }

    @Override // o0.d
    public final boolean Sudif(int i10) {
        if (!this.f33980Sudif.Sudif(i10)) {
            return false;
        }
        this.f33979Suddo.getWritableDatabase().delete("taskFileDirty", "id = ?", new String[]{String.valueOf(i10)});
        return true;
    }

    @Override // o0.d
    public final g get(int i10) {
        return (g) this.f33980Sudif.f33992Suddo.get(i10);
    }

    @Override // o0.d
    public final void remove(int i10) {
        this.f33980Sudif.remove(i10);
        j jVar = this.f33979Suddo;
        jVar.getWritableDatabase().delete("breakpoint", "id = ?", new String[]{String.valueOf(i10)});
        jVar.getWritableDatabase().delete("block", "breakpoint_id = ?", new String[]{String.valueOf(i10)});
    }

    @Override // o0.d
    public final void Suddo() {
        this.f33980Sudif.getClass();
    }

    @Override // o0.d
    public final void Suddo(g gVar, int i10, long j10) {
        this.f33980Sudif.Suddo(gVar, i10, j10);
        long j11 = ((e) gVar.Sudbyte.get(i10)).Sudfor.get();
        j jVar = this.f33979Suddo;
        jVar.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("current_offset", Long.valueOf(j11));
        jVar.getWritableDatabase().update("block", contentValues, "breakpoint_id = ? AND block_index = ?", new String[]{Integer.toString(gVar.f33986Suddo), Integer.toString(i10)});
    }

    @Override // o0.d
    public final boolean Suddo(g gVar) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        boolean zSuddo = this.f33980Sudif.Suddo(gVar);
        j jVar = this.f33979Suddo;
        SQLiteDatabase writableDatabase = jVar.getWritableDatabase();
        writableDatabase.beginTransaction();
        Cursor cursor = null;
        try {
            cursorRawQuery = jVar.getWritableDatabase().rawQuery("SELECT id FROM breakpoint WHERE id = ? LIMIT 1", new String[]{Integer.toString(gVar.f33986Suddo)});
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                writableDatabase.endTransaction();
            } else {
                int i10 = gVar.f33986Suddo;
                jVar.getWritableDatabase().delete("breakpoint", "id = ?", new String[]{String.valueOf(i10)});
                jVar.getWritableDatabase().delete("block", "breakpoint_id = ?", new String[]{String.valueOf(i10)});
                jVar.Suddo(gVar);
                writableDatabase.setTransactionSuccessful();
                cursorRawQuery.close();
                writableDatabase.endTransaction();
            }
            String str = gVar.Sudtry.f46915Suddo;
            gVar.toString();
            if (!gVar.Sudcase || str == null) {
                return zSuddo;
            }
            j jVar2 = this.f33979Suddo;
            String str2 = gVar.f33987Sudif;
            SQLiteDatabase writableDatabase2 = jVar2.getWritableDatabase();
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("url", str2);
            contentValues.put("filename", str);
            synchronized (str2.intern()) {
                try {
                    try {
                        cursorRawQuery2 = writableDatabase2.rawQuery("SELECT filename FROM okdownloadResponseFilename WHERE url = ?", new String[]{str2});
                    } finally {
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    if (cursorRawQuery2.moveToFirst()) {
                        if (!str.equals(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("filename")))) {
                            writableDatabase2.replace("okdownloadResponseFilename", null, contentValues);
                        }
                    } else {
                        writableDatabase2.insert("okdownloadResponseFilename", null, contentValues);
                    }
                    cursorRawQuery2.close();
                } catch (Throwable th4) {
                    th = th4;
                    cursor = cursorRawQuery2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            return zSuddo;
        } catch (Throwable th5) {
            th = th5;
            cursor = cursorRawQuery;
            if (cursor != null) {
                cursor.close();
            }
            writableDatabase.endTransaction();
            throw th;
        }
    }

    @Override // o0.d
    public final void Suddo(int i10, int i11) {
        k kVar = this.f33980Sudif;
        if (i11 == 1) {
            kVar.remove(i10);
        } else {
            kVar.getClass();
        }
        if (i11 == 1) {
            j jVar = this.f33979Suddo;
            jVar.getWritableDatabase().delete("breakpoint", "id = ?", new String[]{String.valueOf(i10)});
            jVar.getWritableDatabase().delete("block", "breakpoint_id = ?", new String[]{String.valueOf(i10)});
        }
    }

    @Override // o0.d
    public final boolean Suddo(int i10) {
        if (!this.f33980Sudif.Suddo(i10)) {
            return false;
        }
        SQLiteDatabase writableDatabase = this.f33979Suddo.getWritableDatabase();
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("id", Integer.valueOf(i10));
        writableDatabase.insert("taskFileDirty", null, contentValues);
        return true;
    }
}
