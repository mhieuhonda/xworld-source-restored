package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f26601b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o6 f26603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f26605f;

    public u4(String str) {
        this.f26600a = str;
        LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
        this.f26602c = System.currentTimeMillis();
        this.f26603d = o6.f26381b;
        this.f26605f = new Exception("Error Report: ".concat(str));
    }

    public final void a() {
        try {
            n6 n6Var = (n6) ((te) z3.P.getValue()).f26591a.get();
            if (n6Var == null) {
                ((JoeLogger) e7.f26033a.getValue()).error("Error Report: " + this.f26604e).withTag(f7.f26079u).withError(this.f26605f).log();
                return;
            }
            s5 s5VarA = n6Var.a(new p6(this.f26601b).a("report.timestamp", io.adjoe.sdk.internal.o.a(this.f26602c)).a("report.severity", this.f26603d.toString()));
            String tag = this.f26600a;
            String message = "Error Report: " + this.f26604e;
            Throwable th2 = this.f26605f;
            o6 severity = this.f26603d;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(severity, "severity");
            s5VarA.f26558b.a(tag, message, th2, severity, s5VarA.f26557a.f26405a);
        } catch (Exception unused) {
        }
    }
}
