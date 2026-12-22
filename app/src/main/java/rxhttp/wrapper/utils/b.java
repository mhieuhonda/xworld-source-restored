package rxhttp.wrapper.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static JsonObject a(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        List<String> excludeCacheKeys = rxhttp.c.getExcludeCacheKeys();
        if (excludeCacheKeys.isEmpty()) {
            return jsonObject;
        }
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            if (!excludeCacheKeys.contains(key)) {
                jsonObject2.add(key, entry.getValue());
            }
        }
        return jsonObject2;
    }

    public static <T> List<T> excludeCacheKey(List<T> list) {
        JsonObject jsonObjectA;
        if (list == null) {
            return null;
        }
        List<String> excludeCacheKeys = rxhttp.c.getExcludeCacheKeys();
        if (excludeCacheKeys.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (T t10 : list) {
            if (t10 instanceof ko.e) {
                if (!excludeCacheKeys.contains(((ko.e) t10).getKey())) {
                    arrayList.add(t10);
                }
            } else if (t10 instanceof Map) {
                Map<?, ?> mapExcludeCacheKey = excludeCacheKey((Map<?, ?>) t10);
                if (mapExcludeCacheKey != null && mapExcludeCacheKey.size() != 0) {
                    arrayList.add(t10);
                }
            } else if (!(t10 instanceof JsonObject) || ((jsonObjectA = a((JsonObject) t10)) != null && jsonObjectA.size() != 0)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static Map<?, ?> excludeCacheKey(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        List<String> excludeCacheKeys = rxhttp.c.getExcludeCacheKeys();
        if (excludeCacheKeys.isEmpty()) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            String string = entry.getKey().toString();
            if (!excludeCacheKeys.contains(string)) {
                linkedHashMap.put(string, entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
