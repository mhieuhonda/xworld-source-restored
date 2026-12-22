package io.adjoe.core.net;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class kg {
    public static JSONObject a(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value instanceof Map) {
                jSONObject.put(strValueOf, a((Map) value));
            } else if (value instanceof List) {
                jSONObject.put(strValueOf, a((Collection) value));
            } else if (value instanceof m6) {
                jSONObject.put(strValueOf, ((m6) value).a());
            } else if (value instanceof JSONObject ? true : value instanceof JSONArray) {
                jSONObject.put(strValueOf, value);
            } else if (value instanceof Integer) {
                jSONObject.put(strValueOf, ((Number) value).intValue());
            } else if (value instanceof Long) {
                jSONObject.put(strValueOf, ((Number) value).longValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(strValueOf, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                jSONObject.put(strValueOf, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                jSONObject.put(strValueOf, ((Number) value).doubleValue());
            } else {
                jSONObject.put(strValueOf, String.valueOf(value));
            }
        }
        return jSONObject;
    }

    public static JSONArray a(Collection c10) throws JSONException {
        Intrinsics.checkNotNullParameter(c10, "c");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : c10) {
            if (obj instanceof Map) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                jSONArray.put(a((Map) obj));
            } else if (obj instanceof Collection) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                jSONArray.put(a((Collection) obj));
            } else if (obj instanceof m6) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.adjoe.sdk.internal.sentry.JSONSerializableObject");
                jSONArray.put(((m6) obj).a());
            } else if (obj instanceof JSONObject ? true : obj instanceof JSONArray) {
                jSONArray.put(obj);
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else {
                jSONArray.put(String.valueOf(obj));
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.lang.String r7) {
        /*
            java.lang.String r0 = "fqPackageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "java"
            r1 = 0
            r2 = 2
            r3 = 0
            boolean r0 = kotlin.text.z.startsWith$default(r7, r0, r1, r2, r3)
            r4 = 1
            if (r0 != 0) goto La5
            java.lang.String r0 = "android"
            boolean r0 = kotlin.text.z.startsWith$default(r7, r0, r1, r2, r3)
            if (r0 == 0) goto L1b
            goto La5
        L1b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r0 < r5) goto L26
            java.lang.String r0 = s6.j.a()
            goto L50
        L26:
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L3e
            java.lang.String r5 = "currentProcessName"
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r5, r3)     // Catch: java.lang.Exception -> L3e
            java.lang.Object r0 = r0.invoke(r3, r3)     // Catch: java.lang.Exception -> L3e
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)     // Catch: java.lang.Exception -> L3e
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L3e
            goto L50
        L3e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "PID"
            r0.<init>(r5)
            int r5 = android.os.Process.myPid()
            r0.append(r5)
            java.lang.String r0 = r0.toString()
        L50:
            if (r0 != 0) goto L53
            goto L98
        L53:
            kotlin.text.Regex r5 = new kotlin.text.Regex
            java.lang.String r6 = ":"
            r5.<init>(r6)
            java.util.List r0 = r5.split(r0, r1)
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L89
            int r5 = r0.size()
            java.util.ListIterator r5 = r0.listIterator(r5)
        L6c:
            boolean r6 = r5.hasPrevious()
            if (r6 == 0) goto L89
            java.lang.Object r6 = r5.previous()
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            if (r6 != 0) goto L7f
            goto L6c
        L7f:
            int r5 = r5.nextIndex()
            int r5 = r5 + r4
            java.util.List r0 = kotlin.collections.p0.take(r0, r5)
            goto L8d
        L89:
            java.util.List r0 = kotlin.collections.f0.emptyList()
        L8d:
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r5)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r5 = r0.length
            if (r5 != 0) goto L9a
        L98:
            r0 = r3
            goto L9c
        L9a:
            r0 = r0[r1]
        L9c:
            if (r0 != 0) goto L9f
            return r1
        L9f:
            boolean r7 = kotlin.text.e0.contains$default(r7, r0, r1, r2, r3)
            r7 = r7 ^ r4
            return r7
        La5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.kg.a(java.lang.String):boolean");
    }
}
