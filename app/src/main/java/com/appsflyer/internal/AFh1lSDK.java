package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1lSDK extends AFh1sSDK {
    private final AFd1pSDK AFInAppEventParameterName;

    public AFh1lSDK(Runnable runnable, AFd1pSDK aFd1pSDK) {
        super(TapjoyConstants.TJC_STORE, "samsung", runnable);
        this.AFInAppEventParameterName = aFd1pSDK;
    }

    @Override // com.appsflyer.internal.AFh1mSDK
    public final void valueOf(Context context) {
        AFInAppEventParameterName(this.AFInAppEventParameterName.values(), new AFc1hSDK<Map<String, Object>>(context, this.AFInAppEventParameterName, "com.sec.android.app.samsungapps.referrer", "FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901") { // from class: com.appsflyer.internal.AFh1lSDK.4
            private static void AFKeystoreWrapper(String str, Map<String, Object> map, Cursor cursor) {
                String string;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
                    return;
                }
                map.put(str, string);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.appsflyer.internal.AFc1hSDK
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> values() {
                String string;
                Cursor cursorQuery = null;
                try {
                    try {
                        ContentResolver contentResolver = this.valueOf.getContentResolver();
                        StringBuilder sb2 = new StringBuilder(xd.j.SCHEME);
                        sb2.append(this.AFInAppEventParameterName);
                        cursorQuery = contentResolver.query(Uri.parse(sb2.toString()), null, null, null, null);
                        if (cursorQuery == null) {
                            AFh1lSDK.this.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
                        } else if (cursorQuery.moveToFirst()) {
                            AFh1lSDK.this.AFKeystoreWrapper.put("response", "OK");
                            AFKeystoreWrapper(TapjoyConstants.TJC_REFERRER, AFh1lSDK.this.AFKeystoreWrapper, cursorQuery);
                            values("click_ts", AFh1lSDK.this.AFKeystoreWrapper, cursorQuery);
                            values("install_begin_ts", AFh1lSDK.this.AFKeystoreWrapper, cursorQuery);
                            values("install_end_ts", AFh1lSDK.this.AFKeystoreWrapper, cursorQuery);
                            AFKeystoreWrapper("organic_keywords", AFh1lSDK.this.AFKeystoreWrapper, cursorQuery);
                            AFKeystoreWrapper("attr_type", AFh1lSDK.this.AFKeystoreWrapper, cursorQuery);
                            HashMap map = new HashMap();
                            int columnIndex = cursorQuery.getColumnIndex("instant");
                            if (columnIndex != -1 && (string = cursorQuery.getString(columnIndex)) != null) {
                                map.put("instant", Boolean.valueOf(Boolean.parseBoolean(string)));
                            }
                            values("click_server_ts", map, cursorQuery);
                            values("install_begin_server_ts", map, cursorQuery);
                            AFKeystoreWrapper("install_version", map, cursorQuery);
                            if (!map.isEmpty()) {
                                AFh1lSDK.this.AFKeystoreWrapper.put("custom", map);
                            }
                        } else {
                            AFh1lSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        }
                    } catch (Exception e10) {
                        AFh1lSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e10.getMessage(), e10, false, true);
                        if (0 != 0) {
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    String str = ((PackageItemInfo) this.valueOf.getPackageManager().resolveContentProvider(this.AFInAppEventParameterName, 128)).packageName;
                    AFh1lSDK.this.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1rSDK.AFKeystoreWrapper(this.valueOf, str)));
                    AFh1lSDK.this.AFKeystoreWrapper.put("api_ver_name", AFb1rSDK.values(this.valueOf, str));
                    AFh1lSDK.this.AFInAppEventParameterName();
                    return AFh1lSDK.this.AFKeystoreWrapper;
                } catch (Throwable th2) {
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    throw th2;
                }
            }

            private static void values(String str, Map<String, Object> map, Cursor cursor) {
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1) {
                    return;
                }
                long j10 = cursor.getLong(columnIndex);
                if (j10 == 0) {
                    return;
                }
                map.put(str, Long.valueOf(j10));
            }
        });
    }
}
