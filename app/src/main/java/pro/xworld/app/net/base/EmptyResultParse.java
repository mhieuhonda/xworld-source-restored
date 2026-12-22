package pro.xworld.app.net.base;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;

/* JADX INFO: loaded from: classes7.dex */
public class EmptyResultParse implements ResultParse<EmptyResult> {
    @Override // pro.xworld.app.net.base.ResultParse
    public EmptyResult parse(JsonElement jsonElement) {
        return new EmptyResult();
    }

    @Override // pro.xworld.app.net.base.ResultParse
    public EmptyResult parse(String str) throws JsonParseException {
        return new EmptyResult();
    }
}
