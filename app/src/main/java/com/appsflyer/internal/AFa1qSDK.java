package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AFa1qSDK {
    public static Map<String, Object> AFInAppEventParameterName(@NonNull JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objAFInAppEventParameterName = jSONObject.get(next);
            if (objAFInAppEventParameterName instanceof JSONArray) {
                objAFInAppEventParameterName = AFKeystoreWrapper((JSONArray) objAFInAppEventParameterName);
            } else if (objAFInAppEventParameterName instanceof JSONObject) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONObject) objAFInAppEventParameterName);
            }
            map.put(next, objAFInAppEventParameterName);
        }
        return map;
    }

    public static JSONObject AFInAppEventType(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), valueOf(entry.getValue()));
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    private static List<Object> AFKeystoreWrapper(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object objAFInAppEventParameterName = jSONArray.get(i10);
            if (objAFInAppEventParameterName instanceof JSONArray) {
                objAFInAppEventParameterName = AFKeystoreWrapper((JSONArray) objAFInAppEventParameterName);
            } else if (objAFInAppEventParameterName instanceof JSONObject) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONObject) objAFInAppEventParameterName);
            }
            arrayList.add(objAFInAppEventParameterName);
        }
        return arrayList;
    }

    private static Object valueOf(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(valueOf(it.next()));
                }
                return jSONArray;
            }
            if (!obj.getClass().isArray()) {
                return obj instanceof Map ? AFInAppEventType((Map<String, ?>) obj) : ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) ? obj : obj.toString();
            }
            int length = Array.getLength(obj);
            JSONArray jSONArray2 = new JSONArray();
            for (int i10 = 0; i10 < length; i10++) {
                jSONArray2.put(valueOf(Array.get(obj, i10)));
            }
            return jSONArray2;
        } catch (Exception unused) {
            return JSONObject.NULL;
        }
    }

    public static JSONObject AFInAppEventType(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static AFg1xSDK AFInAppEventParameterName(Context context) {
        if (context instanceof Activity) {
            return AFg1xSDK.activity;
        }
        if (context instanceof Application) {
            return AFg1xSDK.application;
        }
        return AFg1xSDK.other;
    }
}
