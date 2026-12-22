package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l6 {
    public static final Float a(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Float.valueOf((float) jSONObject.getDouble(key));
        } catch (Exception unused) {
            return null;
        }
    }
}
