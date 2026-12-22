package io.adjoe.protection.core;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f27490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final long f27491b;

    public x(String str, long j10) {
        this.f27490a = str;
        this.f27491b = j10;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appName", this.f27490a);
        jSONObject.put("lastUsedUnix", this.f27491b);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f27491b == xVar.f27491b && Objects.equals(this.f27490a, xVar.f27490a);
    }

    public int hashCode() {
        return Objects.hash(this.f27490a, Long.valueOf(this.f27491b));
    }
}
