package com.sensorsdata.analytics.android.sdk.data.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class PersistentDataOperation extends DataOperation {
    public PersistentDataOperation(Context context) {
        super(context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int handleInsertUri(Uri uri, JSONObject jSONObject) {
        int i10;
        byte b10;
        byte b11;
        if (uri == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            String path = uri.getPath();
            if (TextUtils.isEmpty(path)) {
                return 0;
            }
            String strSubstring = path.substring(1);
            i10 = -1;
            try {
                switch (strSubstring.hashCode()) {
                    case -1437430111:
                        b10 = !strSubstring.equals(DbParams.TABLE_ACTIVITY_START_COUNT) ? (byte) -1 : (byte) 0;
                        break;
                    case -1436067305:
                        if (!strSubstring.equals(DbParams.PersistentName.LOGIN_ID)) {
                            b10 = -1;
                        } else {
                            b11 = 4;
                            b10 = b11;
                        }
                        break;
                    case -1173524450:
                        if (!strSubstring.equals(DbParams.TABLE_SESSION_INTERVAL_TIME)) {
                            b10 = -1;
                        } else {
                            b11 = 3;
                            b10 = b11;
                        }
                        break;
                    case -1109940413:
                        if (!strSubstring.equals(DbParams.TABLE_FIRST_PROCESS_START)) {
                            b10 = -1;
                        } else {
                            b11 = 6;
                            b10 = b11;
                        }
                        break;
                    case -456824111:
                        if (!strSubstring.equals(DbParams.PersistentName.PERSISTENT_LOGIN_ID_KEY)) {
                            b10 = -1;
                        } else {
                            b11 = 9;
                            b10 = b11;
                        }
                        break;
                    case -266152892:
                        if (!strSubstring.equals(DbParams.PersistentName.PERSISTENT_USER_ID)) {
                            b10 = -1;
                        } else {
                            b11 = 8;
                            b10 = b11;
                        }
                        break;
                    case 791585128:
                        if (!strSubstring.equals(DbParams.TABLE_APP_START_TIME)) {
                            b10 = -1;
                        } else {
                            b11 = 2;
                            b10 = b11;
                        }
                        break;
                    case 923005325:
                        b10 = !strSubstring.equals(DbParams.APP_EXIT_DATA) ? (byte) -1 : (byte) 1;
                        break;
                    case 947194773:
                        if (!strSubstring.equals(DbParams.PersistentName.REMOTE_CONFIG)) {
                            b10 = -1;
                        } else {
                            b11 = 7;
                            b10 = b11;
                        }
                        break;
                    case 1776312250:
                        if (!strSubstring.equals(DbParams.PUSH_ID_KEY)) {
                            b10 = -1;
                        } else {
                            b11 = 10;
                            b10 = b11;
                        }
                        break;
                    case 1964784692:
                        if (!strSubstring.equals(DbParams.PersistentName.SUB_PROCESS_FLUSH_DATA)) {
                            b10 = -1;
                        } else {
                            b11 = 5;
                            b10 = b11;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        contentValues.put(DbParams.TABLE_ACTIVITY_START_COUNT, Integer.valueOf(jSONObject.optInt("value")));
                        break;
                    case 1:
                        contentValues.put(DbParams.APP_EXIT_DATA, jSONObject.optString("value"));
                        break;
                    case 2:
                        contentValues.put(DbParams.TABLE_APP_START_TIME, Long.valueOf(jSONObject.optLong("value")));
                        break;
                    case 3:
                        contentValues.put(DbParams.TABLE_SESSION_INTERVAL_TIME, Long.valueOf(jSONObject.optLong("value")));
                        break;
                    case 4:
                        contentValues.put(DbParams.PersistentName.LOGIN_ID, jSONObject.optString("value"));
                        break;
                    case 5:
                        contentValues.put(DbParams.PersistentName.SUB_PROCESS_FLUSH_DATA, Boolean.valueOf(jSONObject.optBoolean("value")));
                        break;
                    case 6:
                        contentValues.put(DbParams.TABLE_FIRST_PROCESS_START, Boolean.valueOf(jSONObject.optBoolean("value")));
                        break;
                    case 7:
                        contentValues.put(DbParams.PersistentName.REMOTE_CONFIG, jSONObject.optString("value"));
                        break;
                    case 8:
                        contentValues.put(DbParams.PersistentName.PERSISTENT_USER_ID, jSONObject.optString("value"));
                        break;
                    case 9:
                        contentValues.put(DbParams.PersistentName.PERSISTENT_LOGIN_ID_KEY, jSONObject.optString("value"));
                        break;
                    case 10:
                        contentValues.put(DbParams.PUSH_ID_KEY, jSONObject.optString(DbParams.PUSH_ID_KEY));
                        contentValues.put(DbParams.PUSH_ID_VALUE, jSONObject.optString(DbParams.PUSH_ID_VALUE));
                        break;
                    default:
                        return -1;
                }
                try {
                    this.contentResolver.insert(uri, contentValues);
                    return 0;
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
            i10 = -1;
        }
        SALog.printStackTrace(e);
        return i10;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String[] handleQueryUri(android.net.Uri r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.adapter.PersistentDataOperation.handleQueryUri(android.net.Uri):java.lang.String[]");
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public void deleteData(Uri uri, String str) {
        this.contentResolver.delete(uri.buildUpon().appendQueryParameter(DbParams.REMOVE_SP_KEY, str).build(), null, null);
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public int insertData(Uri uri, JSONObject jSONObject) {
        return handleInsertUri(uri, jSONObject);
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public String[] queryData(Uri uri, int i10) {
        return handleQueryUri(uri);
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public int insertData(Uri uri, ContentValues contentValues) {
        this.contentResolver.insert(uri, contentValues);
        return 0;
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public String[] queryData(Uri uri, boolean z10, int i10) {
        return handleQueryUri(uri);
    }
}
