package com.vk.id.internal.auth.app;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static final int a(JSONObject jSONObject, String str, int i10) {
        return jSONObject.has(str) ? jSONObject.getInt(str) : i10;
    }
}
