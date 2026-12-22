package pro.xworld.app.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes8.dex */
public class j0 {
    public static boolean optBoolean(JsonObject jsonObject, String str, boolean z10) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsBoolean();
            } catch (Exception unused) {
            }
        }
        return z10;
    }

    public static double optDouble(JsonObject jsonObject, String str, double d10) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsDouble();
            } catch (Exception unused) {
            }
        }
        return d10;
    }

    public static float optFloat(JsonObject jsonObject, String str, float f10) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsFloat();
            } catch (Exception unused) {
            }
        }
        return f10;
    }

    public static int optInt(JsonObject jsonObject, String str, int i10) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsInt();
            } catch (Exception unused) {
            }
        }
        return i10;
    }

    public static JsonObject optJsonObject(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return null;
        }
        try {
            return jsonObject.get(str).getAsJsonObject();
        } catch (Exception unused) {
            return null;
        }
    }

    public static long optLong(JsonObject jsonObject, String str, long j10) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsLong();
            } catch (Exception unused) {
            }
        }
        return j10;
    }

    public static Number optNumber(JsonObject jsonObject, String str, Number number) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsNumber();
            } catch (Exception unused) {
            }
        }
        return number;
    }

    public static String optString(JsonObject jsonObject, String str, String str2) {
        if (jsonObject.has(str)) {
            try {
                return jsonObject.get(str).getAsString();
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public static String[] optStringArray(JsonObject jsonObject, String str) {
        if (!jsonObject.has(str)) {
            return null;
        }
        try {
            JsonArray asJsonArray = jsonObject.get(str).getAsJsonArray();
            String[] strArr = new String[asJsonArray.size()];
            for (int i10 = 0; i10 < asJsonArray.size(); i10++) {
                strArr[i10] = asJsonArray.get(i10).getAsString();
            }
            return strArr;
        } catch (Exception unused) {
            return null;
        }
    }
}
