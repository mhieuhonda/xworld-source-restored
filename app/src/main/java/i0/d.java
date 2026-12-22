package i0;

import android.database.Cursor;
import android.net.Uri;
import android.os.StatFs;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static boolean Suddo(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static long Suddo(StatFs statFs) {
        return statFs.getAvailableBytes();
    }

    public static long Suddo(Uri uri) {
        Cursor cursorQuery = f.Suddo().Sudcase.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            return 0L;
        }
        try {
            cursorQuery.moveToFirst();
            return cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
        } finally {
            cursorQuery.close();
        }
    }

    public static void Suddo(Map map, h1.c cVar) throws IOException {
        if (!map.containsKey(HttpHeaders.IF_MATCH) && !map.containsKey(HttpHeaders.RANGE)) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    ((h1.d) cVar).f25399Sudif.addHeader(str, (String) it.next());
                }
            }
            return;
        }
        throw new IOException("If-Match and Range only can be handle by internal!");
    }
}
