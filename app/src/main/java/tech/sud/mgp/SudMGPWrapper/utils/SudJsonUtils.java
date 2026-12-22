package tech.sud.mgp.SudMGPWrapper.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: classes8.dex */
public class SudJsonUtils {

    public static class InnerClass {
        public static Gson gson = new GsonBuilder().disableHtmlEscaping().create();
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        try {
            return (T) getGson().fromJson(str, (Class) cls);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static Gson getGson() {
        return InnerClass.gson;
    }

    public static String toJson(Object obj) {
        return getGson().toJson(obj);
    }
}
