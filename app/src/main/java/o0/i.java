package o0;

import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final boolean Sudbyte;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f33990Suddo;
    public final String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final String f33991Sudif;
    public final String Sudint;
    public final String Sudnew;
    public final boolean Sudtry;

    public i(Cursor cursor) {
        this.f33990Suddo = cursor.getInt(cursor.getColumnIndex("id"));
        this.f33991Sudif = cursor.getString(cursor.getColumnIndex("url"));
        this.Sudfor = cursor.getString(cursor.getColumnIndex("etag"));
        this.Sudint = cursor.getString(cursor.getColumnIndex("parent_path"));
        this.Sudnew = cursor.getString(cursor.getColumnIndex("filename"));
        this.Sudtry = cursor.getInt(cursor.getColumnIndex("task_only_parent_path")) == 1;
        this.Sudbyte = cursor.getInt(cursor.getColumnIndex(org.apache.http.protocol.e.CHUNK_CODING)) == 1;
    }
}
