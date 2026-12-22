package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class ye implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26767f;

    public ye(StackTraceElement stackTraceElement) {
        Intrinsics.checkNotNullParameter(stackTraceElement, "stackTraceElement");
        String methodName = stackTraceElement.getMethodName();
        Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
        this.f26762a = methodName;
        String className = stackTraceElement.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        this.f26763b = className;
        this.f26764c = stackTraceElement.getFileName();
        this.f26765d = stackTraceElement.getFileName();
        this.f26766e = stackTraceElement.getLineNumber();
        this.f26767f = !kg.a(className);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("function", this.f26762a).put("module", this.f26763b).put("filename", this.f26764c).put("abs_path", this.f26765d).put("lineno", this.f26766e).put("in_app", this.f26767f);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
