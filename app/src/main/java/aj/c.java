package aj;

import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f410b;

    public c(a aVar, Object obj) {
        this.f409a = aVar;
        this.f410b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f409a.equals(((c) obj).f409a);
        }
        return false;
    }

    public int hashCode() {
        return this.f409a.hashCode();
    }

    @Override // aj.a
    public void testAssumptionFailure(Failure failure) {
        synchronized (this.f410b) {
            this.f409a.testAssumptionFailure(failure);
        }
    }

    @Override // aj.a
    public void testFailure(Failure failure) throws Exception {
        synchronized (this.f410b) {
            this.f409a.testFailure(failure);
        }
    }

    @Override // aj.a
    public void testFinished(Description description) throws Exception {
        synchronized (this.f410b) {
            this.f409a.testFinished(description);
        }
    }

    @Override // aj.a
    public void testIgnored(Description description) throws Exception {
        synchronized (this.f410b) {
            this.f409a.testIgnored(description);
        }
    }

    @Override // aj.a
    public void testRunFinished(Result result) throws Exception {
        synchronized (this.f410b) {
            this.f409a.testRunFinished(result);
        }
    }

    @Override // aj.a
    public void testRunStarted(Description description) throws Exception {
        synchronized (this.f410b) {
            this.f409a.testRunStarted(description);
        }
    }

    @Override // aj.a
    public void testStarted(Description description) throws Exception {
        synchronized (this.f410b) {
            this.f409a.testStarted(description);
        }
    }

    public String toString() {
        return this.f409a.toString() + " (with synchronization wrapper)";
    }
}
