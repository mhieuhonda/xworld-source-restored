package wi;

import java.util.Iterator;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runners.model.MultipleFailureException;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aj.b f47518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Description f47519b;

    public a(aj.b bVar, Description description) {
        this.f47518a = bVar;
        this.f47519b = description;
    }

    public final void a(MultipleFailureException multipleFailureException) {
        Iterator<Throwable> it = multipleFailureException.getFailures().iterator();
        while (it.hasNext()) {
            addFailure(it.next());
        }
    }

    public void addFailedAssumption(AssumptionViolatedException assumptionViolatedException) {
        this.f47518a.fireTestAssumptionFailed(new Failure(this.f47519b, assumptionViolatedException));
    }

    public void addFailure(Throwable th2) {
        if (th2 instanceof MultipleFailureException) {
            a((MultipleFailureException) th2);
        } else {
            this.f47518a.fireTestFailure(new Failure(this.f47519b, th2));
        }
    }

    public void fireTestFinished() {
        this.f47518a.fireTestFinished(this.f47519b);
    }

    public void fireTestIgnored() {
        this.f47518a.fireTestIgnored(this.f47519b);
    }

    public void fireTestStarted() {
        this.f47518a.fireTestStarted(this.f47519b);
    }
}
