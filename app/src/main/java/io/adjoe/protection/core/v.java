package io.adjoe.protection.core;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27483c;

    public v(String str, long j10) {
        super(str, j10);
        this.f27483c = true;
    }

    @Override // io.adjoe.protection.core.x
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appName", this.f27490a);
        jSONObject.put("lastUsedUnix", this.f27491b);
        jSONObject.put("isIterruptiveNotification", this.f27483c);
        return jSONObject;
    }

    @Override // io.adjoe.protection.core.x
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v.class == obj.getClass() && super.equals(obj) && this.f27483c == ((v) obj).f27483c;
    }

    @Override // io.adjoe.protection.core.x
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.f27483c));
    }
}
