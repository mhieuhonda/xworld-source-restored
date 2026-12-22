package tech.sud.runtime.component.file;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.work.d;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.json.internal.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class SQLiteDBHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Integer, SQLiteDatabase> f46317a = new HashMap(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f46318b = 0;

    public static void addColumn(int i10, String str, String str2) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.execSQL("alter table " + str + " add " + str2 + " ");
    }

    public static void clear() {
        Iterator<Map.Entry<Integer, SQLiteDatabase>> it = f46317a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().close();
        }
        f46317a.clear();
    }

    public static void close(int i10) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.close();
        f46317a.remove(Integer.valueOf(i10));
    }

    public static boolean columnExists(int i10, String str, String str2) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        boolean z10 = false;
        if (sQLiteDatabase == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query(str, new String[]{str2}, null, null, null, null, null);
                if (cursorQuery != null) {
                    if (cursorQuery.getColumnIndex(str2) >= 0) {
                        z10 = true;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return z10;
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } finally {
        }
    }

    public static long count(int i10, String str, String str2) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return -1L;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) " + (str2.isEmpty() ? "" : "where id=".concat(str2)), null);
            return (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) ? 0L : cursorRawQuery.getInt(0);
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    public static int execSQL(int i10, String str) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return -1;
        }
        try {
            sQLiteDatabase.execSQL(str);
            return 0;
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    public static String getPrimaryKey(int i10, String str) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        String columnName = "";
        if (sQLiteDatabase == null) {
            return "";
        }
        try {
            cursorQuery = sQLiteDatabase.query(str, null, null, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() >= 0) {
                        cursorQuery.moveToFirst();
                        columnName = cursorQuery.getColumnName(0);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return columnName;
        } catch (Throwable th4) {
            th2 = th4;
            cursorQuery = null;
        }
    }

    public static int getVersion(int i10) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return -1;
        }
        return sQLiteDatabase.getVersion();
    }

    public static int open(String str) {
        int i10 = f46318b + 1;
        f46318b = i10;
        if (!f46317a.containsKey(Integer.valueOf(i10))) {
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(str, (SQLiteDatabase.CursorFactory) null);
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                return -1;
            }
            f46317a.put(Integer.valueOf(i10), sQLiteDatabaseOpenOrCreateDatabase);
        }
        return i10;
    }

    public static String query(int i10, String str, String str2, String str3, boolean z10) {
        return query2(i10, str, null, str2 + "=" + str3);
    }

    public static String query2(int i10, String str, String str2, String str3) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        String str4 = "";
        if (sQLiteDatabase == null) {
            return "";
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = str2.isEmpty() ? sQLiteDatabase.query(false, str, null, str3, null, null, null, null, null) : sQLiteDatabase.query(false, str, new String[]{str2}, str3, null, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String str5 = "[";
                do {
                    String str6 = str5 + "{";
                    for (int i11 = 0; i11 < cursorQuery.getColumnCount(); i11++) {
                        if (i11 > 0) {
                            str6 = str6 + ",";
                        }
                        str6 = str6 + '\"' + cursorQuery.getColumnName(i11) + '\"' + b.COLON + cursorQuery.getString(i11);
                    }
                    str5 = str6 + "},";
                } while (cursorQuery.moveToNext());
                str4 = str5.substring(0, str5.length() - 1) + b.END_LIST;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return str4;
        } finally {
        }
    }

    public static void setVersion(int i10, int i11) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.setVersion(i11);
    }

    public static String sqliteStorageQueryItem(int i10, String str) throws Throwable {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        Cursor cursor = null;
        string = null;
        String string = null;
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToNext()) {
                        string = cursorRawQuery.getString(0);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return string;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String sqliteStorageQueryList(int i10, String str, String str2) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        if (sQLiteDatabase == null) {
            return "";
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("limitSize", d.MAX_DATA_BYTES);
                File file = new File(str);
                jSONObject.put("currentSize", file.exists() ? file.length() / 1024 : 2L);
                JSONArray jSONArray = new JSONArray();
                cursorRawQuery = sQLiteDatabase.rawQuery(str2, null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        jSONArray.put(cursorRawQuery.getString(0));
                    }
                }
                jSONObject.put(UserMetadata.KEYDATA_FILENAME, jSONArray);
                String string = jSONObject.toString();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return string;
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return "";
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    public static boolean tableExists(int i10, String str) {
        SQLiteDatabase sQLiteDatabase = f46317a.get(Integer.valueOf(i10));
        boolean z10 = false;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select DISTINCT tbl_name from sqlite_master where tbl_name = '" + str + "'", null);
            if (cursorRawQuery != null) {
                if (cursorRawQuery.getCount() >= 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }
}
