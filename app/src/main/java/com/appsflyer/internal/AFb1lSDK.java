package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.internal.AttributionIdentifiers;

/* JADX INFO: loaded from: classes3.dex */
final class AFb1lSDK extends AFc1hSDK<String> {
    public AFb1lSDK(Context context, AFd1pSDK aFd1pSDK) {
        super(context, aFd1pSDK, AttributionIdentifiers.ATTRIBUTION_ID_CONTENT_PROVIDER, "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFc1hSDK
    /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
    public String values() throws Throwable {
        Cursor cursor = null;
        try {
            ContentResolver contentResolver = this.valueOf.getContentResolver();
            StringBuilder sb2 = new StringBuilder(xd.j.SCHEME);
            sb2.append(this.AFInAppEventParameterName);
            Cursor cursorQuery = contentResolver.query(Uri.parse(sb2.toString()), new String[]{"aid"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("aid"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.appsflyer.internal.AFc1hSDK
    public final /* synthetic */ String AFInAppEventParameterName() {
        this.AFInAppEventType.AFInAppEventType().execute(this.values);
        return (String) super.AFInAppEventParameterName();
    }

    public final String AFKeystoreWrapper() {
        this.AFInAppEventType.AFInAppEventType().execute(this.values);
        return (String) super.AFInAppEventParameterName();
    }
}
