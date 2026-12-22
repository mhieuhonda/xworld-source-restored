package junit.framework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class j {
    protected List<h> fFailures = new ArrayList();
    protected List<h> fErrors = new ArrayList();
    protected List<i> fListeners = new ArrayList();
    protected int fRunTests = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29810a = false;

    public class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f29811a;

        public a(g gVar) {
            this.f29811a = gVar;
        }

        @Override // junit.framework.e
        public void protect() throws Throwable {
            this.f29811a.runBare();
        }
    }

    public final synchronized List a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.fListeners);
        return arrayList;
    }

    public synchronized void addError(f fVar, Throwable th2) {
        this.fErrors.add(new h(fVar, th2));
        Iterator it = a().iterator();
        while (it.hasNext()) {
            ((i) it.next()).addError(fVar, th2);
        }
    }

    public synchronized void addFailure(f fVar, AssertionFailedError assertionFailedError) {
        this.fFailures.add(new h(fVar, assertionFailedError));
        Iterator it = a().iterator();
        while (it.hasNext()) {
            ((i) it.next()).addFailure(fVar, assertionFailedError);
        }
    }

    public synchronized void addListener(i iVar) {
        this.fListeners.add(iVar);
    }

    public void endTest(f fVar) {
        Iterator it = a().iterator();
        while (it.hasNext()) {
            ((i) it.next()).endTest(fVar);
        }
    }

    public synchronized int errorCount() {
        return this.fErrors.size();
    }

    public synchronized Enumeration<h> errors() {
        return Collections.enumeration(this.fErrors);
    }

    public synchronized int failureCount() {
        return this.fFailures.size();
    }

    public synchronized Enumeration<h> failures() {
        return Collections.enumeration(this.fFailures);
    }

    public synchronized void removeListener(i iVar) {
        this.fListeners.remove(iVar);
    }

    public void run(g gVar) {
        startTest(gVar);
        runProtected(gVar, new a(gVar));
        endTest(gVar);
    }

    public synchronized int runCount() {
        return this.fRunTests;
    }

    public void runProtected(f fVar, e eVar) {
        try {
            eVar.protect();
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (AssertionFailedError e11) {
            addFailure(fVar, e11);
        } catch (Throwable th2) {
            addError(fVar, th2);
        }
    }

    public synchronized boolean shouldStop() {
        return this.f29810a;
    }

    public void startTest(f fVar) {
        int iCountTestCases = fVar.countTestCases();
        synchronized (this) {
            this.fRunTests += iCountTestCases;
        }
        Iterator it = a().iterator();
        while (it.hasNext()) {
            ((i) it.next()).startTest(fVar);
        }
    }

    public synchronized void stop() {
        this.f29810a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean wasSuccessful() {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.failureCount()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            int r0 = r1.errorCount()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        Lf:
            r0 = move-exception
            goto L14
        L11:
            r0 = 0
        L12:
            monitor-exit(r1)
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: junit.framework.j.wasSuccessful():boolean");
    }
}
