package io.adjoe.core.net;

import java.util.ArrayDeque;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class se implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f26566a;

    public se(Throwable t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        this.f26566a = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (t10 != null && !hashSet.contains(t10)) {
            this.f26566a.add(new re(t10));
            hashSet.add(t10);
            t10 = t10.getCause();
        }
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("values", kg.a(this.f26566a));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
