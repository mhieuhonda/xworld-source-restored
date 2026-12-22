package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import junit.framework.AssertionFailedError;
import junit.framework.f;
import junit.framework.g;
import junit.framework.i;
import junit.framework.j;
import junit.framework.k;
import org.junit.runner.Description;
import org.junit.runner.h;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.notification.Failure;
import zi.d;

/* JADX INFO: loaded from: classes7.dex */
public class b extends h implements zi.b, zi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile f f36350a;

    /* JADX INFO: renamed from: org.junit.internal.runners.b$b, reason: collision with other inner class name */
    public static final class C0510b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final aj.b f36351a;

        public final Description a(f fVar) {
            return fVar instanceof org.junit.runner.b ? ((org.junit.runner.b) fVar).getDescription() : Description.createTestDescription(b(fVar), c(fVar));
        }

        @Override // junit.framework.i
        public void addError(f fVar, Throwable th2) {
            this.f36351a.fireTestFailure(new Failure(a(fVar), th2));
        }

        @Override // junit.framework.i
        public void addFailure(f fVar, AssertionFailedError assertionFailedError) {
            addError(fVar, assertionFailedError);
        }

        public final Class b(f fVar) {
            return fVar.getClass();
        }

        public final String c(f fVar) {
            return fVar instanceof g ? ((g) fVar).getName() : fVar.toString();
        }

        @Override // junit.framework.i
        public void endTest(f fVar) {
            this.f36351a.fireTestFinished(a(fVar));
        }

        @Override // junit.framework.i
        public void startTest(f fVar) {
            this.f36351a.fireTestStarted(a(fVar));
        }

        public C0510b(aj.b bVar) {
            this.f36351a = bVar;
        }
    }

    public b(Class<?> cls) {
        this(new k(cls.asSubclass(g.class)));
    }

    public static String a(k kVar) {
        int iCountTestCases = kVar.countTestCases();
        return String.format("TestSuite with %s tests%s", Integer.valueOf(iCountTestCases), iCountTestCases == 0 ? "" : String.format(" [example: %s]", kVar.testAt(0)));
    }

    public static Annotation[] b(g gVar) {
        try {
            return gVar.getClass().getMethod(gVar.getName(), null).getDeclaredAnnotations();
        } catch (NoSuchMethodException | SecurityException unused) {
            return new Annotation[0];
        }
    }

    private f c() {
        return this.f36350a;
    }

    public static Description d(f fVar) {
        if (fVar instanceof g) {
            g gVar = (g) fVar;
            return Description.createTestDescription(gVar.getClass(), gVar.getName(), b(gVar));
        }
        if (!(fVar instanceof k)) {
            return fVar instanceof org.junit.runner.b ? ((org.junit.runner.b) fVar).getDescription() : fVar instanceof junit.extensions.a ? d(((junit.extensions.a) fVar).getTest()) : Description.createSuiteDescription(fVar.getClass());
        }
        k kVar = (k) fVar;
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(kVar.getName() == null ? a(kVar) : kVar.getName(), new Annotation[0]);
        int iTestCount = kVar.testCount();
        for (int i10 = 0; i10 < iTestCount; i10++) {
            descriptionCreateSuiteDescription.addChild(d(kVar.testAt(i10)));
        }
        return descriptionCreateSuiteDescription;
    }

    public i createAdaptingListener(aj.b bVar) {
        return new C0510b(bVar);
    }

    public final void e(f fVar) {
        this.f36350a = fVar;
    }

    @Override // zi.b
    public void filter(zi.a aVar) throws NoTestsRemainException {
        if (c() instanceof zi.b) {
            ((zi.b) c()).filter(aVar);
            return;
        }
        if (c() instanceof k) {
            k kVar = (k) c();
            k kVar2 = new k(kVar.getName());
            int iTestCount = kVar.testCount();
            for (int i10 = 0; i10 < iTestCount; i10++) {
                f fVarTestAt = kVar.testAt(i10);
                if (aVar.shouldRun(d(fVarTestAt))) {
                    kVar2.addTest(fVarTestAt);
                }
            }
            e(kVar2);
            if (kVar2.testCount() == 0) {
                throw new NoTestsRemainException();
            }
        }
    }

    @Override // org.junit.runner.h, org.junit.runner.b
    public Description getDescription() {
        return d(c());
    }

    @Override // org.junit.runner.h
    public void run(aj.b bVar) {
        j jVar = new j();
        jVar.addListener(createAdaptingListener(bVar));
        c().run(jVar);
    }

    @Override // zi.c
    public void sort(d dVar) {
        if (c() instanceof zi.c) {
            ((zi.c) c()).sort(dVar);
        }
    }

    public b(f fVar) {
        e(fVar);
    }
}
