package com.tapjoy.internal;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public class t0 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringWriter f23184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f23185b;

    public t0() {
        StringWriter stringWriter = new StringWriter();
        this.f23184a = stringWriter;
        this.f23185b = new f1(stringWriter);
    }

    public static String a(Object obj) {
        StringWriter stringWriter = new StringWriter();
        f1 f1Var = new f1(stringWriter);
        try {
            f1Var.a(obj);
            try {
                f1Var.flush();
                return stringWriter.toString();
            } catch (IOException e10) {
                a.a(e10);
                throw null;
            }
        } catch (IOException e11) {
            a.a(e11);
            throw null;
        }
    }

    public t0 b() {
        try {
            this.f23185b.g();
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public String toString() {
        try {
            this.f23185b.f22645a.flush();
            return this.f23184a.toString();
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public t0 b(String str) {
        try {
            this.f23185b.d(str);
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    @Override // com.tapjoy.internal.x0
    public void a(Writer writer) {
        try {
            this.f23185b.f22645a.flush();
            writer.write(this.f23184a.toString());
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public t0 a() {
        try {
            this.f23185b.e();
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public t0 a(String str) {
        try {
            this.f23185b.b(str);
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public t0 a(x0 x0Var) {
        try {
            f1 f1Var = this.f23185b;
            f1Var.a(false);
            x0Var.a(f1Var.f22645a);
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public t0 a(long j10) {
        try {
            f1 f1Var = this.f23185b;
            f1Var.a(false);
            f1Var.f22645a.write(Long.toString(j10));
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }

    public t0 a(Number number) {
        try {
            this.f23185b.a(number);
            return this;
        } catch (IOException e10) {
            a.a(e10);
            throw null;
        }
    }
}
