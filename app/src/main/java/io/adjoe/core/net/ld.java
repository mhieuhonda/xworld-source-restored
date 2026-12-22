package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class ld implements n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final me f26306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26308c;

    public ld(me sentryDataProvider, String sentryLogLevel, String platform) {
        Intrinsics.checkNotNullParameter(sentryDataProvider, "sentryDataProvider");
        Intrinsics.checkNotNullParameter(sentryLogLevel, "sentryLogLevel");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.f26306a = sentryDataProvider;
        this.f26307b = sentryLogLevel;
        this.f26308c = platform;
    }

    @Override // io.adjoe.core.net.n6
    public final ld a() {
        return this;
    }

    public final void a(String tag, String message, Throwable th2, o6 severity, HashMap map) {
        Map extraTags;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        String str = this.f26307b;
        if (str == null || str.length() == 0) {
            return;
        }
        if (map != null) {
            map.put("tag", tag);
        }
        qe qeVar = new qe(this.f26306a, severity, new ve(message), th2, this.f26308c);
        if (map == null || (extraTags = kotlin.collections.c1.toMap(map)) == null) {
            extraTags = kotlin.collections.c1.emptyMap();
        }
        Intrinsics.checkNotNullParameter(extraTags, "extraTags");
        qeVar.f26501h.putAll(extraTags);
        c1 c1VarB = z3.b();
        c1VarB.getClass();
        try {
            JSONObject jSONObjectA = qeVar.a();
            HashMap mapA = c1VarB.a(z3.a(), (r5) null);
            String string = jSONObjectA.toString();
            w5 w5Var = new w5("POST", "v1/frontend-error/sentry", mapA, null);
            w5Var.f26663c = string;
            c1VarB.b(w5Var, true, new g1());
        } catch (Exception unused) {
            ((JoeLogger) e7.f26033a.getValue()).error("Failed to send Sentry even").withTag(c1.f25927n).log();
        }
    }

    @Override // io.adjoe.core.net.n6
    public final void a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        o6 severity = o6.f26381b;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        a(tag, message, null, severity, null);
    }

    @Override // io.adjoe.core.net.n6
    public final s5 a(p6 loggerFields) {
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        return new s5(this, loggerFields);
    }
}
