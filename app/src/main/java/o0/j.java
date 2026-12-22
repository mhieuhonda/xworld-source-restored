package o0;

import Sudchar.Sudbyte;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public final class j extends SQLiteOpenHelper {
    public j(Context context) {
        super(context, "sud-okdownload-breakpoint.db", (SQLiteDatabase.CursorFactory) null, 3);
    }

    public final void Suddo(g gVar) throws Sudbyte {
        int size = gVar.Sudbyte.size();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) gVar.Sudbyte.get(i10);
            int i11 = gVar.f33986Suddo;
            ContentValues contentValues = new ContentValues();
            contentValues.put("breakpoint_id", Integer.valueOf(i11));
            contentValues.put("block_index", Integer.valueOf(i10));
            contentValues.put("start_offset", Long.valueOf(eVar.f33981Suddo));
            contentValues.put("content_length", Long.valueOf(eVar.f33982Sudif));
            contentValues.put("current_offset", Long.valueOf(eVar.Sudfor.get()));
            if (writableDatabase.insert("block", null, contentValues) == -1) {
                throw new Sudbyte("insert block " + eVar + " failed!");
            }
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("id", Integer.valueOf(gVar.f33986Suddo));
        contentValues2.put("url", gVar.f33987Sudif);
        contentValues2.put("etag", gVar.Sudfor);
        contentValues2.put("parent_path", gVar.Sudint.getAbsolutePath());
        contentValues2.put("filename", gVar.Sudtry.f46915Suddo);
        contentValues2.put("task_only_parent_path", Integer.valueOf(gVar.Sudcase ? 1 : 0));
        contentValues2.put(org.apache.http.protocol.e.CHUNK_CODING, Integer.valueOf(gVar.f33985Sudchar ? 1 : 0));
        if (writableDatabase.insert("breakpoint", null, contentValues2) != -1) {
            return;
        }
        throw new Sudbyte("insert info " + gVar + " failed!");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS breakpoint( id INTEGER PRIMARY KEY, url VARCHAR NOT NULL, etag VARCHAR, parent_path VARCHAR NOT NULL, filename VARCHAR, task_only_parent_path TINYINT(1) DEFAULT 0, chunked TINYINT(1) DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS block( id INTEGER PRIMARY KEY AUTOINCREMENT, breakpoint_id INTEGER, block_index INTEGER, start_offset INTEGER, content_length INTEGER, current_offset INTEGER)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        setWriteAheadLoggingEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 == 1 && i11 == 2) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
        }
        if (i10 <= 2) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
