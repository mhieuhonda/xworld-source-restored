package o0;

import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f33988Suddo;
    public final long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final long f33989Sudif;
    public final long Sudint;

    public h(Cursor cursor) {
        this.f33988Suddo = cursor.getInt(cursor.getColumnIndex("breakpoint_id"));
        this.f33989Sudif = cursor.getInt(cursor.getColumnIndex("start_offset"));
        this.Sudfor = cursor.getInt(cursor.getColumnIndex("content_length"));
        this.Sudint = cursor.getInt(cursor.getColumnIndex("current_offset"));
    }
}
