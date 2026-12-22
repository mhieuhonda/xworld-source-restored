package io.adjoe.core.net;

import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class ze implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f26844a;

    public ze(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.f26844a = new ArrayDeque();
        for (StackTraceElement stackTraceElement : throwable.getStackTrace()) {
            ArrayDeque arrayDeque = this.f26844a;
            Intrinsics.checkNotNullExpressionValue(stackTraceElement, "get(...)");
            arrayDeque.push(new ye(stackTraceElement));
        }
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("frames", kg.a(this.f26844a));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
