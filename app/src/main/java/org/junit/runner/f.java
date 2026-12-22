package org.junit.runner;

import java.util.Comparator;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    public static class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f36367a;

        public a(h hVar) {
            this.f36367a = hVar;
        }

        @Override // org.junit.runner.f
        public h getRunner() {
            return this.f36367a;
        }
    }

    public static f aClass(Class<?> cls) {
        return new vi.a(cls);
    }

    public static f classWithoutSuiteMethod(Class<?> cls) {
        return new vi.a(cls, false);
    }

    public static f classes(org.junit.runner.a aVar, Class<?>... clsArr) {
        try {
            return runner(aVar.getSuite(new ui.a(true), clsArr));
        } catch (InitializationError unused) {
            throw new RuntimeException("Bug in saff's brain: Suite constructor, called as above, should always complete");
        }
    }

    public static f errorReport(Class<?> cls, Throwable th2) {
        return runner(new org.junit.internal.runners.a(cls, th2));
    }

    public static f method(Class<?> cls, String str) {
        return aClass(cls).filterWith(Description.createTestDescription(cls, str));
    }

    public static f runner(h hVar) {
        return new a(hVar);
    }

    public f filterWith(zi.a aVar) {
        return new vi.b(this, aVar);
    }

    public abstract h getRunner();

    public f sortWith(Comparator<Description> comparator) {
        return new vi.c(this, comparator);
    }

    public f filterWith(Description description) {
        return filterWith(zi.a.matchMethodDescription(description));
    }

    public static f classes(Class<?>... clsArr) {
        return classes(e.a(), clsArr);
    }
}
