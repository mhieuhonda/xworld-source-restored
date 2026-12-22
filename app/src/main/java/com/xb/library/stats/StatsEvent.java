package com.xb.library.stats;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class StatsEvent {
    private static Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
    private transient long ts = System.currentTimeMillis();

    public abstract String getEventName();

    public abstract String getModule();

    public JsonElement toJsonTree() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("module", getModule());
        jsonObject.addProperty("event", getEventName());
        jsonObject.addProperty("ts", Long.valueOf(this.ts));
        jsonObject.add("data", gson.toJsonTree(this));
        return jsonObject;
    }
}
