package com.vk.id.test;

import com.google.gson.Gson;
import fe.d1;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Call {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23789b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Gson f23787c = new Gson();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public e(@NotNull Object obj) {
        this.f23788a = obj;
    }

    @Override // okhttp3.Call
    public void cancel() {
    }

    @Override // okhttp3.Call
    public void enqueue(@NotNull Callback responseCallback) throws IOException {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        responseCallback.onResponse(this, execute());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    @Override // okhttp3.Call
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response execute() {
        /*
            r4 = this;
            r0 = 1
            r4.f23789b = r0
            java.lang.Object r0 = r4.f23788a
            boolean r1 = kotlin.Result.m4925isFailureimpl(r0)
            r2 = 0
            if (r1 == 0) goto Ld
            r0 = r2
        Ld:
            if (r0 == 0) goto L32
            okhttp3.MediaType$Companion r1 = okhttp3.MediaType.INSTANCE
            java.lang.String r3 = "application/json; charset=utf-8"
            okhttp3.MediaType r1 = r1.get(r3)
            com.google.gson.Gson r3 = com.vk.id.test.e.f23787c
            java.lang.String r0 = r3.toJson(r0)
            okhttp3.ResponseBody$Companion r3 = okhttp3.ResponseBody.INSTANCE
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            okhttp3.ResponseBody r0 = r3.create(r0, r1)
            r1 = 200(0xc8, float:2.8E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r0 = kotlin.m.to(r0, r1)
            if (r0 != 0) goto L3c
        L32:
            r0 = 500(0x1f4, float:7.0E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.m.to(r2, r0)
        L3c:
            java.lang.Object r1 = r0.component1()
            okhttp3.ResponseBody r1 = (okhttp3.ResponseBody) r1
            java.lang.Object r0 = r0.component2()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            okhttp3.Response$Builder r2 = new okhttp3.Response$Builder
            r2.<init>()
            okhttp3.Response$Builder r1 = r2.body(r1)
            okhttp3.Request$Builder r2 = new okhttp3.Request$Builder
            r2.<init>()
            java.lang.String r3 = "https://vk.com"
            okhttp3.Request$Builder r2 = r2.url(r3)
            okhttp3.Request r2 = r2.build()
            okhttp3.Response$Builder r1 = r1.request(r2)
            okhttp3.Protocol r2 = okhttp3.Protocol.HTTP_2
            okhttp3.Response$Builder r1 = r1.protocol(r2)
            java.lang.String r2 = ""
            okhttp3.Response$Builder r1 = r1.message(r2)
            okhttp3.Response$Builder r0 = r1.code(r0)
            okhttp3.Response r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.test.e.execute():okhttp3.Response");
    }

    @Override // okhttp3.Call
    /* JADX INFO: renamed from: isCanceled */
    public boolean getCanceled() {
        return false;
    }

    @Override // okhttp3.Call
    public boolean isExecuted() {
        return this.f23789b;
    }

    @Override // okhttp3.Call
    @NotNull
    public Request request() {
        return new Request.Builder().build();
    }

    @Override // okhttp3.Call
    @NotNull
    public d1 timeout() {
        return d1.NONE;
    }

    @Override // okhttp3.Call
    @NotNull
    public Call clone() {
        return new e(this.f23788a);
    }
}
