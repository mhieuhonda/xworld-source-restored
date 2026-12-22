package com.sensorsdata.analytics.android.sdk.data.adapter;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
abstract class DataOperation {
    String TAG = "EventDataOperation";
    ContentResolver contentResolver;
    private final Context mContext;
    private File mDatabaseFile;

    public DataOperation(Context context) {
        this.mContext = context;
        this.contentResolver = context.getContentResolver();
    }

    private boolean belowMemThreshold() {
        if (this.mDatabaseFile == null) {
            this.mDatabaseFile = this.mContext.getDatabasePath(DbParams.DATABASE_NAME);
        }
        return this.mDatabaseFile.exists() && this.mDatabaseFile.length() >= getMaxCacheSize(this.mContext);
    }

    private String buildIds(JSONArray jSONArray) throws JSONException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                sb2.append(jSONArray.get(i10));
                sb2.append(",");
            }
            sb2.replace(sb2.length() - 1, sb2.length(), "");
        }
        sb2.append(")");
        return sb2.toString();
    }

    private long getMaxCacheSize(Context context) {
        try {
            return SensorsDataAPI.sharedInstance(context).getMaxCacheSize();
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
            return 33554432L;
        }
    }

    public void deleteData(Uri uri, String str) {
        try {
            if (!"DB_DELETE_ALL".equals(str)) {
                this.contentResolver.delete(uri, "_id <= ?", new String[]{str});
            } else {
                SALog.i(this.TAG, "deleteData DB_DELETE_ALL");
                this.contentResolver.delete(uri, null, null);
            }
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }

    public int deleteDataLowMemory(Uri uri) {
        if (belowMemThreshold()) {
            SALog.i(this.TAG, "There is not enough space left on the device to store events, so will delete 100 oldest events");
            String[] strArrQueryData = queryData(uri, 100);
            if (strArrQueryData == null) {
                return -2;
            }
            deleteData(uri, strArrQueryData[0]);
            if (queryDataCount(uri, 2) <= 0) {
                return -2;
            }
        }
        return 0;
    }

    public String getFirstRowId(Uri uri, String str) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.contentResolver.query(uri, new String[]{"_id"}, "is_instant_event=?", new String[]{str}, "created_at ASC LIMIT 1");
            } catch (Exception e10) {
                SALog.printStackTrace(e10);
                if (cursorQuery == null) {
                    return "";
                }
            }
            if (cursorQuery != null) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_id"));
                cursorQuery.close();
                return string;
            }
            if (cursorQuery == null) {
                return "";
            }
            cursorQuery.close();
            return "";
        } finally {
        }
    }

    public abstract int insertData(Uri uri, ContentValues contentValues);

    public abstract int insertData(Uri uri, JSONObject jSONObject);

    public String parseData(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            int iLastIndexOf = str.lastIndexOf("\t");
            if (iLastIndexOf <= -1) {
                return str;
            }
            String strReplaceFirst = str.substring(iLastIndexOf).replaceFirst("\t", "");
            str = str.substring(0, iLastIndexOf);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strReplaceFirst)) {
                if (strReplaceFirst.equals(String.valueOf(str.hashCode()))) {
                    return str;
                }
            }
            return "";
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
            return str;
        }
    }

    public abstract String[] queryData(Uri uri, int i10);

    public abstract String[] queryData(Uri uri, boolean z10, int i10);

    public int queryDataCount(Uri uri, int i10) {
        String[] strArr = i10 != 0 ? i10 != 1 ? null : new String[]{"1"} : new String[]{AppEventsConstants.EVENT_PARAM_VALUE_NO};
        return strArr != null ? queryDataCount(uri, new String[]{"_id"}, "is_instant_event=?", strArr, null) : queryDataCount(uri, new String[]{"_id"}, null, null, null);
    }

    public void deleteData(Uri uri, JSONArray jSONArray) {
        try {
            SALog.i(this.TAG, "deleteData ids = " + jSONArray);
            this.mContext.getContentResolver().delete(uri, "_id in " + buildIds(jSONArray), null);
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }

    public int queryDataCount(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.contentResolver.query(uri, strArr, str, strArr2, str2);
            } catch (Exception e10) {
                SALog.printStackTrace(e10);
                if (cursorQuery == null) {
                    return 0;
                }
            }
            if (cursorQuery != null) {
                int count = cursorQuery.getCount();
                cursorQuery.close();
                return count;
            }
            if (cursorQuery == null) {
                return 0;
            }
            cursorQuery.close();
            return 0;
        } finally {
        }
    }
}
