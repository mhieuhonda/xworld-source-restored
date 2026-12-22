package org.junit.runner;

import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: org.junit.runner.a$a, reason: collision with other inner class name */
    public class C0512a extends cj.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ cj.f f36362b;

        public C0512a(cj.f fVar) {
            this.f36362b = fVar;
        }

        @Override // cj.f
        public h runnerForClass(Class<?> cls) throws Throwable {
            return a.this.getRunner(this.f36362b, cls);
        }
    }

    public static a serial() {
        return new a();
    }

    public h getRunner(cj.f fVar, Class<?> cls) throws Throwable {
        return fVar.runnerForClass(cls);
    }

    public h getSuite(cj.f fVar, Class<?>[] clsArr) throws InitializationError {
        return new bj.c(new C0512a(fVar), clsArr);
    }
}
