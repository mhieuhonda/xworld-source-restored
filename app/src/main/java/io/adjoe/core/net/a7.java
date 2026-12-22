package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f25849a = f7.f26059a;

    public static Set a(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("EngagementSuppressed");
            if (jSONArrayOptJSONArray != null) {
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    hashSet.add(jSONArrayOptJSONArray.getString(i10));
                }
                return hashSet;
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Exception in parsing old Advance Rewarded Packages"), new LogTag[]{f25849a}, e10);
        }
        return Collections.EMPTY_SET;
    }
}
