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
public final class AFh1kSDK extends AFh1sSDK {
    private final AFd1pSDK AFInAppEventParameterName;

    public AFh1kSDK(Runnable runnable, AFd1pSDK aFd1pSDK) {
        super(TapjoyConstants.TJC_STORE, "huawei", runnable);
        this.AFInAppEventParameterName = aFd1pSDK;
    }

    @Override // com.appsflyer.internal.AFh1mSDK
    public final void valueOf(Context context) {
        AFInAppEventParameterName(this.AFInAppEventParameterName.values(), new AFc1hSDK<Map<String, Object>>(context, this.AFInAppEventParameterName, "com.huawei.appmarket.commondata", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F") { // from class: com.appsflyer.internal.AFh1kSDK.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.appsflyer.internal.AFc1hSDK
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> values() {
                String str = ((PackageItemInfo) this.valueOf.getPackageManager().resolveContentProvider(this.AFInAppEventParameterName, 128)).packageName;
                AFh1kSDK.this.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1rSDK.AFKeystoreWrapper(this.valueOf, str)));
                AFh1kSDK.this.AFKeystoreWrapper.put("api_ver_name", AFb1rSDK.values(this.valueOf, str));
                Cursor cursorQuery = null;
                try {
                    try {
                        ContentResolver contentResolver = this.valueOf.getContentResolver();
                        StringBuilder sb2 = new StringBuilder(xd.j.SCHEME);
                        sb2.append(this.AFInAppEventParameterName);
                        sb2.append("/item/5");
                        cursorQuery = contentResolver.query(Uri.parse(sb2.toString()), null, null, new String[]{this.valueOf.getPackageName()}, null);
                        if (cursorQuery == null) {
                            AFh1kSDK.this.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
                        } else if (cursorQuery.moveToFirst()) {
                            AFh1kSDK.this.AFKeystoreWrapper.put("response", "OK");
                            AFh1kSDK.this.AFKeystoreWrapper.put(TapjoyConstants.TJC_REFERRER, cursorQuery.getString(0));
                            AFh1kSDK.this.AFKeystoreWrapper.put("click_ts", Long.valueOf(cursorQuery.getLong(1)));
                            AFh1kSDK.this.AFKeystoreWrapper.put("install_end_ts", Long.valueOf(cursorQuery.getLong(2)));
                            if (cursorQuery.getColumnCount() > 3) {
                                AFh1kSDK.this.AFKeystoreWrapper.put("install_begin_ts", Long.valueOf(cursorQuery.getLong(3)));
                                HashMap map = new HashMap();
                                String string = cursorQuery.getString(4);
                                if (string != null) {
                                    map.put("track_id", string);
                                }
                                map.put("referrer_ex", cursorQuery.getString(5));
                                AFh1kSDK.this.AFKeystoreWrapper.put("huawei_custom", map);
                            }
                        } else {
                            AFh1kSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        }
                    } catch (Exception e10) {
                        AFh1kSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e10.getMessage(), e10, false, true);
                        if (0 != 0) {
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    AFh1kSDK.this.AFInAppEventParameterName();
                    return AFh1kSDK.this.AFKeystoreWrapper;
                } catch (Throwable th2) {
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    throw th2;
                }
            }
        });
    }
}
