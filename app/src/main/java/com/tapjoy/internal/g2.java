package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n2 f22682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n2 f22683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j2 f22685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m2 f22686e;

    public g2(j2 j2Var, m2 m2Var, n2 n2Var, n2 n2Var2, boolean z10) {
        this.f22685d = j2Var;
        this.f22686e = m2Var;
        this.f22682a = n2Var;
        if (n2Var2 == null) {
            this.f22683b = n2.NONE;
        } else {
            this.f22683b = n2Var2;
        }
        this.f22684c = z10;
    }

    public boolean a() {
        return n2.NATIVE == this.f22682a;
    }

    public boolean b() {
        return n2.NATIVE == this.f22683b;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        h3.a(jSONObject, "impressionOwner", this.f22682a);
        h3.a(jSONObject, "mediaEventsOwner", this.f22683b);
        h3.a(jSONObject, "creativeType", this.f22685d);
        h3.a(jSONObject, "impressionType", this.f22686e);
        h3.a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.f22684c));
        return jSONObject;
    }

    public static g2 a(j2 j2Var, m2 m2Var, n2 n2Var, n2 n2Var2, boolean z10) {
        a.a((Object) j2Var, "CreativeType is null");
        a.a((Object) m2Var, "ImpressionType is null");
        a.a((Object) n2Var, "Impression owner is null");
        if (n2Var == n2.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (j2Var == j2.DEFINED_BY_JAVASCRIPT && n2Var == n2.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (m2Var == m2.DEFINED_BY_JAVASCRIPT && n2Var == n2.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new g2(j2Var, m2Var, n2Var, n2Var2, z10);
    }
}
