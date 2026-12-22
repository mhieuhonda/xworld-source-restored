package pro.xworld.app.net.base;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;

/* JADX INFO: loaded from: classes7.dex */
public interface ResultParse<T> {
    T parse(JsonElement jsonElement) throws JsonParseException;

    T parse(String str) throws JsonParseException;
}
