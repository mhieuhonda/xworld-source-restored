package com.sensorsdata.analytics.android.sdk.util;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.exceptions.InvalidDataException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JSONUtils {
    private static void addIndentBlank(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                sb2.append('\t');
            } catch (Exception e10) {
                SALog.printStackTrace(e10);
                return;
            }
        }
    }

    public static JSONObject cloneJsonObject(JSONObject jSONObject) throws InvalidDataException {
        if (jSONObject == null) {
            return new JSONObject();
        }
        try {
            SADataHelper.assertPropertyTypes(jSONObject);
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Date) {
                    jSONObject2.put(next, new Date(((Date) obj).getTime()));
                }
            }
            return jSONObject2;
        } catch (JSONException unused) {
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0004, B:7:0x000c, B:8:0x0015, B:10:0x001b, B:18:0x0033, B:19:0x0036, B:35:0x006d, B:23:0x003e, B:24:0x0046, B:25:0x004a, B:27:0x004f, B:28:0x0058, B:31:0x005f, B:33:0x0068, B:34:0x006a, B:36:0x0071), top: B:40:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String formatJson(java.lang.String r10) {
        /*
            java.lang.String r0 = ""
            if (r10 == 0) goto L79
            boolean r1 = r0.equals(r10)     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto Lc
            goto L79
        Lc:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3a
            r1.<init>()     // Catch: java.lang.Exception -> L3a
            r2 = 0
            r3 = r2
            r4 = r3
            r5 = r4
        L15:
            int r6 = r10.length()     // Catch: java.lang.Exception -> L3a
            if (r2 >= r6) goto L71
            char r6 = r10.charAt(r2)     // Catch: java.lang.Exception -> L3a
            r7 = 34
            r8 = 92
            if (r6 == r7) goto L66
            r7 = 44
            r9 = 10
            if (r6 == r7) goto L58
            r3 = 123(0x7b, float:1.72E-43)
            if (r6 == r3) goto L4a
            r3 = 125(0x7d, float:1.75E-43)
            if (r6 == r3) goto L3c
            switch(r6) {
                case 91: goto L4a;
                case 92: goto L6d;
                case 93: goto L3c;
                default: goto L36;
            }     // Catch: java.lang.Exception -> L3a
        L36:
            r1.append(r6)     // Catch: java.lang.Exception -> L3a
            goto L6d
        L3a:
            r10 = move-exception
            goto L76
        L3c:
            if (r4 != 0) goto L46
            r1.append(r9)     // Catch: java.lang.Exception -> L3a
            int r5 = r5 + (-1)
            addIndentBlank(r1, r5)     // Catch: java.lang.Exception -> L3a
        L46:
            r1.append(r6)     // Catch: java.lang.Exception -> L3a
            goto L6d
        L4a:
            r1.append(r6)     // Catch: java.lang.Exception -> L3a
            if (r4 != 0) goto L6d
            r1.append(r9)     // Catch: java.lang.Exception -> L3a
            int r5 = r5 + 1
            addIndentBlank(r1, r5)     // Catch: java.lang.Exception -> L3a
            goto L6d
        L58:
            r1.append(r6)     // Catch: java.lang.Exception -> L3a
            if (r3 == r8) goto L6d
            if (r4 != 0) goto L6d
            r1.append(r9)     // Catch: java.lang.Exception -> L3a
            addIndentBlank(r1, r5)     // Catch: java.lang.Exception -> L3a
            goto L6d
        L66:
            if (r3 == r8) goto L6a
            r4 = r4 ^ 1
        L6a:
            r1.append(r6)     // Catch: java.lang.Exception -> L3a
        L6d:
            int r2 = r2 + 1
            r3 = r6
            goto L15
        L71:
            java.lang.String r10 = r1.toString()     // Catch: java.lang.Exception -> L3a
            return r10
        L76:
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r10)
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.util.JSONUtils.formatJson(java.lang.String):java.lang.String");
    }

    public static boolean isJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("{") && strTrim.endsWith("}")) {
            return true;
        }
        return strTrim.startsWith("[") && strTrim.endsWith("]");
    }

    public static Map<String, String> json2Map(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.optString(next));
        }
        return map;
    }

    public static void mergeDistinctProperty(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null || jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject2.has(next)) {
                    Object obj = jSONObject.get(next);
                    if (!(obj instanceof Date) || "$time".equals(next)) {
                        jSONObject2.put(next, obj);
                    } else {
                        jSONObject2.put(next, TimeUtils.formatDate((Date) obj, TimeUtils.SDK_LOCALE));
                    }
                }
            }
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }

    public static void mergeDuplicateProperty(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null || jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject2.has(next)) {
                    Object obj = jSONObject.get(next);
                    if (!(obj instanceof Date) || "$time".equals(next)) {
                        jSONObject2.put(next, obj);
                    } else {
                        jSONObject2.put(next, TimeUtils.formatDate((Date) obj, TimeUtils.SDK_LOCALE));
                    }
                }
            }
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
    }

    public static void mergeJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return;
        }
        if (jSONObject2 == null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (Exception e10) {
                SALog.printStackTrace(e10);
                return;
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (!(obj instanceof Date) || "$time".equals(next)) {
                jSONObject2.put(next, obj);
            } else {
                jSONObject2.put(next, TimeUtils.formatDate((Date) obj, TimeUtils.SDK_LOCALE));
            }
        }
    }

    public static JSONObject mergeSuperJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject2 == null) {
            return jSONObject;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!TextUtils.isEmpty(next) && next.equalsIgnoreCase(next2)) {
                        itKeys2.remove();
                    }
                }
            }
            mergeJSONObject(jSONObject, jSONObject2);
            return jSONObject2;
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
            return jSONObject2;
        }
    }

    public static String optionalStringKey(JSONObject jSONObject, String str) throws JSONException {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }
}
